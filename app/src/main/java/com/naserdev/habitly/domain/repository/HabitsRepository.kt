package com.naserdev.habitly.domain.repository

import com.naserdev.habitly.domain.entity.Habit

interface HabitsRepository {
    fun getHabits(): List<Habit>
    fun addHabit(habit: Habit)
    fun editHabit(habit: Habit)
    fun deleteHabit(habit: Habit)
}