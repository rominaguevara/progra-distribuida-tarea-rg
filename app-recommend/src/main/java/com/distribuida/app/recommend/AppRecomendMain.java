package com.distribuida.app.recommend;

import com.distribuida.app.recommend.servicios.BookAiService;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AppRecomendMain {
    public static void  main(String[] args)
    {
        SpringApplication.run(AppRecomendMain.class, args);
    }

    @Bean
    public CommandLineRunner run(ChatModel model, BookAiService bookAiService)
    {
        return(String... args)->{
            System.out.println(model);

            var res = bookAiService.recomendar("Spring In action");

            System.out.println(res);
        };

    }
}
