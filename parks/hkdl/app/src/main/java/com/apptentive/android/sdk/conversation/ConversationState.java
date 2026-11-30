package com.apptentive.android.sdk.conversation;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
enum ConversationState {
    UNDEFINED,
    LEGACY_PENDING,
    ANONYMOUS_PENDING,
    ANONYMOUS,
    LOGGED_IN,
    LOGGED_OUT;

    public static ConversationState valueOf(byte b) {
        ConversationState[] conversationStateArrValues = values();
        return (b < 0 || b >= conversationStateArrValues.length) ? UNDEFINED : conversationStateArrValues[b];
    }
}
