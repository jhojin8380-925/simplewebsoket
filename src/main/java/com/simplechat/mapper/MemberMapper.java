package com.simplechat.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.simplechat.dto.MemberDTO;

@Mapper
public interface MemberMapper {
   // 회원 1명 저장 (회원가입)
    void insertMember(MemberDTO member);
    
 // 로그인 아이디로 회원 1명 조회 (로그인 확인 / 아이디 중복 검사)
    MemberDTO findByLoginid(String memberLoginid);

}

