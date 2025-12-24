package com.hcl.cms.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.hcl.cms.entity.Admin;
import com.hcl.cms.repository.AdminRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	@Autowired
	private AdminRepository adminRepository;

	@Override
	public UserDetails loadUserByUsername(String adminId) throws UsernameNotFoundException {
		Admin admin = adminRepository.findByAdminId(adminId)
				.orElseThrow(() -> new UsernameNotFoundException("Admin not found"));

		return new org.springframework.security.core.userdetails.User(admin.getAdminId(), admin.getPassword(),
				new ArrayList<>());
	}
}