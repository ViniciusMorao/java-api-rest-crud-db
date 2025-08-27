package com.viniciusmorao.java_api_rest_crud_project.controller;

import com.viniciusmorao.java_api_rest_crud_project.model.CloudCustomer;
import com.viniciusmorao.java_api_rest_crud_project.service.CloudCustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cloudcustomer")
public class CloudCustomerController {

    CloudCustomerService cloudCustomerService;
    public CloudCustomerController(CloudCustomerService cloudCustomerService) {
        this.cloudCustomerService = cloudCustomerService;
    }

    //Ler detalhes de um cliente nuvem específico no BD
    @GetMapping("{customerId}")
    public CloudCustomer getCloudCustomerDetails(@PathVariable("customerId") String customerId) {
        return cloudCustomerService.getCloudCustomer(customerId);
    }

    //Ler detalhes de todos os clientes nuvem no BD
    @GetMapping()
    public List<CloudCustomer> getAllCloudCustomerDetails() {
        return cloudCustomerService.getAllCloudCustomer();
    }

    @PostMapping
    public String createCloudCustomerDetails(@RequestBody CloudCustomer cloudCustomer) {
        cloudCustomerService.createCloudCustomer(cloudCustomer);
        return "Cloud Customer Created Successfully";
    }

    @PutMapping
    public String updateCloudCustomerDetails(@RequestBody CloudCustomer cloudCustomer) {
        cloudCustomerService.updateCloudCustomer(cloudCustomer);
        return "Cloud Customer Updated Successfully";
    }

    @DeleteMapping("{customerId}")
    public String deleteCloudCustomerDetails(@PathVariable("customerId") String customerId) {
        cloudCustomerService.deleteCloudCustomer(customerId);
        return "Cloud Customer Delete Successfully";
    }
}
