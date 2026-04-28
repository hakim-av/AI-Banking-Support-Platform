package com.appineco.aibankingsupportplatform.chat;

import jakarta.validation.constraints.NotBlank;

public record BankingChatRequest(
        @NotBlank
        String customerId,

        @NotBlank
        String message
) {
}
