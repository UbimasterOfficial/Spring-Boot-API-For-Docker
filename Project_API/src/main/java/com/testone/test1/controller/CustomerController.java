package com.testone.test1.controller;

import com.testone.test1.dto.CustomerDTO;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("api/v1/customer")

public class CustomerController {

    @PostMapping("/save-customer")
    public String saveCustomer(@RequestBody CustomerDTO newCustomer) {

        String name = newCustomer.getName();
        System.out.println("Save Customer ID: "+ name);
        return ("Saved "+name);
    }

}
