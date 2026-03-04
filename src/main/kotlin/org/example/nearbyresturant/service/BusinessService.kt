package org.example.nearbyresturant.service

import org.example.nearbyresturant.dto.BusinessDto
import org.example.nearbyresturant.model.Business
import java.util.UUID

interface BusinessService {
    fun save(business: BusinessDto): Business

    fun delete(businessId: UUID)
}
