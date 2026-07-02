package com.simplechat.dto;

import lombok.Data;

@Data
public class MemberDTO {
	
	private int memberId;
	private String memberLoginid;
	private String memberName;
	private String memberPwd;
	
}
