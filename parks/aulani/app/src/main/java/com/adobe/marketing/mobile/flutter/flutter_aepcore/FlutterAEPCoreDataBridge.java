package com.adobe.marketing.mobile.flutter.flutter_aepcore;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.InitOptions;
import com.adobe.marketing.mobile.LoggingMode;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class FlutterAEPCoreDataBridge {
    public static final String AEP_LOG_LEVEL_DEBUG = "AEP_LOG_LEVEL_DEBUG";
    public static final String AEP_LOG_LEVEL_ERROR = "AEP_LOG_LEVEL_ERROR";
    public static final String AEP_LOG_LEVEL_VERBOSE = "AEP_LOG_LEVEL_VERBOSE";
    public static final String AEP_LOG_LEVEL_WARNING = "AEP_LOG_LEVEL_WARNING";
    public static final String AEP_PRIVACY_STATUS_OPT_IN = "AEP_PRIVACY_STATUS_OPT_IN";
    public static final String AEP_PRIVACY_STATUS_OPT_OUT = "AEP_PRIVACY_STATUS_OPT_OUT";
    public static final String AEP_PRIVACY_STATUS_UNKNOWN = "AEP_PRIVACY_STATUS_UNKNOWN";
    private static final String APPID_KEY = "appId";
    public static final String EVENT_DATA_KEY = "eventData";
    public static final String EVENT_NAME_KEY = "eventName";
    public static final String EVENT_SOURCE_KEY = "eventSource";
    public static final String EVENT_TYPE_KEY = "eventType";
    private static final String LIFECYCLE_ADDITIONAL_CONTEXTDATA_KEY = "lifecycleAdditionalContextData";
    private static final String LIFECYCLE_AUTOMATIC_TRACKING_KEY = "lifecycleAutomaticTrackingEnabled";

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
        if (str.equals(AEP_LOG_LEVEL_ERROR)) {
            return LoggingMode.ERROR;
        }
        if (str.equals(AEP_LOG_LEVEL_WARNING)) {
            return LoggingMode.WARNING;
        }
        if (str.equals(AEP_LOG_LEVEL_DEBUG)) {
            return LoggingMode.DEBUG;
        }
        if (str.equals(AEP_LOG_LEVEL_VERBOSE)) {
            return LoggingMode.VERBOSE;
        }
        return LoggingMode.DEBUG;
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCoreDataBridge$1, reason: invalid class name */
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
            return AEP_LOG_LEVEL_ERROR;
        }
        if (i == 2) {
            return AEP_LOG_LEVEL_WARNING;
        }
        if (i == 4) {
            return AEP_LOG_LEVEL_VERBOSE;
        }
        return AEP_LOG_LEVEL_DEBUG;
    }

    static MobilePrivacyStatus privacyStatusFromString(String str) {
        if (str.equals(AEP_PRIVACY_STATUS_OPT_IN)) {
            return MobilePrivacyStatus.OPT_IN;
        }
        if (str.equals(AEP_PRIVACY_STATUS_OPT_OUT)) {
            return MobilePrivacyStatus.OPT_OUT;
        }
        return MobilePrivacyStatus.UNKNOWN;
    }

    static String stringFromPrivacyStatus(MobilePrivacyStatus mobilePrivacyStatus) {
        if (mobilePrivacyStatus == MobilePrivacyStatus.OPT_IN) {
            return AEP_PRIVACY_STATUS_OPT_IN;
        }
        if (mobilePrivacyStatus == MobilePrivacyStatus.OPT_OUT) {
            return AEP_PRIVACY_STATUS_OPT_OUT;
        }
        return AEP_PRIVACY_STATUS_UNKNOWN;
    }

    static InitOptions initOptionsFromMap(Object obj) {
        Map nullableMap;
        InitOptions initOptions;
        if (!(obj instanceof Map) || (nullableMap = getNullableMap((Map) obj, "initOptions")) == null) {
            return null;
        }
        String nullableString = getNullableString(nullableMap, APPID_KEY);
        Boolean nullableBoolean = getNullableBoolean(nullableMap, LIFECYCLE_AUTOMATIC_TRACKING_KEY);
        Map<String, String> nullableStringMap = getNullableStringMap(nullableMap, LIFECYCLE_ADDITIONAL_CONTEXTDATA_KEY);
        if (nullableString != null) {
            initOptions = InitOptions.configureWithAppID(nullableString);
        } else {
            initOptions = new InitOptions();
        }
        if (nullableBoolean != null) {
            initOptions.setLifecycleAutomaticTrackingEnabled(nullableBoolean.booleanValue());
        }
        initOptions.setLifecycleAdditionalContextData(nullableStringMap);
        return initOptions;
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

    private static Boolean getNullableBoolean(Map map, String str) {
        if (map.containsKey(str) && (map.get(str) instanceof Boolean)) {
            return (Boolean) map.get(str);
        }
        return null;
    }

    private static Map<String, String> getNullableStringMap(Map map, String str) {
        Map<String, String> map2;
        if (!map.containsKey(str) || !(map.get(str) instanceof Map) || (map2 = (Map) map.get(str)) == null || !(map2 instanceof Map)) {
            return null;
        }
        for (Map.Entry<String, String> entry : map2.entrySet()) {
            if (!(entry.getKey() instanceof String) || !(entry.getValue() instanceof String)) {
                return null;
            }
        }
        return map2;
    }
}
