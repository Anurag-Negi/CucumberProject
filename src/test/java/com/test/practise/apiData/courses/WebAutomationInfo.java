package com.test.practise.apiData.courses;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"courseTitle", "price"})
public class WebAutomationInfo {
    @JsonProperty("courseTitle")
    private String courseTitle;

    @JsonProperty("price")
    private String price;

    // Getters and setters
    // ...

    public String getCourseTitle() {
        return courseTitle;
    }

    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }
}
