package com.example.skillforge.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.skillforge.data.repository.CourseRepository
import com.example.skillforge.domain.model.Category
import com.example.skillforge.domain.model.Course
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class HomeViewModel(private val repository: CourseRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            combine(
                repository.getCategories(),
                repository.getPopularCourses()
            ) { categoriesResult, coursesResult ->
                val categories = categoriesResult.getOrNull() ?: emptyList()
                val courses = coursesResult.getOrNull() ?: emptyList()
                val error = if (categoriesResult.isFailure) categoriesResult.exceptionOrNull()?.message
                            else if (coursesResult.isFailure) coursesResult.exceptionOrNull()?.message
                            else null

                HomeUiState(
                    categories = categories,
                    popularCourses = courses,
                    isLoading = false,
                    error = error
                )
            }.collect { state ->
                _uiState.value = state
            }
        }
    }
}

data class HomeUiState(
    val categories: List<Category> = emptyList(),
    val popularCourses: List<Course> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
