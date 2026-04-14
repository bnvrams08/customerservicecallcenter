package com.base;
import com.business_layer.CustomerQueueManager;
public class Customer {
    private String name;
    private int serialNumber;
    private String contactNumber;
    private String mailId;
    private String query;
    private String timeStamp;
    private boolean isVip;
    public Customer(String name, int serialNumber, String contactNumber,
                    String mailId, String query, boolean isVip) {
        this.name = name;
    this.serialNumber = CustomerQueueManager.generateSerialNumber();
        this.contactNumber = contactNumber;
        this.mailId = mailId;
        this.query = query;
        this.isVip = isVip;
        this.timeStamp=CustomerQueueManager.captureTimeDate();
    }
    public boolean isVip() {
        return isVip;
    }
    public int getSerialNumber() {
        return serialNumber;
    }
    @Override
    public String toString() {
        return "Customer [Name=" + name +
                ", ID=" + serialNumber +
                ", Phone=" + contactNumber +
                ", Email=" + mailId +
                ", Query=" + query +
                ", VIP=" + isVip + "]";
    }
	public String getName() {
		return name;
	}
	public String getContactNumber() {
		return contactNumber;
	}
	public String getMailId() {
		return mailId;
	}
	public String getQuery() {
		return query;
	}
	public String getTimeStamp() {
		return timeStamp;
	}
	public void setTimeStamp(String timeStamp) {
		this.timeStamp = timeStamp;
	}
}