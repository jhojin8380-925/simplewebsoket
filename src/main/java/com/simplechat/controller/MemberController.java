package com.simplechat.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.simplechat.dto.MemberDTO;
import com.simplechat.service.MemberService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/member")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    // 회원가입 화면 보여주기
    @GetMapping("/signup")
    public String signupForm() {
        return "signup"; // templates/signup.html
    }

    // 회원가입 처리
    //   @RequestParam("memberLoginid") : 폼의 name="memberLoginid" 값을 받는다.
    //    
    @PostMapping("/signup")
    public String signup(@RequestParam("memberLoginid") String memberLoginid,
                         @RequestParam("memberName") String memberName,
                         @RequestParam("memberPwd") String memberPwd,
                         Model model) {
        // 폼 입력값을 DTO에 담기
        MemberDTO member = new MemberDTO();
        member.setMemberLoginid(memberLoginid);
        member.setMemberName(memberName);
        member.setMemberPwd(memberPwd);

        boolean success = memberService.signup(member);
        if (!success) {
            model.addAttribute("error", "이미 사용 중인 아이디입니다.");
            return "signup"; // 다시 가입 화면 (에러 메시지와 함께)
        }
        return "redirect:/member/login"; // 성공 → 로그인 화면으로
    }

    // 로그인 화면 보여주기
    @GetMapping("/login")
    public String loginForm() {
        return "login"; // templates/login.html
    }

    // 로그인 처리
    @PostMapping("/login")
    public String login(@RequestParam("memberLoginid") String memberLoginid,
                        @RequestParam("memberPwd") String memberPwd,
                        HttpSession session,
                        Model model) {
        MemberDTO member = memberService.login(memberLoginid, memberPwd);
        if (member == null) {
            model.addAttribute("error", "아이디 또는 비밀번호가 올바르지 않습니다.");
            return "login"; // 실패 → 다시 로그인 화면
        }
        // 성공 → 세션에 로그인 정보 저장("loginMember" 이름표)
        session.setAttribute("loginMember", member);
        return "redirect:/"; // 첫 화면(추후 채팅방)으로
    }

    // 로그아웃
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // 세션 비우기 → 로그인 정보 삭제
        return "redirect:/member/login";
    }
}