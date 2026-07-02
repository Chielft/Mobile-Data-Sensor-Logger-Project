package com.example.myapplication.viewmodel

import androidx.lifecycle.*
import com.example.myapplication.database.SensorEntity
import com.example.myapplication.repository.SensorRepository
import kotlinx.coroutines.launch

class SensorViewModel(private val repository: SensorRepository) : ViewModel() {

    val allSensorData: LiveData<List<SensorEntity>> = repository.allSensorData.asLiveData()

    fun insert(sensorData: SensorEntity) = viewModelScope.launch {
        repository.insert(sensorData)
    }
}

class SensorViewModelFactory(private val repository: SensorRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SensorViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return SensorViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
