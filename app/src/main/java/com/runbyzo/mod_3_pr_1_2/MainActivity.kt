package com.runbyzo.mod_3_pr_1_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.compose.Mod_3_pr_12Theme

val cardsList = listOf(
    Card(R.drawable._1, "Blame picture", "looks cool"),
    Card(R.drawable._2, "Another blame picture", "looks cool too"),
    Card(R.drawable._3, "??????", "????????"),
    Card(R.drawable._1, "Blame picture", "looks cool"),
    Card(R.drawable._2, "Another blame picture", "looks cool too"),
    Card(R.drawable._3, "??????", "????????"),
    Card(R.drawable._1, "Blame picture", "looks cool"),
    Card(R.drawable._2, "Another blame picture", "looks cool too"),
    Card(R.drawable._3, "??????", "????????"),
    Card(R.drawable._1, "Blame picture", "looks cool"),
    Card(R.drawable._2, "Another blame picture", "looks cool too"),
    Card(R.drawable._3, "??????", "????????"),
).shuffled()

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Mod_3_pr_12Theme {
                ColumnPage(cardsList)
                }
            }
        }
    }


