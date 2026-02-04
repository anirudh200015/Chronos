package com.Capstone.Chronos.Entity;

public class BuildResponse {

	private Boolean building;
	private String result;
	public BuildResponse(Boolean building, String result) {
		super();
		this.building = building;
		this.result = result;
	}
	public Boolean isBuilding() {
		return building;
	}
	public void setBuilding(Boolean building) {
		this.building = building;
	}
	public String getResult() {
		return result;
	}
	public void setResult(String result) {
		this.result = result;
	}
	
	
}
