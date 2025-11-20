package org.sid.rentalcars.locationvoiture_service.repositories;


import org.sid.rentalcars.locationvoiture_service.entities.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path = "cars")
public interface CarRepository extends JpaRepository<Car, Long> {
}

