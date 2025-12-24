package com.hcl.cms.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.hcl.cms.dto.MemberLoginRequest;
import com.hcl.cms.dto.MemberRequest;
import com.hcl.cms.entity.Member;
import com.hcl.cms.enums.MemberStatus;
import com.hcl.cms.exeption.ResourceAlreadyExistsException;
import com.hcl.cms.exeption.ResourceNotFoundException;
import com.hcl.cms.repository.MemberRepository;
import com.hcl.cms.security.JwtUtil;
import com.hcl.cms.service.MemberService;

@Service
public class MemberServiceImpl implements MemberService {

	@Autowired
	private MemberRepository memberRepository;
	
	@Autowired
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
	
	@Autowired
	private JwtUtil jwtUtil;

	@Override
	public String registerMember(MemberRequest request) {
		if (memberRepository.findByMemberId(request.getMemberId()).isPresent()) {
			throw new ResourceAlreadyExistsException("Member ID already registered");
		}

		Member member = new Member();
		member.setFirstName(request.getFirstName());
		member.setLastName(request.getLastName());
		member.setAge(request.getAge());
		member.setGender(request.getGender());
		member.setContactNumber(request.getContactNumber());
		member.setMemberId(request.getMemberId());
		member.setPassword(request.getPassword());// hash later
		member.setApproved(false);

		memberRepository.save(member);
		return "Your details are submitted successfully";
	}

	@Override
	public String login(MemberLoginRequest request) {
		Member member = memberRepository.findByMemberId(request.getMemberId())
				.orElseThrow(() -> new ResourceNotFoundException("Member not found"));

		if (!encoder.matches(request.getPassword(), member.getPassword())) {
			throw new RuntimeException("Invalid credentials");
		}

		if (!member.getStatus().equals(MemberStatus.APPROVED)) {
			throw new RuntimeException("Member not approved by admin");
		}

		return jwtUtil.generateToken(member.getMemberId());
	}

}