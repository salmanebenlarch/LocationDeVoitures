package org.sid.rentalcars.rental_service.repositories;


import org.sid.rentalcars.rental_service.entities.Rental;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RentalRepository extends JpaRepository<Rental, Long> {
}
