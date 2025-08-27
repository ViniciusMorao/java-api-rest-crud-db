package com.viniciusmorao.java_api_rest_crud_project.service;

import com.viniciusmorao.java_api_rest_crud_project.model.CloudCustomer;
import java.util.List;

public interface CloudCustomerService {
    public String createCloudCustomer(CloudCustomer cloudCustomer);

    public String updateCloudCustomer(CloudCustomer cloudCustomer);

    public String deleteCloudCustomer(String cloudCustomerId);

    public CloudCustomer getCloudCustomer(String cloudCustomerId);

    public List<CloudCustomer> getAllCloudCustomer();
}
