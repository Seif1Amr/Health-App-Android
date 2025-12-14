package com.example.health.data

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow
import java.util.Date

@Dao
interface HealthDao {

    @Upsert
    suspend fun upsert(healthData: HealthData)

    @Query("SELECT * FROM health_data WHERE date = :date")
    fun getHealthDataByDate(date: Date): Flow<HealthData?>

    @Query("SELECT * FROM health_data WHERE date BETWEEN :startDate AND :endDate ORDER BY date ASC")
    fun getHealthDataInRange(startDate: Date, endDate: Date): Flow<List<HealthData>>
}
