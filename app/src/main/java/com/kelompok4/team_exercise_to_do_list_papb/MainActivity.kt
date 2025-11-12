package com.kelompok4.team_exercise_to_do_list_papb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.kelompok4.team_exercise_to_do_list_papb.ui.TodoScreen
import com.kelompok4.team_exercise_to_do_list_papb.ui.theme.TeamexercisetodolistpapbTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Menggunakan tema kustom
            TeamexercisetodolistpapbTheme {
                // Surface mengisi seluruh layar dengan warna latar belakang tema
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TodoScreen()
                }
            }
        }
    }
}