package com.simplechat.service;

import org.springframework.stereotype.Service;

import com.simplechat.dto.MemberDTO;
import com.simplechat.mapper.MemberMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberService {
   
   private final MemberMapper memberMapper;

    // 회원가입: 성공 true, 아이디 중복이면 false
    public boolean signup(MemberDTO member) {
        // 1) 같은 아이디가 이미 있는지 확인
        MemberDTO existing = memberMapper.findByLoginid(member.getMemberLoginid());
        if (existing != null) {
            return false; // 이미 있는 아이디 → 가입 실패
        }
        // 2) 없으면 새 회원 저장
        memberMapper.insertMember(member);
        return true;
    }
    
 // 로그인: 맞으면 회원 정보, 틀리면 null
    public MemberDTO login(String loginid, String pwd) {
        MemberDTO member = memberMapper.findByLoginid(loginid);
        // 회원이 있고, 비밀번호까지 같으면 로그인 성공
        if (member != null && member.getMemberPwd().equals(pwd)) {
            return member;
        }
        return null; // 아이디 없거나 비번 틀림
    }
    
    // -- 로그인 아이디로 회원 조회(초대 알림에 이름 넣기)
    public MemberDTO findByLoginId(String loginid) {
    	return memberMapper.findByLoginid(loginid);
    }
    
}












