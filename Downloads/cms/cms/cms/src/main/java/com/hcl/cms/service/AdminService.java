package com.hcl.cms.service;

import com.hcl.cms.dto.AdminRequest;
import com.hcl.cms.dto.JwtResponse;
import com.hcl.cms.dto.MemberApprovalRequest;

public interface AdminService {
	
	String register(AdminRequest reuest);
	JwtResponse login(AdminRequest request);
	String approveOrRejectMember(MemberApprovalRequest request);
}
