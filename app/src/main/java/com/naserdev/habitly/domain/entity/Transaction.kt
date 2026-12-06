package com.naserdev.habitly.domain.entity

data class Transaction(
    val id:Int,
    val amountType:AmountType,
    val amount:Double,
    val category:String,
    val date:String,
){
    enum class AmountType{
        INCOME,
        EXPENSE
    }
}
