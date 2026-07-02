package com.simplechat.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

// @EnableWebSocketMessageBroker : 웹 소켓 위에서 STOMP(메시지 규칙)를 켠다
//								=> 실시간 기능 활성화

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

//	1) 브라우저가 처음 웹소켓을 연결할 '접속 창구(엔드포인트)'
//	Shift + Alt + s  ->  v (맨 밑에)
	@Override
	public void registerStompEndpoints(StompEndpointRegistry registry) {
//		브라우저는 "/ws-chat" 주소로 연결을 시작한다
//		withSockJS() : 웹소켓이 막힌 환경에서도 동작하게 돕는 안전장치
		registry.addEndpoint("/ws-chat").withSockJS();
	}
	
//	2) 메시지가 오갈 '주소 규칙(브로커)'

	@Override
	public void configureMessageBroker(MessageBrokerRegistry registry) {
//		(받기) "/topic" 으로 시작하는 주소 => 구독자에게 뿌리는 통로
//		ex) /topic/room/1
		registry.enableSimpleBroker("/topic");
//		(보내기) 브라우저 -> 서버로 보낼 때 붙이는 앞부분 = "/app"
		registry.setApplicationDestinationPrefixes("/app");
	}
	
	
	
	
	
}
