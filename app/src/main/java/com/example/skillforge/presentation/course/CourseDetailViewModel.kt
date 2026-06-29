package com.example.skillforge.presentation.course

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.skillforge.data.repository.CourseRepository
import com.example.skillforge.domain.model.Course
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CourseDetailViewModel(private val repository: CourseRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(CourseDetailUiState())
    val uiState: StateFlow<CourseDetailUiState> = _uiState.asStateFlow()

    fun loadCourse(courseId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            repository.getCourseDetail(courseId).collect { result ->
                _uiState.value = result.fold(
                    onSuccess = { course ->
                        CourseDetailUiState(course = course, isLoading = false)
                    },
                    onFailure = { error ->
                        CourseDetailUiState(error = error.message, isLoading = false)
                    }
                )
            }
        }
    }
}

data class CourseDetailUiState(
    val course: Course? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)
