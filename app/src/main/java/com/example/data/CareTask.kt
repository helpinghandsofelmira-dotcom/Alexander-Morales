package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "care_tasks")
data class CareTask(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val category: String, // "Medication", "Nutrition", "Hygiene", "Mobility", "Housekeeping", "Wellness"
    val assignedTime: String,
    val isCompleted: Boolean = false,
    val notes: String = ""
)
