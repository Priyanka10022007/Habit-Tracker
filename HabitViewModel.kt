package com.example.myapplication

import android.app.Application
import androidx.lifecycle.*
import com.example.myapplication.data.AppDatabase
import com.example.myapplication.data.Habit
import com.example.myapplication.data.HabitLog
import kotlinx.coroutines.launch

class HabitViewModel(application: Application) : AndroidViewModel(application) {
    private val habitDao = AppDatabase.getDatabase(application).habitDao()
    val allHabits: LiveData<List<Habit>> = habitDao.getAllHabits().asLiveData()

    fun insert(habit: Habit) = viewModelScope.launch {
        habitDao.insertHabit(habit)
    }

    fun update(habit: Habit) = viewModelScope.launch {
        habitDao.updateHabit(habit)
    }

    fun completeHabit(habit: Habit) = viewModelScope.launch {
        val updatedHabit = habit.copy(completedCount = habit.completedCount + 1)
        habitDao.updateHabit(updatedHabit)
        habitDao.insertLog(HabitLog(habitId = habit.id))
    }

    val allLogs: LiveData<List<HabitLog>> = habitDao.getAllLogs().asLiveData()

    fun delete(habit: Habit) = viewModelScope.launch {
        habitDao.deleteHabit(habit)
    }
}
