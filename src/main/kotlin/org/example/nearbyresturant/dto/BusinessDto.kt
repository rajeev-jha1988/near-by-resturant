package org.example.nearbyresturant.dto

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.persistence.Column
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import org.example.nearbyresturant.model.Business
import org.example.nearbyresturant.model.BusinessType
import java.util.UUID

data class BusinessDto(
    @JsonProperty("name")
    val name: String,
    @JsonProperty("address")
    val address: String,
    @JsonProperty("type")
    @Enumerated(EnumType.STRING)
    val type: BusinessType,
    @JsonProperty("longitude")
    val longitude: Double,
    @JsonProperty("latitude")
    val latitude: Double,
    @Column(name = "country")
    val country: String,
) {
    fun toBusinessModel(): Business =
        Business(
            id = UUID.randomUUID(),
            name = this.name,
            address = this.address,
            type = this.type,
            longitude = this.longitude,
            latitude = this.latitude,
            country = this.country,
        )
}
