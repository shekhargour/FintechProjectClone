package Model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Customers")
public class Customer {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long entryNo; // entry no (pk: auto-gen)

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true, length = 15)
    private String mobileNo;

    @Column(nullable = false, unique = true, length = 12)
    private String aadharNo;

    @Column(nullable = false)
    private String os; // Operating System (Android/iOS/etc.)

    @Column(nullable = false, unique = true)
    private String bankAccount;

    @Column(nullable = false, length = 11)
    private String ifsc;

    @Column(nullable = false)
    private String bankName;

    @Column(nullable = false)
    private String branchLocation;

 // Unique Id for discovering the payer/payee details and linked acc no.
    @Column(nullable = false, unique = true)
    private String paymentUniqueAddress; 

    @Column(nullable = false)
    private LocalDate dob;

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
	
	

	public Customer(Long entryNo, String name, String mobileNo, String aadharNo, String os, String bankAccount,
			String ifsc, String bankName, String branchLocation, String paymentUniqueAddress, LocalDate dob) {
		super();
		this.entryNo = entryNo;
		this.name = name;
		this.mobileNo = mobileNo;
		this.aadharNo = aadharNo;
		this.os = os;
		this.bankAccount = bankAccount;
		this.ifsc = ifsc;
		this.bankName = bankName;
		this.branchLocation = branchLocation;
		this.paymentUniqueAddress = paymentUniqueAddress;
		this.dob = dob;
	}

	@Override
	public String toString() {
		return "Customer [entryNo=" + entryNo + ", name=" + name + ", mobileNo=" + mobileNo + ", aadharNo=" + aadharNo
				+ ", os=" + os + ", bankAccount=" + bankAccount + ", ifsc=" + ifsc + ", bankName=" + bankName
				+ ", branchLocation=" + branchLocation + ", paymentUniqueAddress=" + paymentUniqueAddress + ", dob="
				+ dob + "]";
	}
    
    
    
    
    
    
}
