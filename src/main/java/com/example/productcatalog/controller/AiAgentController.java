// package com.example.productcatalog.controller;

// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.bind.annotation.RestController;
// import org.springframework.web.client.RestTemplate;
// import org.springframework.http.*;

// import java.util.Map;

// @RestController
// @RequestMapping("/api/ai")
// public class AiAgentController {

//     @GetMapping("/ask")
//     public String askAgent(@RequestParam String question) {
//         try {
//             RestTemplate restTemplate = new RestTemplate();
//             String url = "http://localhost:11434/api/generate";

//             HttpHeaders headers = new HttpHeaders();
//             headers.setContentType(MediaType.APPLICATION_JSON);

//             Map<String, Object> body = Map.of(
//                 "model", "qwen2.5:7b",
//                 "prompt", question,
//                 "stream", false
//             );

//             HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
//             Map response = restTemplate.postForObject(url, request, Map.class);

//             return response.get("response").toString();

//         } catch (Exception e) {
//             return "Ollama Error: " + e.getMessage();
//         }
//     }
// }

package com.example.productcatalog.controller;

import com.example.productcatalog.service.ProductAiTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class AiAgentController {

    private final ChatClient chatClient;
    private final ProductAiTools productAiTools;

    public AiAgentController(ChatClient chatClient, ProductAiTools productAiTools) {
        this.chatClient = chatClient;
        this.productAiTools = productAiTools;
    }

    @GetMapping("/ask")
    public String askAgent(@RequestParam String question) {
        return chatClient.prompt()
                .user(question)
                .tools(productAiTools) // <--- Re-enable tools
                .call()
                .content();
    }
}