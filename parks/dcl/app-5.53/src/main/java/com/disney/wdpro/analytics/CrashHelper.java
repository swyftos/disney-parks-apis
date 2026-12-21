package com.disney.wdpro.analytics;

import com.disney.wdpro.dlog.AndroidCrashHelper;
import com.disney.wdpro.dlog.AndroidRecordEventHelper;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface CrashHelper extends AndroidCrashHelper, AndroidRecordEventHelper {
    default String getCurrentSessionId() {
        return null;
    }

    @Deprecated
    void logHandledException(Throwable th);

    @Override // com.disney.wdpro.dlog.AndroidRecordEventHelper
    boolean recordCustomEvent(String str, String str2, Map<String, Object> map);

    @Override // com.disney.wdpro.dlog.AndroidCrashHelper
    default void recordHandledException(Exception exc) {
    }

    void sendBreadcrumb(String str);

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
