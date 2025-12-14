package com.example.health.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "health_data")
data class HealthData(
    @PrimaryKey
    val date: Date,
    val steps: Int,
    val distance: Double, // in meters
    val caloriesBurned: Int,
    val activeMinutes: Int
)
