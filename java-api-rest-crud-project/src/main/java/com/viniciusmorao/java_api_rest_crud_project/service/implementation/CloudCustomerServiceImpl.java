package com.viniciusmorao.java_api_rest_crud_project.service.implementation;

import com.viniciusmorao.java_api_rest_crud_project.model.CloudCustomer;
import com.viniciusmorao.java_api_rest_crud_project.repository.CloudCustomerRepository;
import com.viniciusmorao.java_api_rest_crud_project.service.CloudCustomerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CloudCustomerServiceImpl implements CloudCustomerService {
    CloudCustomerRepository cloudCustomerRepository;

    public CloudCustomerServiceImpl(CloudCustomerRepository cloudCustomerRepository) {
        this.cloudCustomerRepository = cloudCustomerRepository;
    }

    @Override
    public String createCloudCustomer(CloudCustomer cloudCustomer) {
        cloudCustomerRepository.save(cloudCustomer);
        return "Success Create";
    }

    @Override
    public String updateCloudCustomer(CloudCustomer cloudCustomer) {
        cloudCustomerRepository.save(cloudCustomer);
        return "Success Updated";
    }

    @Override
    public String deleteCloudCustomer(String cloudCustomerId) {
        cloudCustomerRepository.deleteById(cloudCustomerId);
        return "Success Deleted";
    }

    @Override
    public CloudCustomer getCloudCustomer(String cloudCustomerId) {
        return cloudCustomerRepository.findById(cloudCustomerId).get();
    }

    @Override
    public List<CloudCustomer> getAllCloudCustomer() {
        return cloudCustomerRepository.findAll();
    }
}
