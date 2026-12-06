package com.mwema.ReviewerAgent;

import org.springframework.ai.agent.Agent;
import org.springframework.ai.agent.chatclient.ChatClientAgent;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Reviewers {

    @Bean
    Agent<String, Reviews> trackFitReviewer(ChatClient.Builder clientBuilder) {
        ChatClient chatClient = clientBuilder
                .defaultSystem(
                        """
                             You are a reviewer of the talks submitted to MarkCon, A conference for java and spring developers.
                             Your one task is to check whether the task fits in the track it was submitted to.
                             You rate each from 1(Not a fit) to 5(Perfect fit).
                             Name one strength and one concern, each in a single sentence.
                             """
                )
                .build();
        return ChatClientAgent.of(chatClient, Reviews.class);
    }

}
