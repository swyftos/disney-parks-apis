package qm;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface n extends jr.a, jr.d {
    default String getCurrentSessionId() {
        return null;
    }

    void init();

    @Deprecated
    void logHandledException(Throwable th);

    default boolean recordBreadcrumb(String str, Map<String, Object> map) {
        return false;
    }

    @Override // jr.d
    boolean recordCustomEvent(String str, String str2, Map<String, Object> map);

    @Override // jr.a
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
