package com.example.skillforge.data.remote

import com.google.gson.annotations.SerializedName

data class RootResponse(
    @SerializedName("categories") val categories: List<CategoryDto>
)

data class CategoryDto(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("courseCount") val courseCount: Int,
    @SerializedName("courses") val courses: List<CourseDto>? = null
)

data class CourseDto(
    @SerializedName("id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("subtitle") val subtitle: String? = null,
    @SerializedName("thumbnailUrl") val thumbnailUrl: String,
    @SerializedName("level") val level: String,
    @SerializedName("durationHours") val durationHours: Double,
    @SerializedName("rating") val rating: Double,
    @SerializedName("studentsEnrolled") val studentsEnrolled: Int,
    @SerializedName("instructor") val instructor: InstructorDto,
    @SerializedName("description") val description: String,
    @SerializedName("lessons") val lessons: List<LessonDto>? = null
)

data class InstructorDto(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("title") val title: String,
    @SerializedName("avatarUrl") val avatarUrl: String,
    @SerializedName("bio") val bio: String? = null
)

data class LessonDto(
    @SerializedName("id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("durationMinutes") val durationMinutes: Int,
    @SerializedName("isFree") val isFree: Boolean,
    @SerializedName("videoUrl") val videoUrl: String,
    @SerializedName("content") val content: String
)
