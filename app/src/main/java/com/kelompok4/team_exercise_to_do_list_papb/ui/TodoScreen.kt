package com.kelompok4.team_exercise_to_do_list_papb.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kelompok4.team_exercise_to_do_list_papb.viewmodel.FilterState
import com.kelompok4.team_exercise_to_do_list_papb.viewmodel.TodoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoScreen(vm: TodoViewModel = viewModel()) {
    // Mengambil semua status (state) dari ViewModel
    val todos by vm.todos.collectAsState()
    val searchQuery by vm.searchQuery.collectAsState()
    val currentFilter by vm.filterState.collectAsState()
    val activeCount by vm.activeTaskCount.collectAsState()
    val completedCount by vm.completedTaskCount.collectAsState()

    // Status lokal untuk field input tugas baru
    var text by rememberSaveable { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Daftar Tugasku") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
        // Tidak ada bottomBar lagi
    ) { innerPadding ->
        // Konten utama layar
        Column(
            modifier = Modifier
                .padding(innerPadding) // Padding dari Scaffold
                .padding(horizontal = 16.dp) // Padding horizontal untuk konten
                .fillMaxSize()
        ) {

            // --- Input Tugas Baru (Dipindah ke Atas) ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp), // Padding di atas
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it },
                    label = { Text("Tugas baru...") },
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Button(onClick = {
                    if (text.isNotBlank()) {
                        vm.addTask(text.trim())
                        text = "" // Kosongkan field
                    }
                }) {
                    Text("Tambah")
                }
            }

            // --- Search Bar ---
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { vm.onSearchQueryChange(it) },
                label = { Text("Cari tugas...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Cari") },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { vm.onSearchQueryChange("") }) {
                            Icon(Icons.Default.Clear, contentDescription = "Hapus pencarian")
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // --- Task Counts ---
            Text(
                text = "Aktif: $activeCount | Selesai: $completedCount",
                style = MaterialTheme.typography.titleSmall,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            // --- Filter Buttons (Dipindah ke atas Card) ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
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

            Divider(modifier = Modifier.padding(vertical = 16.dp))

            // --- Daftar Tugas ---
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 8.dp) // Padding di bawah list
            ) {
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
}

// Composable FilterButton yang sudah ada (tidak berubah)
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
        colors = ButtonDefaults.textButtonColors(
            contentColor = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
        ),
        border = if (isSelected) BorderStroke(1.dp, MaterialTheme.colorScheme.primary) else null
    ) {
        Text(text)
    }
}