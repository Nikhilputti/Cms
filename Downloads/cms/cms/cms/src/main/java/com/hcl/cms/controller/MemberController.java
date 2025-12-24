package com.hcl.cms.controller;

import org.springframework.beans.factory.annotation.Autowired;

//controller/MemberController.java

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.cms.dto.MemberLoginRequest;
import com.hcl.cms.dto.MemberLoginResponse;
import com.hcl.cms.dto.MemberRequest;
import com.hcl.cms.service.MemberService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/members")
public class MemberController {
	
	@Autowired
	private MemberService memberService;

	@PostMapping("/register")
	public ResponseEntity<String> register(@Valid @RequestBody MemberRequest request) {
		String message = memberService.registerMember(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(message);
	}
	
	@PostMapping("/login")
	public ResponseEntity<MemberLoginResponse> login(@RequestBody MemberLoginRequest request) {
	    String token = memberService.login(request);
	    return ResponseEntity.ok(new MemberLoginResponse(token));
	}
}
