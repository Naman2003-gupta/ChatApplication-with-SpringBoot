package com.chat.app.controller;

import com.chat.app.Model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChatController {
    @MessageMapping("/sendMessage") // this is something /app/sendmessgae but in another file we have add one thing os no need to add this
    @SendTo("/topic/messages")// maps web socket message to destination


    //handle all incoming message and broadcast to all clients
public ChatMessage sendMessage(ChatMessage message){
        //System.out.println("✅ Received message: " + message.getSender() + " -> " + message.getContent()); // ✅ log
        return message;
}
@GetMapping("chat")
    public String chat(){
        return "chat";
}
}


