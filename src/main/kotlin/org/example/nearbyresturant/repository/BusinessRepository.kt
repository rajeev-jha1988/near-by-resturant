package org.example.nearbyresturant.repository

import org.example.nearbyresturant.model.Business
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface BusinessRepository : JpaRepository<Business, UUID>
