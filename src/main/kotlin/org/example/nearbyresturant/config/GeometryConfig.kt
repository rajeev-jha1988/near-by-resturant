package org.example.nearbyresturant.config

import org.locationtech.jts.geom.GeometryFactory
import org.locationtech.jts.geom.PrecisionModel
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class GeometryConfig {
    @Bean
    fun precisionModel(): GeometryFactory = GeometryFactory(PrecisionModel(), 4326)
}
