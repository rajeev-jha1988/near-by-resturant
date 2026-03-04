package org.example.nearbyresturant.repository

import org.example.nearbyresturant.model.BusinessGeoHashMapping
import org.locationtech.jts.geom.Point
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface BusinessGeoHashRepository : JpaRepository<BusinessGeoHashMapping, UUID> {
    fun deleteByBusinessId(businessId: UUID)

    @Query(
        """
       SELECT * FROM business_geo_hash_mapping 
        WHERE geohash LIKE ANY (:prefixes) 
          AND ST_DWithin(
              CAST(geom AS geography), 
              CAST(:userPoint AS geography), 
              :radiusMeters
          )
    """,
        nativeQuery = true,
    )
    fun findBusinessIdByNeighbourGeoHashAndRadius(
        prefixes: Array<String>,
        userPoint: Point,
        radiusMeters: Double,
    ): List<BusinessGeoHashMapping>
}
