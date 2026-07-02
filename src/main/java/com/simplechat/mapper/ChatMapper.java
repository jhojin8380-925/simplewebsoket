package com.simplechat.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.simplechat.dto.ChatMessageDTO;

@Mapper
public interface ChatMapper {

//	메시지 1개를 CHAT_MESSAGE테이블에 저장
	void insertMessage(ChatMessageDTO message);
	
//	특정 방의 메시지를 시간순으로 조회
	List<ChatMessageDTO> findRecentMessages(int roomId);
}
