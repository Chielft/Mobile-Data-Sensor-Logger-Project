package com.example.myapplication.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityMainBinding
import com.example.myapplication.ui.members.MembersActivity
import com.example.myapplication.ui.sensor.SensorActivity
import com.example.myapplication.ui.history.HistoryActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnMembers.setOnClickListener {
            startActivity(Intent(this, MembersActivity::class.java))
        }
        binding.btnSensor.setOnClickListener {
            startActivity(Intent(this, SensorActivity::class.java))
        }
        binding.btnHistory.setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
        }
    }
}
