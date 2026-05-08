package com.ruschhel.minimamiapp.data
import com.ruschhel.minimamiapp.model.Offer

interface OffersRepository {
    suspend fun getOffers(): List<Offer>
}