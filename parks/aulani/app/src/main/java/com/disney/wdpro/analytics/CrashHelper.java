package com.disney.wdpro.analytics;

import com.disney.wdpro.dlog.AndroidCrashHelper;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface CrashHelper extends AndroidCrashHelper {
    public static final String CONVERSATION_ID = "conversationID";
    public static final String SWID = "swid";

    default String getCurrentSessionId() {
        return null;
    }

    void init();

    @Deprecated
    void logHandledException(Throwable th);

    default boolean recordBreadcrumb(String str, Map<String, Object> map) {
        return false;
    }

    boolean recordCustomEvent(String str, String str2, Map<String, Object> map);

    @Override // com.disney.wdpro.dlog.AndroidCrashHelper
    default void recordHandledException(Exception exc) {
    }

    default void removeAttribute(String str) {
    }

    void sendBreadcrumb(String str);

    default void setAttribute(String str, String str2) {
    }

    void shutDown();

    default void trackTimedActionEnd(String str) {
    }

    default void trackTimedActionEnd(String str, String str2) {
    }

    default void trackTimedActionStart(String str, Map<String, Object> map) {
    }

    default void trackTimedActionUpdate(String str, Map<String, Object> map) {
    }

    default void trackTimedActionsFlagAsBackgrounded() {
    }

    default void sendBreadcrumb(String str, boolean z) {
        sendBreadcrumb(str);
    }
}
