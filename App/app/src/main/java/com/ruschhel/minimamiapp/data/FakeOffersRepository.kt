package com.ruschhel.minimamiapp.data

import com.ruschhel.minimamiapp.model.Offer
import kotlinx.coroutines.delay

class FakeOffersRepository : OffersRepository {

    override suspend fun getOffers(): List<Offer> {
        // später rufst du hier deine Django-API auf
        delay(500) // simuliert "Laden"
        return listOf(
            Offer(
                id = 1,
                title = "Strampler Set Gr. 62–68",
                sizeOrAge = "62–68",
                city = "Neumarkt",
                price = 5.0,
                isGiveaway = false,
                category = "Kleidung"
            ),
            Offer(
                id = 2,
                title = "Winterjacke Gr. 110",
                sizeOrAge = "110",
                city = "Sengenthal",
                price = 0.0,
                isGiveaway = true,
                category = "Kleidung"
            ),
            Offer(
                id = 3,
                title = "Holzzug mit Schienen",
                sizeOrAge = "ab 3 Jahren",
                city = "Neumarkt",
                price = 8.0,
                isGiveaway = false,
                category = "Spielzeug"
            )
        )
    }
}