package com.example.myapplication.repository

import com.example.myapplication.database.SensorDao
import com.example.myapplication.database.SensorEntity
import kotlinx.coroutines.flow.Flow

class SensorRepository(private val sensorDao: SensorDao) {
    val allSensorData: Flow<List<SensorEntity>> = sensorDao.getAllSensorData()

    suspend fun insert(sensorData: SensorEntity) {
        sensorDao.insertSensorData(sensorData)
    }
}
