package org.example.nearbyresturant.service

import java.util.UUID

interface NearByResturantService {
    fun findNearbyBusinesses(
        lat: Double,
        lon: Double,
        radiusKm: Double,
    ): List<UUID>
}
