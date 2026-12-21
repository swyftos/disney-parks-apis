package com.go.disney.disneycruise.chat.data.database.entities;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatMessage {
    private String ackType;
    private String body;
    private String chatId;
    private String event;
    private String fromId;
    private String id;
    private Boolean lastMessageOwner;
    private int order;
    private boolean pushMessage;
    private boolean pushReceived;
    private String pushSenderName;
    private boolean pushTracked;
    private List<String> readBy;
    private List<String> receivedBy;
    private String serverDelayTimestamp;
    private String serverReceivedTimestamp;
    private String threadId;
    private long timestamp;
    private String type;

    public int getOrder() {
        return this.order;
    }

    public void setOrder(int order) {
        this.order = order;
    }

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

    public String getThreadId() {
        return this.threadId;
    }

    public void setThreadId(String threadId) {
        this.threadId = threadId;
    }

    public String getFromId() {
        return this.fromId;
    }

    public void setFromId(String fromId) {
        this.fromId = fromId;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public String getServerReceivedTimestamp() {
        return this.serverReceivedTimestamp;
    }

    public void setServerReceivedTimestamp(String serverReceivedTimestamp) {
        this.serverReceivedTimestamp = serverReceivedTimestamp;
    }

    public String getServerDelayTimestamp() {
        return this.serverDelayTimestamp;
    }

    public void setServerDelayTimestamp(String serverDelayTimestamp) {
        this.serverDelayTimestamp = serverDelayTimestamp;
    }

    public String getBody() {
        return this.body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getEvent() {
        return this.event;
    }

    public void setEvent(String event) {
        this.event = event;
    }

    public String getAckType() {
        return this.ackType;
    }

    public void setAckType(String ackType) {
        this.ackType = ackType;
    }

    public List<String> getReadBy() {
        return this.readBy;
    }

    public void setReadBy(List<String> readBy) {
        this.readBy = readBy;
    }

    public List<String> getReceivedBy() {
        return this.receivedBy;
    }

    public void setReceivedBy(List<String> receivedBy) {
        this.receivedBy = receivedBy;
    }

    public Boolean getLastMessageOwner() {
        return this.lastMessageOwner;
    }

    public void setLastMessageOwner(Boolean lastMessageOwner) {
        this.lastMessageOwner = lastMessageOwner;
    }

    public String getPushSenderName() {
        return this.pushSenderName;
    }

    public void setPushSenderName(String pushSenderName) {
        this.pushSenderName = pushSenderName;
    }

    public boolean isPushMessage() {
        return this.pushMessage;
    }

    public void setPushMessage(boolean pushMessage) {
        this.pushMessage = pushMessage;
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
