package org.sid.rentalcars.rental_service.feign;


import org.sid.rentalcars.rental_service.dto.CarDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "car-service", url = "${car.service.url}")
public interface CarClient {

    @GetMapping("/cars/{id}")
    CarDto getCarById(@PathVariable("id") Long id);

    @PutMapping("/cars/{id}/availability")
    void updateAvailability(@PathVariable("id") Long id,
                            @RequestParam("available") boolean available);
}
