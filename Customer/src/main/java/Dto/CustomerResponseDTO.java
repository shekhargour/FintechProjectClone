package Dto;

import java.time.LocalDate;

public class CustomerResponseDTO {

	private Long entryNo;
    private String name;
    private String mobileNo;
    private String bankName;
    private String paymentUniqueAddress;
    private LocalDate dob;

    // Getters and Setters

    public Long getEntryNo() {
        return entryNo;
    }
    public void setEntryNo(Long entryNo) {
        this.entryNo = entryNo;
    }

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

    public String getBankName() {
        return bankName;
    }
    public void setBankName(String bankName) {
        this.bankName = bankName;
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
