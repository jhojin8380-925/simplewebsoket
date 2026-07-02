package com.simplechat.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.simplechat.dto.ChatRoomDTO;
import com.simplechat.dto.MemberDTO;

@Mapper
public interface ChatRoomMapper {

//	방 생성
	void insertRoom(ChatRoomDTO room);
	
//	멤버 추가(초대)
	void insertRoomMember(@Param("roomId") int roomId,
						@Param("loginid") String loginid);
	
//	멤버 삭제(나가기)
	void deleteRoomMember(@Param("roomId") int roomId,
						@Param("loginid") String loginid);

//	내가 속한 방 
	List<ChatRoomDTO> findRoomsByMember(String loginid);
	
//	방정보
	ChatRoomDTO findRoomById(int roomId);
	
//	멤버인지 확인
	int countMembership(@Param("roomId") int roomId, 
					@Param("loginid") String loginid);
	
//	초대 가능한 회원
	List<MemberDTO> findInvitableMembers(int roomId);
	
	
}
