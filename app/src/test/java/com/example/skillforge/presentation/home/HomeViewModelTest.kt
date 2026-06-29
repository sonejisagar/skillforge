package com.example.skillforge.presentation.home

import com.example.skillforge.data.repository.CourseRepository
import com.example.skillforge.domain.model.Category
import com.example.skillforge.domain.model.Course
import com.example.skillforge.domain.model.CourseLevel
import com.example.skillforge.domain.model.Instructor
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Mock
    private lateinit var repository: CourseRepository

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadData sets loading state then success state with repository data`() = runTest(testDispatcher) {
        val mockCategories = listOf(Category("1", "Android", 5))
        val mockCourses = listOf(
            Course(
                id = "c1",
                title = "Kotlin",
                description = "Learn Kotlin",
                instructor = Instructor("i1", "John", "Author", "url"),
                rating = 4.8,
                reviewCount = 10,
                studentCount = 100,
                duration = "5 hours",
                level = CourseLevel.BEGINNER,
                price = 0.0,
                thumbnailUrl = "thumb",
                categories = listOf("Android")
            )
        )

        // Return a flow that suspends (simulating network delay)
        `when`(repository.getCategories()).thenReturn(flow {
            delay(100)
            emit(Result.success(mockCategories))
        })
        `when`(repository.getPopularCourses()).thenReturn(flow {
            delay(100)
            emit(Result.success(mockCourses))
        })

        // Instantiate HomeViewModel, which calls loadData in init
        val viewModel = HomeViewModel(repository)

        // Let the coroutine start executing up to the first suspension point (the delay)
        testDispatcher.scheduler.runCurrent()

        // Verify initial state is loading
        assertTrue(viewModel.uiState.value.isLoading)

        // Run the pending tasks in the dispatcher to completion (advancing past the 100ms delay)
        testDispatcher.scheduler.advanceUntilIdle()

        // Verify state is updated with success and loaded data
        val finalState = viewModel.uiState.value
        assertFalse(finalState.isLoading)
        assertEquals(mockCategories, finalState.categories)
        assertEquals(mockCourses, finalState.popularCourses)
        assertEquals(null, finalState.error)
    }
}
