package com.hcl.cms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.cms.dto.ClaimRequest;
import com.hcl.cms.dto.ClaimResponse;
import com.hcl.cms.entity.Claim;
import com.hcl.cms.service.ClaimService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/member/claims")
@SecurityRequirement(name = "bearerAuth")
public class ClaimController {
 
	@Autowired
    private ClaimService claimService;
	
	
    @PostMapping("/submit")
    public ResponseEntity<Claim> submitClaim(@RequestBody ClaimRequest request) {
    	
        return ResponseEntity.ok(claimService.raiseClaim(request));
    }
    
    
    @GetMapping("{memberId}")
    public ResponseEntity<List<ClaimResponse>> getClaimsByMember(@PathVariable String memberId) {
        List<ClaimResponse> response = claimService.getClaimsByMember(memberId);
        return ResponseEntity.ok(response);
    }
    
}