package com.adobe.marketing.mobile.messaging;

import android.content.Intent;
import com.adobe.marketing.mobile.MessagingPushPayload;
import com.adobe.marketing.mobile.PushNotificationListener;
import com.adobe.marketing.mobile.services.Log;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class PushCallbackHandler {
    private static final String ACTION_ID_DISMISS = "Dismiss";
    private static final String CLASS_NAME = "PushNotificationEventManager";
    private static final String LOG_TAG = "Messaging";
    private static volatile PushNotificationListener listener;

    private PushCallbackHandler() {
    }

    public static void setListener(PushNotificationListener pushNotificationListener) {
        listener = pushNotificationListener;
    }

    public static void notifyReceived(MessagingPushPayload messagingPushPayload) {
        PushNotificationListener pushNotificationListener = listener;
        if (pushNotificationListener == null) {
            return;
        }
        try {
            pushNotificationListener.onNotificationReceived(messagingPushPayload);
        } catch (Exception e) {
            Log.warning("Messaging", CLASS_NAME, "PushNotificationListener.onNotificationReceived threw an exception: %s", e.getLocalizedMessage());
        }
    }

    public static void notifyInteraction(Intent intent, String str) {
        PushNotificationListener pushNotificationListener = listener;
        if (pushNotificationListener == null) {
            return;
        }
        try {
            MessagingPushPayload messagingPushPayload = new MessagingPushPayload(intent);
            if ("Dismiss".equals(str)) {
                pushNotificationListener.onNotificationDismissed(messagingPushPayload);
            } else {
                pushNotificationListener.onNotificationOpened(messagingPushPayload, str);
            }
        } catch (Exception e) {
            Log.warning("Messaging", CLASS_NAME, "PushNotificationListener callback threw an exception: %s", e.getLocalizedMessage());
        }
    }
}
