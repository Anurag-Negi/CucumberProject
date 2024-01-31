package com.test.practise.apiData.courses;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "instructor", "url", "services", "expertise", "courses", "linkedIn" })
public class GetAllCoursesInfo {
	@JsonProperty("instructor")
	private String instructor;

	@JsonProperty("url")
	private String url;

	@JsonProperty("services")
	private String services;

	@JsonProperty("expertise")
	private String expertise;

	@JsonProperty("courses")
	private CoursesInfo courses;

	@JsonProperty("linkedIn")
	private String linkedIn;

	// Getters and setters
	public String getInstructor() {
		return instructor;
	}

	public void setInstructor(String instructor) {
		this.instructor = instructor;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getServices() {
		return services;
	}

	public void setServices(String services) {
		this.services = services;
	}

	public String getExpertise() {
		return expertise;
	}

	public void setExpertise(String expertise) {
		this.expertise = expertise;
	}

	public CoursesInfo getCourses() {
		return courses;
	}

	public void setCourses(CoursesInfo courses) {
		this.courses = courses;
	}

	public String getLinkedIn() {
		return linkedIn;
	}

	public void setLinkedIn(String linkedIn) {
		this.linkedIn = linkedIn;
	}
}
