package com.simplechat.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.simplechat.dto.ChatMessageDTO;
import com.simplechat.dto.MemberDTO;
import com.simplechat.service.ChatRoomService;
import com.simplechat.service.ChatService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ChatController {
    
	private final ChatRoomService chatRoomService;
	private final ChatService chatService;
	private final SimpMessagingTemplate messagingTemplate;
//	방별로 주소로 보내기 위해 주입
    
    
    @GetMapping("/chat/{roomId}")
    public String chatPage(@PathVariable("roomId") int roomId, HttpSession session, Model model) {
        MemberDTO loginMember = (MemberDTO) session.getAttribute("loginMember");
        if (loginMember == null) return "redirect:/member/login";
        // 이 방 멤버가 아니면 입장 불가 → 방 목록으로
        if (!chatRoomService.isMember(roomId, loginMember.getMemberLoginid())) return "redirect:/";
        model.addAttribute("memberName", loginMember.getMemberName());
        model.addAttribute("room", chatRoomService.getRoom(roomId));
//      이 방의 이전 대화
        model.addAttribute("messages", chatService.getRecentMessages(roomId));
        model.addAttribute("invitables", chatRoomService.getInvitableMembers(roomId));
        return "chat";
    }
    
//    일반 메시지
    @MessageMapping("/chat.send")
    public void sendMessage(ChatMessageDTO message) {
    	message.setMessageType("CHAT");
    	chatService.save(message);
//    	이 메시지가 속한 방의 구독자에게만 전송
    	messagingTemplate.convertAndSend("/topic/room/" + message.getRoomId(), message);
    	
    	
    }

}
