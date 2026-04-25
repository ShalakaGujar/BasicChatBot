package com.wa.bot.sim.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.wa.bot.sim.common.WARequest;
import com.wa.bot.sim.common.WAResponse;

@Service
public class ChatBotService {

	private static final Logger log = LoggerFactory.getLogger(ChatBotService.class);
	
	public WAResponse handleWAMessage(WARequest req)
	{
		// Log incoming message
		log.info("Incoming WhatsApp message from " + req.getSender()+ "\t"+ req.getMessage());
		
		String incomingMsg = "";
		String outgoingMsg = "";
		
		if(req.getMessage() != null)
		{
			incomingMsg = req.getMessage().trim().toLowerCase();
		}
		
		switch(incomingMsg)
		{
			case "hi":
				outgoingMsg = "Hello";
				break;
			case "bye":
				outgoingMsg = "Goodbye";
				break;
			default:
				outgoingMsg = "I am a simple bot made in Java, i dont understand much";
		}
		
		return new WAResponse(outgoingMsg);
	}
}
