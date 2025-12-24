package com.hcl.cms.service;

import java.util.List;

import com.hcl.cms.dto.ClaimProcessingRequest;
import com.hcl.cms.dto.ClaimRequest;
import com.hcl.cms.dto.ClaimResponse;
import com.hcl.cms.entity.Claim;

public interface ClaimService {
	Claim raiseClaim(ClaimRequest request);
	List<ClaimResponse> getClaimsByMember(String memberId);
	String processClaim(ClaimProcessingRequest request);
}
