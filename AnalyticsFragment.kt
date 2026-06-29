package com.example.myapplication

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.GridLayout
import android.widget.Space
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.myapplication.databinding.FragmentAnalyticsBinding
import java.util.Calendar

class AnalyticsFragment : Fragment() {

    private var _binding: FragmentAnalyticsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HabitViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAnalyticsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.allHabits.observe(viewLifecycleOwner) { habits ->
            viewModel.allLogs.observe(viewLifecycleOwner) { logs ->
                updateHeatmap(logs.map { it.timestamp })
                updateCompletionRate(logs.size)
                updateCheckinsPerHabit(habits, logs)
            }
        }
    }

    private fun updateCheckinsPerHabit(habits: List<com.example.myapplication.data.Habit>, logs: List<com.example.myapplication.data.HabitLog>) {
        val checkinData = habits.map { habit ->
            val count = logs.count { it.habitId == habit.id }
            habit.name to count
        }
        binding.checkinsRecyclerView.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(context)
        binding.checkinsRecyclerView.adapter = HabitCheckinAdapter(checkinData)
    }

    private fun updateHeatmap(timestamps: List<Long>) {
        binding.heatmapGrid.removeAllViews()
        val calendar = Calendar.getInstance()
        val currentDay = calendar.get(Calendar.DAY_OF_YEAR)
        
        // Show last 49 days (7x7)
        for (i in 48 downTo 0) {
            val dayView = View(context)
            val size = 40 // px
            val params = GridLayout.LayoutParams()
            params.width = size
            params.height = size
            params.setMargins(4, 4, 4, 4)
            dayView.layoutParams = params
            
            calendar.timeInMillis = System.currentTimeMillis()
            calendar.add(Calendar.DAY_OF_YEAR, -i)
            val dayOfYear = calendar.get(Calendar.DAY_OF_YEAR)
            
            val count = timestamps.count { 
                val logCal = Calendar.getInstance()
                logCal.timeInMillis = it
                logCal.get(Calendar.DAY_OF_YEAR) == dayOfYear
            }
            
            dayView.setBackgroundColor(getHeatmapColor(count))
            binding.heatmapGrid.addView(dayView)
        }
    }

    private fun getHeatmapColor(count: Int): Int {
        return when {
            count == 0 -> Color.parseColor("#EEEEEE")
            count < 2 -> Color.parseColor("#C8E6C9")
            count < 4 -> Color.parseColor("#81C784")
            else -> Color.parseColor("#4CAF50")
        }
    }

    private fun updateCompletionRate(totalLogs: Int) {
        // Simple logic for example
        binding.completionProgress.setProgress(totalLogs.coerceAtMost(100), true)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
