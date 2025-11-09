package com.example.questnavigasitugas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.questnavigasitugas.ui.theme.QuestNavigasiTugasTheme
import com.example.questnavigasitugas.view.DataApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuestNavigasiTugasTheme {
                Surface(modifier = Modifier) {
                    DataApp()
                }
            }
        }
    }
}
