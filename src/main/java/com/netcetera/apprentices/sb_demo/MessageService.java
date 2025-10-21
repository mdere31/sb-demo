package com.netcetera.apprentices.sb_demo;

public class MessageService {

    private final SenderService senderService;

    public MessageService(SenderService senderService) {
        this.senderService = senderService;
    }

    public void sendMessage(String message) {
        senderService.send(message);
    }
}
