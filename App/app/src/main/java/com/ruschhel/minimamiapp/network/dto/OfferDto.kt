package com.ruschhel.minimamiapp.network.dto

import com.google.gson.annotations.SerializedName
import com.ruschhel.minimamiapp.model.Offer

data class OfferDto(
    val id: Int,
    val title: String,
    val description: String?,
    val category: String,
    @SerializedName("size_or_age")
    val sizeOrAge: String?,
    val condition: String,
    val price: Double?,
    @SerializedName("is_giveaway")
    val isGiveaway: Boolean,
    val city: String,
    @SerializedName("postal_code")
    val postalCode: String,
    @SerializedName("created_at")
    val createdAt: String
)

/**
 * Mapping-Funktion: API-DTO -> App-Model
 */
fun OfferDto.toOffer(): Offer = Offer(
    id = id,
    title = title,
    sizeOrAge = sizeOrAge ?: "",
    city = city,
    price = price,
    isGiveaway = isGiveaway,
    category = category
)