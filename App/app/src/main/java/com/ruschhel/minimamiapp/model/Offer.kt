package com.ruschhel.minimamiapp.model

data class Offer (
    val id: Int,
    val title: String,
    val sizeOrAge: String,
    val city: String,
    val price: Double?,      // null = zu verschenken / VB
    val isGiveaway: Boolean,
    val category: String
)