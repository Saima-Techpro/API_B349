package com.pojos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;

@JsonIgnoreProperties(ignoreUnknown = true)
public class JsonPlaceHolderPojo implements Serializable {

	/*
We use wrapper class of Data types (Integer, Boolean etc.) in this class so that when we use Put or Patch methods to
update one value of the existing data, we can send null values as well If we use primitive int, or boolean,
we will get NullPointerException for Put or Patch methods.

 */
	private Integer userId;
	private String title;
	private Boolean completed;

	public JsonPlaceHolderPojo() {
	}

	public JsonPlaceHolderPojo(Integer userId, String title, Boolean completed) {
		this.userId = userId;
		this.title = title;
		this.completed = completed;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Boolean getCompleted() {
		return completed;
	}

	public void setCompleted(Boolean completed) {
		this.completed = completed;
	}

	@Override
	public String toString() {
		return "{" +
				"userId=" + userId +
				", title='" + title + '\'' +
				", completed=" + completed +
				'}';
	}
}