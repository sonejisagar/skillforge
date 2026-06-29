package com.example.skillforge.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.skillforge.data.remote.SkillForgeApi
import com.example.skillforge.data.repository.CourseRepositoryImpl
import com.example.skillforge.presentation.home.HomeScreen
import com.example.skillforge.presentation.home.HomeViewModel
import com.example.skillforge.presentation.course.CourseDetailScreen
import com.example.skillforge.presentation.course.CourseDetailViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.skillforge.presentation.lesson.LessonScreen
import com.example.skillforge.presentation.lesson.LessonViewModel
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Composable
fun SkillForgeNavigation() {
    val navController = rememberNavController()
    
    // Manual Dependency Injection for the scope of the assignment
    val repository = remember {
        val api = Retrofit.Builder()
            .baseUrl(SkillForgeApi.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SkillForgeApi::class.java)
        CourseRepositoryImpl(api)
    }

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            val viewModel: HomeViewModel = viewModel(factory = HomeViewModelFactory(repository))
            HomeScreen(
                viewModel = viewModel,
                onCourseClick = { courseId ->
                    navController.navigate(Screen.CourseDetail.createRoute(courseId))
                }
            )
        }
        composable(
            route = Screen.CourseDetail.route,
            arguments = listOf(navArgument("courseId") { type = NavType.StringType })
        ) { backStackEntry ->
            val courseId = backStackEntry.arguments?.getString("courseId") ?: ""
            val viewModel: CourseDetailViewModel = viewModel(factory = CourseDetailViewModelFactory(repository))
            CourseDetailScreen(
                courseId = courseId,
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() },
                onLessonClick = { lId ->
                    navController.navigate(Screen.Lesson.createRoute(courseId, lId))
                }
            )
        }
        composable(
            route = Screen.Lesson.route,
            arguments = listOf(
                navArgument("courseId") { type = NavType.StringType },
                navArgument("lessonId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val courseId = backStackEntry.arguments?.getString("courseId") ?: ""
            val lessonId = backStackEntry.arguments?.getString("lessonId") ?: ""
            val viewModel: LessonViewModel = viewModel(factory = LessonViewModelFactory(repository))
            LessonScreen(
                courseId = courseId,
                lessonId = lessonId,
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

// Simple factories since we are not using Dagger/Hilt here
class HomeViewModelFactory(private val repository: com.example.skillforge.data.repository.CourseRepository) : androidx.lifecycle.ViewModelProvider.Factory {
    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
        return HomeViewModel(repository) as T
    }
}

class CourseDetailViewModelFactory(private val repository: com.example.skillforge.data.repository.CourseRepository) : androidx.lifecycle.ViewModelProvider.Factory {
    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
        return CourseDetailViewModel(repository) as T
    }
}

class LessonViewModelFactory(private val repository: com.example.skillforge.data.repository.CourseRepository) : androidx.lifecycle.ViewModelProvider.Factory {
    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
        return LessonViewModel(repository) as T
    }
}
