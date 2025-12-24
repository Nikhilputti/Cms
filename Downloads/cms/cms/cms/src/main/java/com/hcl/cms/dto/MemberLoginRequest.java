package com.hcl.cms.dto;

public class MemberLoginRequest {
	private String memberId;
	private String password;

	public MemberLoginRequest(String memberId, String password) {
		super();
		this.memberId = memberId;
		this.password = password;
	}

	public MemberLoginRequest() {
		super();
	}

	public String getMemberId() {
		return memberId;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

}
