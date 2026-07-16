package com.example.spring_ai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.http.ResponseEntity;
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
    //private final ChatModel chatModel;

    // ChatClient :
    // ChatModel is the core Spring AI interface responsible for sending prompts to an AI model
    // and returning the response. ChatClient is a higher-level fluent API built on top of
    // ChatModel that simplifies prompt construction, message handling, and response extraction,
    // making AI integrations cleaner and easier to write.

    //constructor injection
    //public GroqController(ChatModel chatModel)
    //{
     //   this.chatModel=chatModel;
    //}

    //chatclient
    private ChatClient chatClient;

    //public GroqController(ChatModel chatModel)
    //{
      //  this.chatClient=ChatClient.create(chatModel);
    //}

    //ChatClient builder
    public GroqController(ChatClient.Builder builder)
    {
        this.chatClient=builder.build();
    }



    //typing in the url and getting the response from the ai model
    @GetMapping("/api/{ask}")
    public ResponseEntity<String> getAnswer(@PathVariable String ask) //giving String in the URL
    {
        //response from ai
        ChatResponse chatResponse=chatClient.prompt(ask) //Here you're sending the user's question to the AI.It only creates the request.
                .call() // Now Spring AI actually contacts the AI model.
                .chatResponse(); // getting the whole response now

        //and printing the metadata in the console => data about the response from ai
        System.out.println(chatResponse.getMetadata().getModel()); //model specifically => llama-3.3-70b-versatile (from console)

        String response=chatResponse
                .getResult()
                .getOutput()
                .getText();

        // .content(); // getting the response
        /*
=>> content() :
The AI returns something like

ChatResponse

Inside that response there is

Metadata
Usage
Tokens
Finish Reason
Generated Text

.content() extracts only

Generated Text
         */
        //returning it
        return ResponseEntity.ok(response);
        // ResponseEntity : returns an entire HTTP Response instead of just the body.
        // Status Code
        // Headers
        // Body, etc are all returned...
    }
}
