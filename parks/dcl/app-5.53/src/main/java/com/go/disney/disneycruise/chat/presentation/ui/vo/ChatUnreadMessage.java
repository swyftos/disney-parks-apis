package com.go.disney.disneycruise.chat.presentation.ui.vo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatUnreadMessage {
    private String chatId;
    private String id;
    private boolean isGroup;
    private boolean pushReceived;
    private boolean pushTracked;
    private String receiverChatId;
    private String sender;
    private String text;
    private long timestamp;

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getChatId() {
        return this.chatId;
    }

    public void setChatId(String chatId) {
        this.chatId = chatId;
    }

    public String getSender() {
        return this.sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getText() {
        return this.text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getReceiverChatId() {
        return this.receiverChatId;
    }

    public void setReceiverChatId(String receiverChatId) {
        this.receiverChatId = receiverChatId;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public boolean isGroup() {
        return this.isGroup;
    }

    public void setGroup(boolean group) {
        this.isGroup = group;
    }

    public boolean isPushReceived() {
        return this.pushReceived;
    }

    public void setPushReceived(boolean pushReceived) {
        this.pushReceived = pushReceived;
    }

    public boolean isPushTracked() {
        return this.pushTracked;
    }

    public void setPushTracked(boolean pushTracked) {
        this.pushTracked = pushTracked;
    }
}
