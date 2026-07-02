package com.example.myapplication.ui.sensor

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.myapplication.database.AppDatabase
import com.example.myapplication.database.SensorEntity
import com.example.myapplication.databinding.ActivitySensorBinding
import com.example.myapplication.repository.SensorRepository
import com.example.myapplication.viewmodel.SensorViewModel
import com.example.myapplication.viewmodel.SensorViewModelFactory
import java.text.SimpleDateFormat
import java.util.*

class SensorActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var binding: ActivitySensorBinding
    private lateinit var sensorManager: SensorManager
    private var lightSensor: Sensor? = null
    private var currentLightValue: Float = 0f

    private lateinit var viewModel: SensorViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySensorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Sensor Cahaya"

        val database = AppDatabase.getDatabase(this)
        val repository = SensorRepository(database.sensorDao())
        val factory = SensorViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory).get(SensorViewModel::class.java)

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        lightSensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)

        if (lightSensor == null) {
            binding.tvLightValue.text = "Sensor tidak tersedia"
        }

        binding.btnSave.setOnClickListener {
            saveSensorData()
        }
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_LIGHT) {
            currentLightValue = event.values[0]
            binding.tvLightValue.text = String.format(Locale.getDefault(), "%.2f lx", currentLightValue)
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
    }

    private fun saveSensorData() {
        val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
        val currentDate = sdf.format(Date())

        val sensorData = SensorEntity(
            lightValue = currentLightValue,
            createdAt = currentDate
        )
        viewModel.insert(sensorData)
        Toast.makeText(this, "Data disimpan", Toast.LENGTH_SHORT).show()
    }

    override fun onResume() {
        super.onResume()
        lightSensor?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_NORMAL)
        }
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
