package com.example.myapplication.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SensorDao {
    @Query("SELECT * FROM sensor_data ORDER BY id DESC")
    fun getAllSensorData(): Flow<List<SensorEntity>>

    @Insert
    suspend fun insertSensorData(sensorData: SensorEntity)
}
