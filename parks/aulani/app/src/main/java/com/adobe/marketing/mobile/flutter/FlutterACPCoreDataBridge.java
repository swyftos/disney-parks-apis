package com.adobe.marketing.mobile.flutter;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.LoggingMode;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class FlutterACPCoreDataBridge {
    public static final String ACP_LOG_LEVEL_DEBUG = "ACP_LOG_LEVEL_DEBUG";
    public static final String ACP_LOG_LEVEL_ERROR = "ACP_LOG_LEVEL_ERROR";
    public static final String ACP_LOG_LEVEL_VERBOSE = "ACP_LOG_LEVEL_VERBOSE";
    public static final String ACP_LOG_LEVEL_WARNING = "ACP_LOG_LEVEL_WARNING";
    public static final String ACP_PRIVACY_STATUS_OPT_IN = "ACP_PRIVACY_STATUS_OPT_IN";
    public static final String ACP_PRIVACY_STATUS_OPT_OUT = "ACP_PRIVACY_STATUS_OPT_OUT";
    public static final String ACP_PRIVACY_STATUS_UNKNOWN = "ACP_PRIVACY_STATUS_UNKNOWN";
    public static final String EVENT_DATA_KEY = "eventData";
    public static final String EVENT_NAME_KEY = "eventName";
    public static final String EVENT_SOURCE_KEY = "eventSource";
    public static final String EVENT_TYPE_KEY = "eventType";

    static Event eventFromMap(Map map) {
        return new Event.Builder(getNullableString(map, "eventName"), getNullableString(map, "eventType"), getNullableString(map, "eventSource")).setEventData(getNullableMap(map, "eventData")).build();
    }

    static Map mapFromEvent(Event event) {
        HashMap map = new HashMap();
        map.put("eventName", event.getName());
        map.put("eventType", event.getType());
        map.put("eventSource", event.getSource());
        map.put("eventData", event.getEventData());
        return map;
    }

    static LoggingMode loggingModeFromString(String str) {
        if (str.equals(ACP_LOG_LEVEL_ERROR)) {
            return LoggingMode.ERROR;
        }
        if (str.equals(ACP_LOG_LEVEL_WARNING)) {
            return LoggingMode.WARNING;
        }
        if (str.equals(ACP_LOG_LEVEL_DEBUG)) {
            return LoggingMode.DEBUG;
        }
        if (str.equals(ACP_LOG_LEVEL_VERBOSE)) {
            return LoggingMode.VERBOSE;
        }
        return LoggingMode.DEBUG;
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.flutter.FlutterACPCoreDataBridge$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$adobe$marketing$mobile$LoggingMode;

        static {
            int[] iArr = new int[LoggingMode.values().length];
            $SwitchMap$com$adobe$marketing$mobile$LoggingMode = iArr;
            try {
                iArr[LoggingMode.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$LoggingMode[LoggingMode.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$LoggingMode[LoggingMode.DEBUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$LoggingMode[LoggingMode.VERBOSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static String stringFromLoggingMode(LoggingMode loggingMode) {
        int i = AnonymousClass1.$SwitchMap$com$adobe$marketing$mobile$LoggingMode[loggingMode.ordinal()];
        if (i == 1) {
            return ACP_LOG_LEVEL_ERROR;
        }
        if (i == 2) {
            return ACP_LOG_LEVEL_WARNING;
        }
        if (i == 4) {
            return ACP_LOG_LEVEL_VERBOSE;
        }
        return ACP_LOG_LEVEL_DEBUG;
    }

    static MobilePrivacyStatus privacyStatusFromString(String str) {
        if (str.equals(ACP_PRIVACY_STATUS_OPT_IN)) {
            return MobilePrivacyStatus.OPT_IN;
        }
        if (str.equals(ACP_PRIVACY_STATUS_OPT_OUT)) {
            return MobilePrivacyStatus.OPT_OUT;
        }
        return MobilePrivacyStatus.UNKNOWN;
    }

    static String stringFromPrivacyStatus(MobilePrivacyStatus mobilePrivacyStatus) {
        if (mobilePrivacyStatus == MobilePrivacyStatus.OPT_IN) {
            return ACP_PRIVACY_STATUS_OPT_IN;
        }
        if (mobilePrivacyStatus == MobilePrivacyStatus.OPT_OUT) {
            return ACP_PRIVACY_STATUS_OPT_OUT;
        }
        return ACP_PRIVACY_STATUS_UNKNOWN;
    }

    private static String getNullableString(Map map, String str) {
        if (map.containsKey(str) && (map.get(str) instanceof String)) {
            return (String) map.get(str);
        }
        return null;
    }

    private static Map getNullableMap(Map map, String str) {
        if (map.containsKey(str) && (map.get(str) instanceof Map)) {
            return (Map) map.get(str);
        }
        return null;
    }
}
