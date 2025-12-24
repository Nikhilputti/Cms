package com.hcl.cms.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hcl.cms.entity.Member;


public interface MemberRepository extends JpaRepository<Member, Long> {
	
    Optional<Member> findByMemberId(String memberId);
}
