package com.example.spring_ai.controller;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GroqController {

    //ChatModel
    /*
    Your Code
    ↓
    chatModel.call("Write an email")
    ↓
    Response from gpt,gemini,etc...
     */

    //object of ChatModel here we are using groq..
    private final ChatModel chatModel;

    //constructor injection
    public GroqController(ChatModel chatModel)
    {
        this.chatModel=chatModel;
    }

    //typing in the url and getting the response from the ai model
    @GetMapping("/api/{ask}")
    public String getAnswer(@PathVariable String ask) //giving String in the URL
    {
        //response from ai
        String response=chatModel.call(ask);
        //returning it
        return response;
    }
}
