package com.simplechat.dto;

import lombok.Data;

@Data
public class ChatRoomDTO {

	private int roomId; // 방 번호
	private String roomName; // 방 이름
	private String createdBy; // 만든 사람 아이디	
	
}
