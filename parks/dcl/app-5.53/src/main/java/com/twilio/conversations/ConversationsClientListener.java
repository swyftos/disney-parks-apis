package com.twilio.conversations;

import com.twilio.util.ErrorInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface ConversationsClientListener {
    void onAddedToConversationNotification(String str);

    void onClientSynchronization(ConversationsClient.SynchronizationStatus synchronizationStatus);

    void onConnectionStateChange(ConversationsClient.ConnectionState connectionState);

    void onConversationAdded(Conversation conversation);

    void onConversationDeleted(Conversation conversation);

    void onConversationSynchronizationChange(Conversation conversation);

    void onConversationUpdated(Conversation conversation, Conversation.UpdateReason updateReason);

    void onError(ErrorInfo errorInfo);

    void onNewMessageNotification(String str, String str2, long j);

    void onNotificationFailed(ErrorInfo errorInfo);

    void onNotificationSubscribed();

    void onRemovedFromConversationNotification(String str);

    void onTokenAboutToExpire();

    void onTokenExpired();

    void onUserSubscribed(User user);

    void onUserUnsubscribed(User user);

    void onUserUpdated(User user, User.UpdateReason updateReason);
}
