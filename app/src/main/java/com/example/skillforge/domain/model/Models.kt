package com.example.skillforge.domain.model

data class Category(
    val id: String,
    val name: String,
    val courseCount: Int,
    val iconRes: Int? = null,
    val imageUrl: String? = null
)

data class Course(
    val id: String,
    val title: String,
    val description: String,
    val instructor: Instructor,
    val rating: Double,
    val reviewCount: Int,
    val studentCount: Int,
    val duration: String,
    val level: CourseLevel,
    val price: Double, // 0.0 for free
    val thumbnailUrl: String,
    val categories: List<String>,
    val lessons: List<Lesson> = emptyList()
)

enum class CourseLevel {
    BEGINNER, INTERMEDIATE, ADVANCED
}

data class Instructor(
    val id: String,
    val name: String,
    val role: String,
    val avatarUrl: String,
    val isFollowing: Boolean = false
)

data class Lesson(
    val id: String,
    val title: String,
    val description: String,
    val duration: String,
    val videoUrl: String,
    val isFree: Boolean = false,
    val isLocked: Boolean = true
)
