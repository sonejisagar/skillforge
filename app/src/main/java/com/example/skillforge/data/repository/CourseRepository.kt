package com.example.skillforge.data.repository

import com.example.skillforge.domain.model.Category
import com.example.skillforge.domain.model.Course
import kotlinx.coroutines.flow.Flow

interface CourseRepository {
    fun getCategories(): Flow<Result<List<Category>>>
    fun getPopularCourses(): Flow<Result<List<Course>>>
    fun getCourseDetail(courseId: String): Flow<Result<Course>>
}
