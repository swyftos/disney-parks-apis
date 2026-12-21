package com.twilio.conversations;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface User {
    Attributes getAttributes();

    String getFriendlyName();

    String getIdentity();

    boolean isNotifiable();

    boolean isOnline();

    boolean isSubscribed();

    void setAttributes(Attributes attributes, StatusListener statusListener);

    void setFriendlyName(String str, StatusListener statusListener);

    void unsubscribe();

    public enum UpdateReason {
        FRIENDLY_NAME(0),
        ATTRIBUTES(1),
        REACHABILITY_ONLINE(2),
        REACHABILITY_NOTIFIABLE(3);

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
