package com.twilio.conversations;

import com.twilio.util.ErrorInfo;

/* JADX INFO: loaded from: classes6.dex */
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
