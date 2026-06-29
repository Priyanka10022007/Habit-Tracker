package com.example.myapplication

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.data.Habit
import com.example.myapplication.databinding.ItemHabitBinding

class HabitAdapter(
    private val onCompleteClick: (Habit) -> Unit,
    private val onDeleteClick: (Habit) -> Unit
) : ListAdapter<Habit, HabitAdapter.HabitViewHolder>(HabitDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HabitViewHolder {
        val binding = ItemHabitBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return HabitViewHolder(binding, onCompleteClick, onDeleteClick)
    }

    override fun onBindViewHolder(holder: HabitViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class HabitViewHolder(
        private val binding: ItemHabitBinding,
        private val onCompleteClick: (Habit) -> Unit,
        private val onDeleteClick: (Habit) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(habit: Habit) {
            binding.habitName.text = habit.name
            binding.categoryTag.text = habit.category
            binding.frequencyText.text = habit.frequency
            binding.habitProgress.text = "${habit.completedCount}/${habit.targetCount}"
            
            if (habit.completedCount >= habit.targetCount) {
                binding.completeButton.alpha = 0.5f
                binding.completeButton.isEnabled = false
            } else {
                binding.completeButton.alpha = 1.0f
                binding.completeButton.isEnabled = true
            }

            binding.completeButton.setOnClickListener {
                onCompleteClick(habit)
            }

            binding.root.setOnLongClickListener {
                onDeleteClick(habit)
                true
            }
        }
    }

    class HabitDiffCallback : DiffUtil.ItemCallback<Habit>() {
        override fun areItemsTheSame(oldItem: Habit, newItem: Habit): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Habit, newItem: Habit): Boolean {
            return oldItem == newItem
        }
    }
}
