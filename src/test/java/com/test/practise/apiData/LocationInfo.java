package com.test.practise.apiData;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "lat", "lng" })
public class LocationInfo {

	@JsonProperty("lat")
	private double lat;

	@JsonProperty("lng")
	private double lng;

	// Getters and setters...

	public double getLat() {
		return lat;
	}

	public void setLat(double lat) {
		this.lat = lat;
	}

	public double getLng() {
		return lng;
	}

	public void setLng(double lng) {
		this.lng = lng;
	}
}
