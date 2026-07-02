package com.simplechat.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.simplechat.dto.ChatMessageDTO;
import com.simplechat.mapper.ChatMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChatService {
	
	private final ChatMapper chatMapper;

//	메시지 1개 저장
	public void save(ChatMessageDTO message) {
		chatMapper.insertMessage(message);
	}
	
//	특정 방의 이전 대화 목록 조회(입장 시 화면에 미리 보여주기)
	public List<ChatMessageDTO> getRecentMessages(int roomId){
		return chatMapper.findRecentMessages(roomId);
	}
	
}

