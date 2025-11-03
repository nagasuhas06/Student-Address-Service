package com.example.student_service;

import com.example.student_service.entity.Address;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(value = "ADDRESS-SERVICE")
public interface Feign {

    @PostMapping("/address")
    public Address saveAddress(@RequestBody Address address);

    @GetMapping("/address/{id}")
    public Address getAddress(@PathVariable int id);


}
