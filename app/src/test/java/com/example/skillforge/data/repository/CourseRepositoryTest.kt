package com.example.skillforge.data.repository

import com.example.skillforge.data.remote.*
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations

class CourseRepositoryTest {

    private lateinit var repository: CourseRepositoryImpl
    
    @Mock
    private lateinit var api: SkillForgeApi

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        repository = CourseRepositoryImpl(api)

        val mockResponse = RootResponse(
            categories = listOf(
                CategoryDto("cat_android", "Android Development", 2, listOf(
                    CourseDto(
                        id = "course_kotlin_101",
                        title = "Kotlin Fundamentals",
                        subtitle = "Everything you need",
                        thumbnailUrl = "thumb",
                        level = "Beginner",
                        durationHours = 6.5,
                        rating = 4.7,
                        studentsEnrolled = 18420,
                        instructor = InstructorDto("inst_aarav", "Aarav", "Senior Developer", "avatar"),
                        description = "Start from zero",
                        lessons = listOf(
                            LessonDto("les_k1", "Welcome", 8, true, "video", "content")
                        )
                    )
                ))
            )
        )
        runBlocking {
            `when`(api.getFullData()).thenReturn(mockResponse)
        }
    }

    @Test
    fun `getCategories returns success with list`() = runTest {
        val result = repository.getCategories().first()
        assertTrue(result.isSuccess)
        val categories = result.getOrNull()
        assertTrue(categories != null)
        assertTrue(categories!!.isNotEmpty())
    }

    @Test
    fun `getPopularCourses returns success with list`() = runTest {
        val result = repository.getPopularCourses().first()
        assertTrue(result.isSuccess)
        val courses = result.getOrNull()
        assertTrue(courses != null)
        assertTrue(courses!!.any { it.title == "Kotlin Fundamentals" })
    }
}
