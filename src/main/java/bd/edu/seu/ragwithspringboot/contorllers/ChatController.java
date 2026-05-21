package bd.edu.seu.ragwithspringboot.contorllers;

import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private ChatClient chatClient;

    public ChatController(ChatClient.Builder chatClientBuilder, VectorStore vectorStore) {
        this.chatClient = chatClientBuilder
                .defaultAdvisors(QuestionAnswerAdvisor.builder(vectorStore).build())
                .build();
    }


    @PostMapping("/chat")
    public ResponseEntity<String> getAiResponse(
            @RequestParam("query") String query
    ) {

        String response = chatClient.prompt().user(query).call().content();
        System.out.println("response: " + response);
        return ResponseEntity.ok(response);
    }

}
