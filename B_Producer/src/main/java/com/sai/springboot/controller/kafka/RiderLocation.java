package com.sai.springboot.controller.kafka;

public class RiderLocation {

	
	private String riderId;
	private String latitude;
	private String longitude;
	public String getRiderId() {
		return riderId;
	}
	public void setRiderId(String riderId) {
		this.riderId = riderId;
	}
	public String getLatitude() {
		return latitude;
	}
	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}
	public String getLongitude() {
		return longitude;
	}
	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}
	public RiderLocation() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RiderLocation(String riderId, String latitude, String longitude) {
		super();
		this.riderId = riderId;
		this.latitude = latitude;
		this.longitude = longitude;
	}
	@Override
	public String toString() {
		return "RiderLocation [riderId=" + riderId + ", latitude=" + latitude + ", longitude=" + longitude + "]";
	}
	
	
	
}
