package com.test.test.dto;

public class ProductRequestDTO {
    private String txntype;
    private String sourceRegistrationId;
    private String sourceTransDate; // String format in request
    private String productCode;

    // Getters and Setters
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

    public String getSourceTransDate() {
        return sourceTransDate;
    }

    public void setSourceTransDate(String sourceTransDate) {
        this.sourceTransDate = sourceTransDate;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }
}
