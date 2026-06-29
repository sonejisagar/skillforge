package com.example.skillforge.data.repository

import com.example.skillforge.data.remote.SkillForgeApi
import com.example.skillforge.domain.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import com.example.skillforge.data.remote.CategoryDto
import com.example.skillforge.data.remote.CourseDto
import com.example.skillforge.data.remote.InstructorDto
import com.example.skillforge.data.remote.LessonDto

class CourseRepositoryImpl(
    private val api: SkillForgeApi
) : CourseRepository {

    override fun getCategories(): Flow<Result<List<Category>>> = flow {
        val result = try {
            val response = api.getFullData()
            val categories = response.categories.map { it.toDomain() }
            Result.success(categories)
        } catch (e: Exception) {
            Result.failure(e)
        }
        emit(result)
    }

    override fun getPopularCourses(): Flow<Result<List<Course>>> = flow {
        val result = try {
            val response = api.getFullData()
            val allCourses = response.categories.flatMap { category ->
                category.courses?.map { it.toDomain(category.id) } ?: emptyList()
            }.distinctBy { it.id }
            Result.success(allCourses)
        } catch (e: Exception) {
            Result.failure(e)
        }
        emit(result)
    }

    override fun getCourseDetail(courseId: String): Flow<Result<Course>> = flow {
        val result = try {
            val response = api.getFullData()
            var foundCourse: Course? = null
            for (category in response.categories) {
                val match = category.courses?.find { it.id == courseId }
                if (match != null) {
                    foundCourse = match.toDomain(category.id)
                    break
                }
            }
            if (foundCourse != null) {
                Result.success(foundCourse)
            } else {
                Result.failure(Exception("Course not found"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
        emit(result)
    }

    private fun CategoryDto.toDomain(): Category = Category(
        id = id,
        name = name,
        courseCount = courseCount
    )

    private fun CourseDto.toDomain(categoryId: String): Course = Course(
        id = id,
        title = title,
        description = description,
        instructor = instructor.toDomain(),
        rating = rating,
        reviewCount = (studentsEnrolled * 0.08).toInt(),
        studentCount = studentsEnrolled,
        duration = "$durationHours hours",
        level = try { CourseLevel.valueOf(level.uppercase()) } catch (e: Exception) { CourseLevel.BEGINNER },
        price = 0.0,
        thumbnailUrl = thumbnailUrl,
        categories = listOf(categoryId),
        lessons = lessons?.map { it.toDomain() } ?: emptyList()
    )

    private fun InstructorDto.toDomain(): Instructor = Instructor(
        id = id,
        name = name,
        role = title,
        avatarUrl = avatarUrl
    )

    private fun LessonDto.toDomain(): Lesson = Lesson(
        id = id,
        title = title,
        description = content,
        duration = "$durationMinutes min",
        videoUrl = videoUrl,
        isFree = isFree,
        isLocked = !isFree
    )
}
