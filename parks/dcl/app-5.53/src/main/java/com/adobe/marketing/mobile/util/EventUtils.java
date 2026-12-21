package com.adobe.marketing.mobile.util;

import androidx.core.app.NotificationManagerCompat;
import com.adobe.marketing.mobile.Event;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"(\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u0017\u0010\n\u001a\u0004\u0018\u00010\u0001*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0017\u0010\r\u001a\u0004\u0018\u00010\u0001*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"KEY_DEBUG_EVENT_SOURCE", "", "KEY_DEBUG_EVENT_TYPE", "KEY_EVENT_DATA_DEBUG", "debugEventData", "", "", "Lcom/adobe/marketing/mobile/Event;", "getDebugEventData", "(Lcom/adobe/marketing/mobile/Event;)Ljava/util/Map;", "debugEventSource", "getDebugEventSource", "(Lcom/adobe/marketing/mobile/Event;)Ljava/lang/String;", "debugEventType", "getDebugEventType", "core_phoneRelease"}, k = 2, mv = {1, NotificationManagerCompat.IMPORTANCE_MAX, 1}, xi = 48)
@JvmName(name = "EventUtils")
public final class EventUtils {
    private static final String KEY_DEBUG_EVENT_SOURCE = "eventSource";
    private static final String KEY_DEBUG_EVENT_TYPE = "eventType";
    private static final String KEY_EVENT_DATA_DEBUG = "debug";

    public static final String getDebugEventType(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        Map<String, Object> debugEventData = getDebugEventData(event);
        Object obj = debugEventData != null ? debugEventData.get(KEY_DEBUG_EVENT_TYPE) : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final String getDebugEventSource(Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        Map<String, Object> debugEventData = getDebugEventData(event);
        Object obj = debugEventData != null ? debugEventData.get(KEY_DEBUG_EVENT_SOURCE) : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    private static final Map<String, Object> getDebugEventData(Event event) {
        Map<String, Object> mapOptTypedMap;
        if (!Intrinsics.areEqual(event.getType(), "com.adobe.eventType.system") || !Intrinsics.areEqual(event.getSource(), "com.adobe.eventSource.debug") || event.getEventData() == null || (mapOptTypedMap = DataReader.optTypedMap(Object.class, event.getEventData(), KEY_EVENT_DATA_DEBUG, null)) == null) {
            return null;
        }
        return mapOptTypedMap;
    }
}
