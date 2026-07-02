package com.example.myapplication.ui.history

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.database.AppDatabase
import com.example.myapplication.databinding.ActivityHistoryBinding
import com.example.myapplication.repository.SensorRepository
import com.example.myapplication.viewmodel.SensorViewModel
import com.example.myapplication.viewmodel.SensorViewModelFactory

class HistoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHistoryBinding
    private lateinit var viewModel: SensorViewModel
    private lateinit var adapter: SensorAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Riwayat Sensor"

        val database = AppDatabase.getDatabase(this)
        val repository = SensorRepository(database.sensorDao())
        val factory = SensorViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory).get(SensorViewModel::class.java)

        setupRecyclerView()

        viewModel.allSensorData.observe(this) { data ->
            adapter.submitList(data)
            binding.tvEmpty.visibility = if (data.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun setupRecyclerView() {
        adapter = SensorAdapter()
        binding.rvHistory.apply {
            layoutManager = LinearLayoutManager(this@HistoryActivity)
            adapter = this@HistoryActivity.adapter
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
