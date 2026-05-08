package com.ruschhel.minimamiapp.data

import com.ruschhel.minimamiapp.network.dto.OfferDto
import retrofit2.http.GET

import com.ruschhel.minimamiapp.model.Offer
import com.ruschhel.minimamiapp.network.NetworkModule
import com.ruschhel.minimamiapp.network.dto.toOffer
import android.util.Log


interface OffersApiService {

    @GET("api/items/")
    suspend fun getOffers(): List<OfferDto>
}

class NetworkOffersRepository : OffersRepository {

    private val api = NetworkModule.offersApiService

    override suspend fun getOffers(): List<Offer> {
        Log.d("API_TEST", "Starte API Call…")
        val dtoList = api.getOffers()
        Log.d("API_TEST", "Antwort erhalten: ${dtoList.size} Angebote")
        return dtoList.map { it.toOffer() }
    }
}
