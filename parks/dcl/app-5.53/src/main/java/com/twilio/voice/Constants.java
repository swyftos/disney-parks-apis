package com.twilio.voice;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
abstract class Constants {
    public static final String APP_JSON_PAYLOAD_TYPE = "application/json";
    public static int CALL_SID_LENGTH = 34;
    public static final String CLIENT_SDK_PRODUCT_NAME_DEFAULT = "twilio-voice-android";
    private static final String DEFAULT_NOTIFICATION_SERVICE_HOST_URL = "https://ers.twilio.com";
    public static String EDGE_ROAMING = "roaming";
    public static String GLOBAL_ENV = "com.twilio.voice.env";
    public static String GLOBAL_ENV_SDK = "com.twilio.voice.env.sdk";
    public static String GLOBAL_LOW_LATENCY_REGION = "gll";
    private static final String KEY_KIBANA_EVENT_GATEWAY_HOST_URL = "kibana-event-gateway-host";
    private static final String KEY_KIBANA_METRICS_HOST_URL = "kibana-metrics-host";
    private static final String KEY_NOTIFICATION_SERVICE_HOST = "notification-service";
    public static final String PLATFORM_ANDROID = "android";
    private static final String TWILIO_DEFAULT_KIBANA_EVENT_GATEWAY_HOST_URL = "https://eventgw.twilio.com/v4/EndpointEvents";
    private static final String TWILIO_DEFAULT_KIBANA_METRICS_HOST_URL = "https://eventgw.twilio.com/v4/EndpointMetrics";
    static final String TWILIO_REQUEST_HEADER = "X-Twilio-Request-Id";
    static final String TWILIO_REQUEST_SID_PREFIX = "RQ";
    public static final boolean dev = true;
    private static Map<String, String> params = new HashMap();

    public enum CallMessageEventType {
        SENT,
        RECEIVED
    }

    public enum Direction {
        INCOMING,
        OUTGOING
    }

    public enum LoggerType {
        DEFAULT,
        CUSTOM
    }

    public enum SeverityLevel {
        INFO,
        DEBUG,
        WARNING,
        ERROR
    }

    Constants() {
    }

    public static final String getNotificationServiceUrl() {
        if (params.containsKey(KEY_NOTIFICATION_SERVICE_HOST)) {
            return params.get(KEY_NOTIFICATION_SERVICE_HOST);
        }
        return DEFAULT_NOTIFICATION_SERVICE_HOST_URL;
    }

    public static final String getKeyKibanaMetricsHostUrl() {
        if (params.containsKey(KEY_KIBANA_METRICS_HOST_URL)) {
            return params.get(KEY_KIBANA_METRICS_HOST_URL);
        }
        return TWILIO_DEFAULT_KIBANA_METRICS_HOST_URL;
    }

    public static final String getKeyKibanaEventGatewayHostUrl() {
        if (params.containsKey(KEY_KIBANA_EVENT_GATEWAY_HOST_URL)) {
            return params.get(KEY_KIBANA_EVENT_GATEWAY_HOST_URL);
        }
        return TWILIO_DEFAULT_KIBANA_EVENT_GATEWAY_HOST_URL;
    }

    private static final void setDevParams(Map<String, String> map) {
        params = Collections.unmodifiableMap(map);
    }

    static String getClientSdkProductName() {
        String property = System.getProperty(GLOBAL_ENV);
        if (property == null) {
            return CLIENT_SDK_PRODUCT_NAME_DEFAULT;
        }
        return String.format("%s-%s", CLIENT_SDK_PRODUCT_NAME_DEFAULT, property);
    }
}
