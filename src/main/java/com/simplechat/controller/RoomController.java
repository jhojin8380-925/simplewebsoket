package com.simplechat.controller;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.simplechat.dto.ChatMessageDTO;
import com.simplechat.dto.MemberDTO;
import com.simplechat.service.ChatRoomService;
import com.simplechat.service.ChatService;
import com.simplechat.service.MemberService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class RoomController {
   private final ChatRoomService chatRoomService;
   private final MemberService memberService;
   private final ChatService chatService;
   private final SimpMessagingTemplate messagingTemplate;
   // 초대 알림을 방에 실시간 전송하기
   
   // 방 목록 (첫 화면)
   @GetMapping("/")
   public String roomList(HttpSession session, Model model) {
      MemberDTO loginMember = (MemberDTO) session.getAttribute("loginMember");
      if (loginMember == null)
         return "redirect:/member/login";
      model.addAttribute("memberName", loginMember.getMemberName());
      model.addAttribute("rooms", chatRoomService.getMyRooms(loginMember.getMemberLoginid()));
      return "rooms";
   }

   // 방 만들기 → 만든 방으로 입장
   @PostMapping("/rooms")
   public String createRoom(@RequestParam("roomName") String roomName, HttpSession session) {
      MemberDTO loginMember = (MemberDTO) session.getAttribute("loginMember");
      if (loginMember == null)
         return "redirect:/member/login";
      int roomId = chatRoomService.createRoom(roomName, loginMember.getMemberLoginid());
      return "redirect:/chat/" + roomId;
   }

   // 회원 초대 (@PathVariable 로 주소의 방번호를 받음)
   @PostMapping("/rooms/{roomId}/invite")
   public String invite(@PathVariable("roomId") int roomId, @RequestParam("loginid") String loginid,
         HttpSession session) {
      MemberDTO loginMember = (MemberDTO) session.getAttribute("loginMember");
      if (loginMember == null)
         return "redirect:/member/login";
      // 방 멤버만 초대 가능
      if (chatRoomService.isMember(roomId, loginMember.getMemberLoginid()))
         chatRoomService.invite(roomId, loginid);
      
      // * 입장 알림 : '초대받은 회원' 의 이름으로
      MemberDTO invited = memberService.findByLoginId(loginid);
      if(invited != null) {
    	  // 처음 들어온 사람인 경우
    	  ChatMessageDTO notice = new ChatMessageDTO();
    	  notice.setRoomId(roomId);
    	  notice.setSender(invited.getMemberName());
    	  notice.setMessageType("JOIN");
    	  notice.setContent(invited.getMemberName() + "님이 입장했습니다.");
    	  chatService.save(notice);
    	  messagingTemplate.convertAndSend("/topic/room"+roomId, notice);
      }
      return "redirect:/chat/" + roomId;
   }

   // 방 나가기 → 방 목록으로
   @PostMapping("/rooms/{roomId}/leave")
   public String leave(@PathVariable("roomId") int roomId, HttpSession session) {
      MemberDTO loginMember = (MemberDTO) session.getAttribute("loginMember");
      if (loginMember == null)
         return "redirect:/member/login";
      chatRoomService.leave(roomId, loginMember.getMemberLoginid());
      
      // - 퇴장알림 : 나간 사람 이름으로
      ChatMessageDTO notice = new ChatMessageDTO();
      notice.setRoomId(roomId);
	  notice.setSender(loginMember.getMemberName());
	  notice.setMessageType("LEAVE");
	  notice.setContent(loginMember.getMemberName() + "님이 나갔습니다.");
	  chatService.save(notice);
	  messagingTemplate.convertAndSend("/topic/room"+roomId, notice);
      
      
      return "redirect:/";
   }
}
