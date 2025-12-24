package com.hcl.cms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.cms.dto.AdminRequest;
import com.hcl.cms.dto.ClaimProcessingRequest;
import com.hcl.cms.dto.JwtResponse;
import com.hcl.cms.dto.MemberApprovalRequest;
import com.hcl.cms.service.AdminService;
import com.hcl.cms.service.ClaimService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin")
@SecurityRequirement(name = "bearerAuth")
public class AdminController {
 
	@Autowired
    private AdminService adminService;
	
	@Autowired
	private ClaimService claimService;
 
    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody AdminRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(adminService.register(request));
    }
 
    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@Valid @RequestBody AdminRequest request) {
        return ResponseEntity.ok(adminService.login(request));
    }
    
    @PostMapping("/member/approval")
    public ResponseEntity<String> approveMember(@RequestBody MemberApprovalRequest request) {
        String response = adminService.approveOrRejectMember(request);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/claims/process")
    public ResponseEntity<String> processClaim(@RequestBody ClaimProcessingRequest request) {
        String result = claimService.processClaim(request);
        return ResponseEntity.ok(result);
    }
}
