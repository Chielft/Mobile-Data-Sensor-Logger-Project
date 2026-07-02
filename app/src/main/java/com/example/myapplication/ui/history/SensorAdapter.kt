package com.example.myapplication.ui.history

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.database.SensorEntity
import com.example.myapplication.databinding.ItemSensorDataBinding

class SensorAdapter : ListAdapter<SensorEntity, SensorAdapter.SensorViewHolder>(SensorDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SensorViewHolder {
        val binding = ItemSensorDataBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SensorViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SensorViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class SensorViewHolder(private val binding: ItemSensorDataBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(sensorData: SensorEntity) {
            binding.tvLightValue.text = "${sensorData.lightValue} lx"
            binding.tvTimestamp.text = sensorData.createdAt
        }
    }

    class SensorDiffCallback : DiffUtil.ItemCallback<SensorEntity>() {
        override fun areItemsTheSame(oldItem: SensorEntity, newItem: SensorEntity): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: SensorEntity, newItem: SensorEntity): Boolean {
            return oldItem == newItem
        }
    }
}
