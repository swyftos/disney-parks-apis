package com.adobe.marketing.mobile;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface PushNotificationListener {
    void onNotificationDismissed(MessagingPushPayload messagingPushPayload);

    void onNotificationOpened(MessagingPushPayload messagingPushPayload, String str);

    void onNotificationReceived(MessagingPushPayload messagingPushPayload);
}
