package com.example.myapplication.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "habits")
data class Habit(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val description: String,
    val category: String = "Other",
    val frequency: String = "Daily",
    val completedCount: Int = 0,
    val targetCount: Int = 1
)
