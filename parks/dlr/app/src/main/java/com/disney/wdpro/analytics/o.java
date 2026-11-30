package com.disney.wdpro.analytics;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface o extends gn.a, gn.d {
    public static final String CONVERSATION_ID = "conversationID";
    public static final String SWID = "swid";

    default String getCurrentSessionId() {
        return null;
    }

    void init();

    @Deprecated
    void logHandledException(Throwable th2);

    default boolean recordBreadcrumb(String str, Map<String, Object> map) {
        return false;
    }

    boolean recordCustomEvent(String str, String str2, Map<String, Object> map);

    default void recordHandledException(Exception exc) {
    }

    default void removeAttribute(String str) {
    }

    void sendBreadcrumb(String str);

    default void sendBreadcrumb(String str, boolean z) {
        sendBreadcrumb(str);
    }

    default void setAttribute(String str, String str2) {
    }

    default void trackTimedActionEnd(String str) {
    }

    default void trackTimedActionStart(String str, Map<String, Object> map) {
    }

    default void trackTimedActionUpdate(String str, Map<String, Object> map) {
    }

    default void trackTimedActionsFlagAsBackgrounded() {
    }

    default void trackTimedActionEnd(String str, String str2) {
    }
}
