package com.kelompok4.team_exercise_to_do_list_papb.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kelompok4.team_exercise_to_do_list_papb.model.Todo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map // <-- Pastikan import ini ada
import kotlinx.coroutines.flow.stateIn
enum class FilterState { ALL, ACTIVE, COMPLETED }

class TodoViewModel : ViewModel() {
    private val _allTodos = MutableStateFlow<List<Todo>>(emptyList())

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery
    
    private val _filterState = MutableStateFlow(FilterState.ALL)
    val filterState: StateFlow<FilterState> = _filterState
    
    val todos: StateFlow<List<Todo>> =
        combine(_allTodos, _searchQuery, _filterState) { todos, query, filter ->
            val searchedTodos = if (query.isBlank()) {
                todos
            } else {
                todos.filter { it.title.contains(query, ignoreCase = true) }
            }
            
            when (filter) {
                FilterState.ALL -> searchedTodos
                FilterState.ACTIVE -> searchedTodos.filter { !it.isDone }
                FilterState.COMPLETED -> searchedTodos.filter { it.isDone }
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = _allTodos.value
        )
    
    val activeTaskCount: StateFlow<Int> = _allTodos.map { todos ->
        todos.count { !it.isDone }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 0
    )
    
    val completedTaskCount: StateFlow<Int> = _allTodos.map { todos ->
        todos.count { it.isDone }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 0
    )

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }
    
    fun onFilterChange(newState: FilterState) {
        _filterState.value = newState
    }

    fun addTask(title: String) {
        val nextId = (_allTodos.value.maxOfOrNull { it.id } ?: 0) + 1
        val newTask = Todo(id = nextId, title = title)
        _allTodos.value = _allTodos.value + newTask
    }

    fun toggleTask(id: Int) {
        _allTodos.value = _allTodos.value.map { t ->
            if (t.id == id) t.copy(isDone = !t.isDone) else t
        }
    }

    fun deleteTask(id: Int) {
        _allTodos.value = _allTodos.value.filterNot { it.id == id }
    }
}