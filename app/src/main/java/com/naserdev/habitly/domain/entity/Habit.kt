package com.naserdev.habitly.domain.entity

data class Habit(
    val id:Int,
    val title:String,
    val icon: String,
    val color: String,
    val isCompleted: Boolean,
)