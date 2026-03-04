package org.example.nearbyresturant.resources

import org.example.nearbyresturant.service.NearByResturantService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping
class NearByBusinessController(
    val nearByResturantService: NearByResturantService,
) {

    /*
    *
    *
    * curl --location 'http://localhost:8080/search/latitude/40.6105/longitude/-74.0059?radius=10'
    *
    * */
    @GetMapping("/search/latitude/{latitude}/longitude/{longitude}")
    fun search(
        @PathVariable(value = "latitude") latitude: Double,
        @PathVariable(value = "longitude") longitude: Double,
        @RequestParam(value = "radius") radiusInKm: Double,
    ): List<UUID> {

        // Basic Sanity Check
        if (latitude < -90 || latitude > 90) throw IllegalArgumentException("Latitude must be between -90 and 90")
        if (longitude < -180 || longitude > 180) throw IllegalArgumentException("Longitude must be between -180 and 180")

        return nearByResturantService.findNearbyBusinesses(
            lat = latitude,
            lon = longitude,
            radiusKm = radiusInKm,
        )
    }
}
