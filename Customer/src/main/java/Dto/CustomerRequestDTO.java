package Dto;

import java.time.LocalDate;

public class CustomerRequestDTO {

	
	private String name;
    private String mobileNo;
    private String aadharNo;
    private String os;
    private String bankAccount;
    private String ifsc;
    private String bankName;
    private String branchLocation;
    private String paymentUniqueAddress;
    private LocalDate dob;

    // Getters and Setters

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getMobileNo() {
        return mobileNo;
    }
    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getAadharNo() {
        return aadharNo;
    }
    public void setAadharNo(String aadharNo) {
        this.aadharNo = aadharNo;
    }

    public String getOs() {
        return os;
    }
    public void setOs(String os) {
        this.os = os;
    }

    public String getBankAccount() {
        return bankAccount;
    }
    public void setBankAccount(String bankAccount) {
        this.bankAccount = bankAccount;
    }

    public String getIfsc() {
        return ifsc;
    }
    public void setIfsc(String ifsc) {
        this.ifsc = ifsc;
    }

    public String getBankName() {
        return bankName;
    }
    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBranchLocation() {
        return branchLocation;
    }
    public void setBranchLocation(String branchLocation) {
        this.branchLocation = branchLocation;
    }

    public String getPaymentUniqueAddress() {
        return paymentUniqueAddress;
    }
    public void setPaymentUniqueAddress(String paymentUniqueAddress) {
        this.paymentUniqueAddress = paymentUniqueAddress;
    }

    public LocalDate getDob() {
        return dob;
    }
    public void setDob(LocalDate dob) {
        this.dob = dob;
    }
}

