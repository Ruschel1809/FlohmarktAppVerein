package com.ruschhel.minimamiapp.network

import com.ruschhel.minimamiapp.network.dto.OfferDto
import retrofit2.http.GET

interface OffersApiService {

    @GET("api/items/")
    suspend fun getOffers(): List<OfferDto>
}