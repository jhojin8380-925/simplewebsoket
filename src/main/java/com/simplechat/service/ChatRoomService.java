package com.simplechat.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.simplechat.dto.ChatRoomDTO;
import com.simplechat.dto.MemberDTO;
import com.simplechat.mapper.ChatRoomMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChatRoomService {

	private final ChatRoomMapper chatRoomMapper;

//	방 만들기 + 만든 사람을 첫 멤버로 등록 -> 새 방번호 반환
	public int createRoom(String roomName, String creatorLoginid) {

		ChatRoomDTO room = new ChatRoomDTO();

		room.setRoomName(roomName);
		room.setCreatedBy(creatorLoginid);

//		방 만들기
		chatRoomMapper.insertRoom(room); // room.roomId가 채워짐
		chatRoomMapper.insertRoomMember(room.getRoomId(), creatorLoginid);
		return room.getRoomId();
	}

//	자신이 속한 채팅방 목록 가져오기
	public List<ChatRoomDTO> getMyRooms(String loginid) {
		return chatRoomMapper.findRoomsByMember(loginid);
	}

//	채팅방 1개 정보 가져오기
	public ChatRoomDTO getRoom(int roomId) {
		return chatRoomMapper.findRoomById(roomId);
	}

//	자신이 속한 방인지 확인
	public boolean isMember(int roomId, String loginId) {
		return chatRoomMapper.countMembership(roomId, loginId) > 0;
	}
	
//  초대 = 방 멤버로 추가 (이미 멤버면 무시)
	public void invite(int roomId, String loginid) {
		if (!isMember(roomId, loginid))
			chatRoomMapper.insertRoomMember(roomId, loginid);
	}

//  나가기 = 방 멤버에서 삭제
	public void leave(int roomId, String loginid) {
		chatRoomMapper.deleteRoomMember(roomId, loginid);
	}

//  초대 가능한 회원 목록
	public List<MemberDTO> getInvitableMembers(int roomId) {
		return chatRoomMapper.findInvitableMembers(roomId);
	}
}
