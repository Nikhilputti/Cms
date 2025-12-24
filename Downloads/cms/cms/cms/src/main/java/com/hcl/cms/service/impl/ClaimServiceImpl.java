package com.hcl.cms.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcl.cms.dto.ClaimProcessingRequest;
import com.hcl.cms.dto.ClaimRequest;
import com.hcl.cms.dto.ClaimResponse;
import com.hcl.cms.entity.Claim;
import com.hcl.cms.entity.Member;
import com.hcl.cms.enums.ClaimStatus;
import com.hcl.cms.exeption.ResourceNotFoundException;
import com.hcl.cms.repository.ClaimRepository;
import com.hcl.cms.repository.MemberRepository;
import com.hcl.cms.service.ClaimService;

@Service
public class ClaimServiceImpl implements ClaimService {

	@Autowired
	private ClaimRepository claimRepository;
	
	@Autowired
	private MemberRepository memberRepository;

	public Claim raiseClaim(ClaimRequest request) {
		Member member = memberRepository.findByMemberId(request.getMemberId())
				.orElseThrow(() -> new ResourceNotFoundException("Member not found"));

		// Create and save the claim
		Claim claim = new Claim();
		claim.setMember(member);
		claim.setClaimType(request.getClaimType());
		claim.setDescription(request.getDescription());
		claim.setAmount(request.getAmount());
		claim.setStatus(ClaimStatus.PENDING); // default status
		claim.setRemarks("Awaiting review");

		return claimRepository.save(claim);

	}

	public List<ClaimResponse> getClaimsByMember(String memberId) {
		List<Claim> claims = claimRepository.findByMember_MemberId(memberId);
		
		if (claims.isEmpty()) {
	        throw new ResourceNotFoundException("No claims found for member ID: " + memberId);
	    }

		return claims.stream().map(claim -> {
			ClaimResponse res = new ClaimResponse();
			res.setClaimId(claim.getId());
			res.setMemberId(claim.getMember().getMemberId());
			res.setClaimType(claim.getClaimType());
			res.setDescription(claim.getDescription());
			res.setStatus(claim.getStatus().name());
			res.setAmount(claim.getAmount());
			res.setRemarks(claim.getRemarks());
			return res;
		}).collect(Collectors.toList());
	}

	public String processClaim(ClaimProcessingRequest request) {
		Claim claim = claimRepository.findById(request.getClaimId())
				.orElseThrow(() -> new ResourceNotFoundException("Claim not found"));

		
		if (request.isApproved()) {
			
			claim.setStatus(ClaimStatus.APPROVED);
			claim.setAmount(request.getApprovedAmount());
			claim.setRemarks(request.getRemarks());
		} else {
			claim.setStatus(ClaimStatus.REJECTED);
			claim.setRemarks(request.getRemarks());
		}

		claimRepository.save(claim);
		return "Claim " + (request.isApproved() ? "approved" : "rejected") + " successfully.";
	}

}
