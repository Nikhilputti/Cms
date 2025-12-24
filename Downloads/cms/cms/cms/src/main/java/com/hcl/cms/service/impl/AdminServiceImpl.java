package com.hcl.cms.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.hcl.cms.dto.AdminRequest;
import com.hcl.cms.dto.JwtResponse;
import com.hcl.cms.dto.MemberApprovalRequest;
import com.hcl.cms.entity.Admin;
import com.hcl.cms.entity.Member;
import com.hcl.cms.enums.MemberStatus;
import com.hcl.cms.exeption.ResourceAlreadyExistsException;
import com.hcl.cms.exeption.ResourceNotFoundException;
import com.hcl.cms.repository.AdminRepository;
import com.hcl.cms.repository.MemberRepository;
import com.hcl.cms.security.JwtUtil;
import com.hcl.cms.service.AdminService;

@Service
public class AdminServiceImpl implements AdminService {

	@Autowired
	private AdminRepository adminRepository;
	
	@Autowired
	private MemberRepository memberRepository;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

	@Override
	public String register(AdminRequest request) {
		if (adminRepository.findByAdminId(request.getAdminId()).isPresent()) {
			throw new ResourceAlreadyExistsException("Admin already registered");
		}

		Admin admin = new Admin();
		admin.setAdminId(request.getAdminId());
		admin.setPassword(encoder.encode(request.getPassword()));

		adminRepository.save(admin);
		return "Admin registered successfully";
	}

	@Override
	public JwtResponse login(AdminRequest request) {
		Admin admin = adminRepository.findByAdminId(request.getAdminId())
				.orElseThrow(() -> new ResourceNotFoundException("Admin not found"));

		if (!encoder.matches(request.getPassword(), admin.getPassword())) {
			throw new RuntimeException("Invalid credentials");
		}

		String token = jwtUtil.generateToken(admin.getAdminId());
		return new JwtResponse(token);
	}
	
	
	public String approveOrRejectMember(MemberApprovalRequest request) {
	    Member member = memberRepository.findByMemberId(request.getMemberId())
	            .orElseThrow(() -> new ResourceNotFoundException("Member not found"));
	 
	    if (request.isApproval()) {
	        member.setStatus(MemberStatus.APPROVED);
	        member.setApproved(true);
	    } 
	    
	    else {
	        member.setStatus(MemberStatus.REJECTED);
	        member.setApproved(false);
	    }
	 
	    
	memberRepository.save(member);
	    return "Member " + (request.isApproval() ? "approved" : "rejected") + " successfully.";
	}
	
	
}