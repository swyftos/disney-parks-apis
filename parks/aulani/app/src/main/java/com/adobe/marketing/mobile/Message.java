package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.services.Log;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface Message {
    void dismiss();

    default boolean getAutoTrack() {
        return true;
    }

    String getId();

    void setAutoTrack(boolean z);

    void show();

    void track(String str, MessagingEdgeEventType messagingEdgeEventType);

    default void recordDisplay() {
        Log.trace(MessagingConstants.LOG_TAG, "Message", "recordDisplay protocol method was not implemented.", new Object[0]);
    }

    default Map<String, Object> getMetadata() {
        return Collections.emptyMap();
    }
}
