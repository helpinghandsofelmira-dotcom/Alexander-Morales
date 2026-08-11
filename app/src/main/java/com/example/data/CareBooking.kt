package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "care_bookings")
data class CareBooking(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val serviceName: String,
    val clientName: String,
    val phone: String,
    val email: String = "",
    val address: String,
    val preferredDate: String,
    val preferredTime: String,
    val durationHours: Int = 4,
    val specialInstructions: String = "",
    val status: String = "Pending Review", // "Pending Review", "Confirmed", "Completed", "Cancelled"
    val createdAt: Long = System.currentTimeMillis()
)
