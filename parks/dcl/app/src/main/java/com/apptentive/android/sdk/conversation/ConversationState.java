package com.apptentive.android.sdk.conversation;

/* JADX INFO: loaded from: classes3.dex */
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
