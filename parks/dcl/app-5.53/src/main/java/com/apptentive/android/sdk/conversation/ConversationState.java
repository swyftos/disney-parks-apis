package com.apptentive.android.sdk.conversation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
enum ConversationState {
    UNDEFINED,
    LEGACY_PENDING,
    ANONYMOUS_PENDING,
    ANONYMOUS,
    LOGGED_IN,
    LOGGED_OUT;

    public static ConversationState valueOf(byte b) {
        ConversationState[] conversationStateArrValues = values();
        if (b >= 0 && b < conversationStateArrValues.length) {
            return conversationStateArrValues[b];
        }
        return UNDEFINED;
    }
}
