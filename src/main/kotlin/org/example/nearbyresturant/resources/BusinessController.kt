package org.example.nearbyresturant.resources

import org.example.nearbyresturant.dto.BusinessDto
import org.example.nearbyresturant.service.BusinessService
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/business")
class BusinessController(
    val businessService: BusinessService,
) {
    @PostMapping
    fun createBusiness(
        @RequestBody businessDto: BusinessDto,
    ) {
        businessService.save(businessDto)
    }

    @DeleteMapping("/{businessId}")
    fun deleteBusiness(
        @PathVariable businessId: UUID,
    ) {
        businessService.delete(businessId)
    }
}
