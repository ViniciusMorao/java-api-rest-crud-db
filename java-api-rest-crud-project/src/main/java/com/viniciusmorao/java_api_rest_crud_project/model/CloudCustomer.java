package com.viniciusmorao.java_api_rest_crud_project.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="cloud_customer_info")
public class CloudCustomer {
    @Id
    private String customerId;
    private String customerName;
    private String customerAddress;
    private String customerPhoneNumber;

    public CloudCustomer() {
    }
    public CloudCustomer(String customerAddress, String customerId, String customerName, String customerPhoneNumber) {
        this.customerId = customerId;
        this.customerAddress = customerAddress;
        this.customerName = customerName;
        this.customerPhoneNumber = customerPhoneNumber;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerPhoneNumber() {
        return customerPhoneNumber;
    }

    public void setCustomerPhoneNumber(String customerPhoneNumber) {
        this.customerPhoneNumber = customerPhoneNumber;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }
}

