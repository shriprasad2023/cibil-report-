package com.test.test.entity;

import java.time.LocalDate;

import com.test.test.utility.LocalDateStringConverter;

import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "product_details")
public class ProductDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String txntype;
    private String sourceRegistrationId;

    @Convert(converter = LocalDateStringConverter.class)
    private LocalDate sourceTransDate; // Stored as Date in DB

    private String productCode;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTxntype() {
        return txntype;
    }

    public void setTxntype(String txntype) {
        this.txntype = txntype;
    }

    public String getSourceRegistrationId() {
        return sourceRegistrationId;
    }

    public void setSourceRegistrationId(String sourceRegistrationId) {
        this.sourceRegistrationId = sourceRegistrationId;
    }

    public LocalDate getSourceTransDate() {
        return sourceTransDate;
    }

    public void setSourceTransDate(LocalDate sourceTransDate) {
        this.sourceTransDate = sourceTransDate;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }
}
