package org.example.nearbyresturant.service.impl

import org.example.nearbyresturant.dto.BusinessDto
import org.example.nearbyresturant.model.Business
import org.example.nearbyresturant.model.BusinessGeoHashMapping
import org.example.nearbyresturant.repository.BusinessGeoHashRepository
import org.example.nearbyresturant.repository.BusinessRepository
import org.example.nearbyresturant.service.BusinessService
import org.locationtech.jts.geom.Coordinate
import org.locationtech.jts.geom.GeometryFactory
import org.locationtech.jts.geom.PrecisionModel
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class BusinessServiceImpl(
    val repository: BusinessRepository,
    val businessGeoHashRepository: BusinessGeoHashRepository,
) : BusinessService {
    private val geometryFactory = GeometryFactory(PrecisionModel(), 4326)

    @Transactional
    override fun save(business: BusinessDto): Business {
        val business = repository.save(business.toBusinessModel())
        val point = geometryFactory.createPoint(Coordinate(business.latitude, business.longitude))

        businessGeoHashRepository.save(
            BusinessGeoHashMapping(
                businessId = business.id,
                geom = point,
                businessType = business.type,
            ),
        )

        return business
    }

    @Transactional
    override fun delete(businessId: UUID) {
        repository.deleteById(businessId)
        businessGeoHashRepository.deleteByBusinessId(businessId)
    }
}
