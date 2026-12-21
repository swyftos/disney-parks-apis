package com.twilio.conversations;

import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface Participant {
    void getAndSubscribeUser(CallbackListener<User> callbackListener);

    Attributes getAttributes();

    String getChannel();

    Conversation getConversation();

    String getDateCreated();

    Date getDateCreatedAsDate();

    String getDateUpdated();

    Date getDateUpdatedAsDate();

    String getIdentity();

    Long getLastReadMessageIndex();

    String getLastReadTimestamp();

    String getSid();

    void remove(StatusListener statusListener);

    void setAttributes(Attributes attributes, StatusListener statusListener);

    public enum UpdateReason {
        LAST_READ_MESSAGE_INDEX(0),
        LAST_READ_TIMESTAMP(1),
        ATTRIBUTES(2);

        private final int value;

        UpdateReason(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }

        public static UpdateReason fromInt(int i) {
            for (UpdateReason updateReason : values()) {
                if (updateReason.getValue() == i) {
                    return updateReason;
                }
            }
            throw new IllegalStateException("Invalid value " + i + " for UpdateReason");
        }
    }
}
