package com.kelompok4.team_exercise_to_do_list_papb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.kelompok4.team_exercise_to_do_list_papb.ui.TodoScreen
import com.kelompok4.team_exercise_to_do_list_papb.ui.theme.TeamexercisetodolistpapbTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                TodoScreen()
            }
        }
    }
}