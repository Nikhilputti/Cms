package com.hcl.cms.service;

import com.hcl.cms.dto.MemberLoginRequest;
import com.hcl.cms.dto.MemberRequest;

public interface MemberService {
    String registerMember(MemberRequest request);
    String login(MemberLoginRequest request);
}
