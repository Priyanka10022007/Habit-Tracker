package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.databinding.FragmentFirstBinding
import java.text.SimpleDateFormat
import java.util.*

class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HabitViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Set Personalized Greeting
        val sharedPrefs = requireContext().getSharedPreferences("HabitAppPrefs", android.content.Context.MODE_PRIVATE)
        val userName = sharedPrefs.getString("user_name", "User")
        binding.greetingText.text = "Good morning,\n$userName"

        // Set Date
        val sdf = SimpleDateFormat("EEEE, MMMM d", Locale.getDefault())
        binding.dateText.text = sdf.format(Date())

        // Setup Adapter
        val adapter = HabitAdapter(
            onCompleteClick = { habit ->
                viewModel.completeHabit(habit)
            },
            onDeleteClick = { habit ->
                viewModel.delete(habit)
            }
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        // Observe Data
        viewModel.allHabits.observe(viewLifecycleOwner) { habits ->
            adapter.submitList(habits)
            updateStats(habits)
        }

        binding.addHabitButton.setOnClickListener {
            findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)
        }
    }

    private fun updateStats(habits: List<com.example.myapplication.data.Habit>) {
        val totalHabits = habits.size
        val completedToday = habits.count { it.completedCount >= it.targetCount }
        
        binding.todayProgressText.text = "$completedToday/$totalHabits"
        
        val rate = if (totalHabits > 0) (completedToday.toFloat() / totalHabits * 100).toInt() else 0
        binding.rateText.text = "$rate%"
        
        // Mocking streak and all time for now
        binding.streakText.text = if (completedToday > 0) "1" else "0"
        
        viewModel.allLogs.observe(viewLifecycleOwner) { logs ->
            binding.allTimeText.text = logs.size.toString()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
