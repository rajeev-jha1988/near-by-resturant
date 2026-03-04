package org.example.nearbyresturant.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.Id
import jakarta.persistence.Table
import org.locationtech.jts.geom.Point
import java.util.UUID

@Entity
@Table(name = "business")
data class Business(
    @Id
    val id: UUID,
    @Column(name = "name")
    val name: String,
    @Column(name = "address")
    val address: String,
    @Column(name = "type")
    @Enumerated(EnumType.STRING)
    val type: BusinessType,
    @Column(name = "longitude")
    val longitude: Double,
    @Column(name = "latitude")
    val latitude: Double,
    @Column(name = "country")
    val country: String,
)

enum class BusinessType {
    RESTAURANT,
    BARBER_SHOP,
    GROCERY_SHOP,
    PHARMA,
}

@Entity
@Table(name = "business_geo_hash_mapping")
data class BusinessGeoHashMapping(
    @Id
    @Column(name = "business_id")
    val businessId: UUID,
    @Column(columnDefinition = "geometry(Point, 4326)")
    val geom: Point,
    @Column(name = "business_type")
    @Enumerated(EnumType.STRING)
    val businessType: BusinessType,
    @Column(name = "geohash", insertable = false, updatable = false)
    val geohash: String? = null,
)
