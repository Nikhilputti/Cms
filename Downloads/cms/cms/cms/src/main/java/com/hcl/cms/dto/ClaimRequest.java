package com.hcl.cms.dto;

public class ClaimRequest {
	private String memberId;
	private String claimType;
	private String description;
	private Double amount;
	
	public ClaimRequest(String memberId, String cliamType, String description, Double amount) {
		super();
		this.memberId = memberId;
		this.claimType = cliamType;
		this.description = description;
		this.amount = amount;
	}
	
	
	public String getClaimType() {
		return claimType;
	}


	public void setClaimType(String claimType) {
		this.claimType = claimType;
	}


	public ClaimRequest() {
		super();
	}
	public String getMemberId() {
		return memberId;
	}
	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	
	
}
