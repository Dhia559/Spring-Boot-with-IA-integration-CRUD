package org.example.tp3.service;

import org.example.tp3.dto.AiAskResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class AiAssistantService implements ChatClient {
    private final ChatClient chatClient;
    public AiAssistantService(
            ChatModel chatModel,
            SessionService sessionService) {

        this.chatClient = ChatClient.builder(chatModel)
                .defaultAdvisors(
                        SessionAdvisors.builder(sessionService).build()
                )
                .build();
    }
    public AiAskResponse ask(String message, Long conversationId) {

        String answer = chatClient.prompt()
                .system("Réponds clairement.")
                .user(message)
                .advisors(SessionAdvisors.session(
                        conversationId.toString()
                ))
                .call()
                .content();

        return new AiAskResponse( answer , conversationId );
    }
    public Flux<String> askSSE(String message, Long conversationId) {

        Flux<String> answer = chatClient.prompt()
                .system("Réponds clairement.")
                .user(message)
                .advisors(SessionAdvisors.session(conversationId.toString()))
                .stream()
                .content();

        return answer ;
    }


    @Override
    public ChatClientRequestSpec prompt() {
        return null;
    }

    @Override
    public ChatClientRequestSpec prompt(String content) {
        return null;
    }

    @Override
    public ChatClientRequestSpec prompt(Prompt prompt) {
        return null;
    }

    /**
     * Return a {@link Builder} to create a new {@link ChatClient} whose
     * settings are replicated from the default {@link ChatClientRequestSpec} of this
     * client.
     */
    @Override
    public Builder mutate() {
        return null;
    }
}
