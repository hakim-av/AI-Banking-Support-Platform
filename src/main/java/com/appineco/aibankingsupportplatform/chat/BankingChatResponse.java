package com.appineco.aibankingsupportplatform.chat;

import java.util.List;

public record BankingChatResponse(
        String answer,
        String intent,
        List<String> nextSteps
) {
}
