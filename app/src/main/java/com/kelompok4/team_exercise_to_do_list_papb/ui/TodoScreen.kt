package com.kelompok4.team_exercise_to_do_list_papb.ui

import androidx.compose.foundation.BorderStroke // <-- Tambahkan import
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign // <-- Tambahkan import
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kelompok4.team_exercise_to_do_list_papb.viewmodel.FilterState // <-- Tambahkan import
import com.kelompok4.team_exercise_to_do_list_papb.viewmodel.TodoViewModel

@Composable
fun TodoScreen(vm: TodoViewModel = viewModel()) {
    val todos by vm.todos.collectAsState()
    val searchQuery by vm.searchQuery.collectAsState()
    val currentFilter by vm.filterState.collectAsState() // <-- Tambahkan
    val activeCount by vm.activeTaskCount.collectAsState() // <-- Tambahkan
    val completedCount by vm.completedTaskCount.collectAsState() // <-- Tambahkan
    var text by rememberSaveable { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { vm.onSearchQueryChange(it) },
            label = { Text("Cari tugas...") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp)) // <-- Tambahkan

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly // <-- Tambahkan import
        ) {
            FilterButton(
                text = "Semua",
                isSelected = currentFilter == FilterState.ALL,
                onClick = { vm.onFilterChange(FilterState.ALL) }
            )
            FilterButton(
                text = "Aktif",
                isSelected = currentFilter == FilterState.ACTIVE,
                onClick = { vm.onFilterChange(FilterState.ACTIVE) }
            )
            FilterButton(
                text = "Selesai",
                isSelected = currentFilter == FilterState.COMPLETED,
                onClick = { vm.onFilterChange(FilterState.COMPLETED) }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                label = { Text("Tugas baru...") },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = {
                    if (text.isNotBlank()) {
                        vm.addTask(text.trim())
                        text = ""
                    }
                }
            ) { Text("Tambah") }
        }

        Spacer(modifier = Modifier.height(16.dp)) // <-- Tambahkan

        Text(
            text = "Aktif: $activeCount | Selesai: $completedCount",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Divider(modifier = Modifier.padding(vertical = 16.dp))

        LazyColumn {
            items(todos, key = { it.id }) { todo ->
                TodoItem(
                    todo = todo,
                    onToggle = { vm.toggleTask(todo.id) },
                    onDelete = { vm.deleteTask(todo.id) }
                )
            }
        }
    }
}

@Composable
private fun FilterButton(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    TextButton(
        onClick = onClick,
        modifier = modifier,
        colors = ButtonDefaults.textButtonColors( // <-- Tambahkan import
            contentColor = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
        ),
        border = if (isSelected) BorderStroke(1.dp, MaterialTheme.colorScheme.primary) else null
    ) {
        Text(text)
    }
}