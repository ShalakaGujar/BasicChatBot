package com.wa.bot.sim.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wa.bot.sim.common.WARequest;
import com.wa.bot.sim.common.WAResponse;
import com.wa.bot.sim.service.ChatBotService;


@RestController
@RequestMapping("/webhook")
public class WebHookController {
		
	private final ChatBotService service;
	
	// Dependency Injection - constructor dependency
	public WebHookController(ChatBotService service)
	{
		this.service = service;
	}
	
	@PostMapping("/msg")
	public ResponseEntity<WAResponse> handleWAMessage(@RequestBody WARequest req)
	{
		// service class method call
		WAResponse res =  service.handleWAMessage(req);
		return ResponseEntity.ok(res);
	}
}
