package com.twilio.voice;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class CallMessage {
    private final String content;
    private final String contentType;
    private final String messageType;
    private String voiceEventSid;

    public String getMessageType() {
        return this.messageType;
    }

    public String getMessageContentType() {
        return this.contentType;
    }

    public String getContent() {
        return this.content;
    }

    public String getVoiceEventSID() {
        return this.voiceEventSid;
    }

    public static class Builder {
        private String content;
        private String contentType;
        private String messageType;

        public Builder(String str) {
            Preconditions.checkNotNull(str, "messageType must not be null");
            Preconditions.checkArgument(str.length() > 0, "messageType must not be empty");
            this.messageType = str;
            this.contentType = "application/json";
            this.content = "";
        }

        public Builder contentType(String str) {
            Preconditions.checkNotNull(str, "contentType must not be null");
            this.contentType = str;
            return this;
        }

        public Builder content(String str) {
            Preconditions.checkNotNull(str, "content must not be null");
            this.content = str;
            return this;
        }

        public CallMessage build() {
            return new CallMessage(this.messageType, this.contentType, this.content, "");
        }
    }

    private CallMessage(String str, String str2, String str3, String str4) {
        this.messageType = str;
        this.contentType = str2;
        this.content = str3;
        this.voiceEventSid = str4;
    }
}
