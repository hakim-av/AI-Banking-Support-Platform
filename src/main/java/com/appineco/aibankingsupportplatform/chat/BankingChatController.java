package com.appineco.aibankingsupportplatform.chat;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai/support")
public class BankingChatController {

    private final BankingChatService bankingChatService;

    public BankingChatController(BankingChatService bankingChatService) {
        this.bankingChatService = bankingChatService;
    }

    @PostMapping("/chat")
    public BankingChatResponse chat(@Valid @RequestBody BankingChatRequest request) {
        return bankingChatService.chat(request);
    }
}
