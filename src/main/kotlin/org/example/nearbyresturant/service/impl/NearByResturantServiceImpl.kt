package org.example.nearbyresturant.service.impl

import com.github.davidmoten.geo.GeoHash
import org.example.nearbyresturant.repository.BusinessGeoHashRepository
import org.example.nearbyresturant.service.NearByResturantService
import org.locationtech.jts.geom.Coordinate
import org.locationtech.jts.geom.GeometryFactory
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class NearByResturantServiceImpl(
    val geoHashRepository: BusinessGeoHashRepository,
    val geometryFactory: GeometryFactory,
) : NearByResturantService {
    override fun findNearbyBusinesses(
        lat: Double,
        lon: Double,
        radiusKm: Double,
    ): List<UUID> {
        // Enforce the 50KM SLA limit
        val finalRadius = radiusKm.coerceAtMost(50.0)
        val radiusMeters = finalRadius * 1000.0

        // 1. Determine precision based on your scale
        val precision =
            when {
                finalRadius <= 2.0 -> 6 // ~1.2km boxes
                finalRadius <= 25.0 -> 5 // ~5km boxes
                else -> 4 // ~39km boxes
            }

        // 1. Point for PostGIS must be (Longitude, Latitude)
        val userPoint = geometryFactory.createPoint(Coordinate(lon, lat))

        // 2. Geohash for Library usually takes (Latitude, Longitude)
        val centerHash = GeoHash.encodeHash(lat, lon, precision) // Use 5 for 10km radius
        val neighbors = GeoHash.neighbours(centerHash).plus(centerHash)
        val prefixes = neighbors.map { "$it%" }.toTypedArray()



       return  geoHashRepository
            .findBusinessIdByNeighbourGeoHashAndRadius(prefixes, userPoint, radiusMeters).map { it.businessId }


    }
}
