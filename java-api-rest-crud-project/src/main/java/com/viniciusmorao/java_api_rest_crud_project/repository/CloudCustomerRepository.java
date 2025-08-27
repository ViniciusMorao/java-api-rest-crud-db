package com.viniciusmorao.java_api_rest_crud_project.repository;

import com.viniciusmorao.java_api_rest_crud_project.model.CloudCustomer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CloudCustomerRepository extends JpaRepository<CloudCustomer, String> {


}

