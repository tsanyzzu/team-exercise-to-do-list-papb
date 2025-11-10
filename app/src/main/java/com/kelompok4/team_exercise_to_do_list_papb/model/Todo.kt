package com.kelompok4.team_exercise_to_do_list_papb.model

data class Todo(
    val id: Int,
    val title: String,
    val isDone: Boolean = false
)