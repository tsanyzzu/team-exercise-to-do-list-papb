package com.kelompok4.team_exercise_to_do_list_papb.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.kelompok4.team_exercise_to_do_list_papb.model.Todo

@Composable
fun TodoItem(
    todo: Todo,
    onToggle: () -> Unit,
    onDelete: () -> Unit
) {
    // Menggunakan Card untuk setiap item
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp) // Jarak antar card
            .clickable { onToggle() }, // Aksi klik di seluruh card
        shape = MaterialTheme.shapes.medium, // Bentuk sudut
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp), // Bayangan
        colors = CardDefaults.cardColors(
            // Warna berbeda jika sudah selesai
            containerColor = if (todo.isDone) {
                MaterialTheme.colorScheme.surfaceVariant
            } else {
                MaterialTheme.colorScheme.surface
            }
        )
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 8.dp, vertical = 12.dp) // Padding di dalam card
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = todo.isDone,
                onCheckedChange = { onToggle() },
                colors = CheckboxDefaults.colors(
                    checkedColor = MaterialTheme.colorScheme.primary
                )
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = todo.title,
                modifier = Modifier.weight(1f),
                // Gaya teks berbeda jika sudah selesai
                style = if (todo.isDone) {
                    TextStyle(
                        textDecoration = TextDecoration.LineThrough,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    LocalTextStyle.current.copy(
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            )
            Spacer(Modifier.width(8.dp))
            IconButton(onClick = onDelete) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Hapus tugas",
                    // Menggunakan warna "error" untuk tombol hapus
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}