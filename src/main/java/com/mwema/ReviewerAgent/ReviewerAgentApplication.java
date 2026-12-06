package com.mwema.ReviewerAgent;

import org.springframework.ai.agent.Agent;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ReviewerAgentApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReviewerAgentApplication.class, args);
    }

    @Bean
    ApplicationRunner reviewFiveTalks(Talks talks, Agent<String, Reviews> reviewAgent) {
        return args -> {
            for (Talk talk : talks.getTalks().subList(0, 5)) {
                Reviews review = reviewAgent.result(
                        talk.toPrompt()
                ).output();

//                PRINT THE RESULTS
                System.out.println(review.score() + "/5 " + talk.title() + " " + "["+ talk.track().name() + "]");
                System.out.println("  +  " + review.strength());
                System.out.println("  -  "+ review.concern() + "\n");

            }
        };
    }

}
