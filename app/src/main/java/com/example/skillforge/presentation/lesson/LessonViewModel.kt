package com.example.skillforge.presentation.lesson

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.skillforge.data.repository.CourseRepository
import com.example.skillforge.domain.model.Course
import com.example.skillforge.domain.model.Lesson
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LessonViewModel(private val repository: CourseRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(LessonUiState())
    val uiState: StateFlow<LessonUiState> = _uiState.asStateFlow()

    fun loadLesson(courseId: String, lessonId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            repository.getCourseDetail(courseId).collect { result ->
                result.onSuccess { course ->
                    val lesson = course.lessons.find { it.id == lessonId }
                    _uiState.value = LessonUiState(
                        course = course,
                        currentLesson = lesson,
                        isLoading = false
                    )
                }.onFailure { error ->
                    _uiState.value = LessonUiState(error = error.message, isLoading = false)
                }
            }
        }
    }
}

data class LessonUiState(
    val course: Course? = null,
    val currentLesson: Lesson? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)
