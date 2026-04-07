package com.chat.app.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chat.app.model.ChatMessage;

//@RestController
//@RequestMapping("/chatapplicationrealtime")
@Controller
public class ChatController {

	@MessageMapping("/sendMessage")
	@SendTo("/topic/messages")
	public ChatMessage sendMessage (ChatMessage message) {
		return message;
	}
	
//	@GetMapping("chat")
//	public String chat() {
//		return "chat";
//	}
}
