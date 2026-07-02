package com.simplechat.dto;

import lombok.Data;

@Data
public class ChatMessageDTO {
	private int chatId;
	private int roomId;
	private String sender; // 보낸 사람 이름
	private String content; // 메시지 내용
	private String messageType; // CHAT(일반) / JOIN(입장) / LEAVE(퇴장)
	
	
}
