package com.go.disney.disneycruise.chat.model;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatItemMessage {
    private String chatType;
    private String eventType;
    private String fromLocalPartJid;
    private Boolean lastMessageOwner;
    private String message;
    private String msnStatus;
    private String nickNameFrom;
    private boolean ownMsn;
    private List<String> readByContactList;
    private List<String> receivedByContactList;
    private String stanzaId;
    private String threadId;
    private long timeStamp;

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public long getTimeStamp() {
        return this.timeStamp;
    }

    public void setTimeStamp(long timeStamp) {
        this.timeStamp = timeStamp;
    }

    public String getChatType() {
        return this.chatType;
    }

    public void setChatType(String chatType) {
        this.chatType = chatType;
    }

    public String getNickNameFrom() {
        return this.nickNameFrom;
    }

    public void setNickNameFrom(String nickNameFrom) {
        this.nickNameFrom = nickNameFrom;
    }

    public void setFromLocalPartJid(String fromLocalPartJid) {
        this.fromLocalPartJid = fromLocalPartJid;
    }

    public String getMsnStatus() {
        return this.msnStatus;
    }

    public void setMsnStatus(String msnStatus) {
        this.msnStatus = msnStatus;
    }

    public String getEventType() {
        return this.eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public boolean isOwnMsn() {
        return this.ownMsn;
    }

    public void setOwnMsn(boolean ownMsn) {
        this.ownMsn = ownMsn;
    }

    public String getStanzaId() {
        return this.stanzaId;
    }

    public void setStanzaId(String stanzaId) {
        this.stanzaId = stanzaId;
    }

    public String getThreadId() {
        return this.threadId;
    }

    public void setThreadId(String threadId) {
        this.threadId = threadId;
    }

    public List<String> getReadByContactList() {
        return this.readByContactList;
    }

    public void setReadByContactList(List<String> contactListNickname) {
        this.readByContactList = contactListNickname;
    }

    public List<String> getReceivedByContactList() {
        return this.receivedByContactList;
    }

    public void setReceivedByContactList(List<String> receivedByContactList) {
        this.receivedByContactList = receivedByContactList;
    }

    public Boolean isLastMessageOwner() {
        return this.lastMessageOwner;
    }

    public void setLastMessageOwner(Boolean lastMessageOwner) {
        this.lastMessageOwner = lastMessageOwner;
    }
}
