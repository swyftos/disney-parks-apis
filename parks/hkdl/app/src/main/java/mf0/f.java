package mf0;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'ALL_ATTRIBUTES_PRIVATE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class f {
    private static final /* synthetic */ f[] $VALUES;
    public static final f ALL_ATTRIBUTES_PRIVATE;
    public static final f BACKGROUND_POLLING_DISABLED;
    public static final f BACKGROUND_POLLING_INTERVAL_MILLIS;
    public static final f CONNECT_TIMEOUT_MILLIS;
    public static final f CUSTOM_BASE_URI;
    public static final f CUSTOM_EVENTS_URI;
    public static final f CUSTOM_STREAM_URI;
    public static final f DATA_STORE_TYPE;
    public static final f DIAGNOSTIC_RECORDING_INTERVAL_MILLIS;
    public static final f EVALUATION_REASONS_REQUESTED;
    public static final f EVENTS_CAPACITY;
    public static final f EVENTS_FLUSH_INTERVAL_MILLIS;
    public static final f MAX_CACHED_USERS;
    public static final f MOBILE_KEY_COUNT;
    public static final f POLLING_INTERVAL_MILLIS;
    public static final f RECONNECT_TIME_MILLIS;
    public static final f SAMPLING_INTERVAL;
    public static final f SOCKET_TIMEOUT_MILLIS;
    public static final f START_WAIT_MILLIS;
    public static final f STREAMING_DISABLED;
    public static final f USER_KEYS_CAPACITY;
    public static final f USER_KEYS_FLUSH_INTERVAL_MILLIS;
    public static final f USE_REPORT;
    public static final f USING_PROXY;
    public static final f USING_PROXY_AUTHENTICATOR;
    public static final f USING_RELAY_DAEMON;
    public final String name;
    public final com.launchdarkly.sdk.i type;

    static {
        com.launchdarkly.sdk.i iVar = com.launchdarkly.sdk.i.BOOLEAN;
        f fVar = new f("ALL_ATTRIBUTES_PRIVATE", 0, "allAttributesPrivate", iVar);
        ALL_ATTRIBUTES_PRIVATE = fVar;
        com.launchdarkly.sdk.i iVar2 = com.launchdarkly.sdk.i.NUMBER;
        f fVar2 = new f("CONNECT_TIMEOUT_MILLIS", 1, "connectTimeoutMillis", iVar2);
        CONNECT_TIMEOUT_MILLIS = fVar2;
        f fVar3 = new f("CUSTOM_BASE_URI", 2, "customBaseURI", iVar);
        CUSTOM_BASE_URI = fVar3;
        f fVar4 = new f("CUSTOM_EVENTS_URI", 3, "customEventsURI", iVar);
        CUSTOM_EVENTS_URI = fVar4;
        f fVar5 = new f("CUSTOM_STREAM_URI", 4, "customStreamURI", iVar);
        CUSTOM_STREAM_URI = fVar5;
        f fVar6 = new f("DATA_STORE_TYPE", 5, "dataStoreType", com.launchdarkly.sdk.i.STRING);
        DATA_STORE_TYPE = fVar6;
        f fVar7 = new f("DIAGNOSTIC_RECORDING_INTERVAL_MILLIS", 6, "diagnosticRecordingIntervalMillis", iVar2);
        DIAGNOSTIC_RECORDING_INTERVAL_MILLIS = fVar7;
        f fVar8 = new f("EVENTS_CAPACITY", 7, "eventsCapacity", iVar2);
        EVENTS_CAPACITY = fVar8;
        f fVar9 = new f("EVENTS_FLUSH_INTERVAL_MILLIS", 8, "eventsFlushIntervalMillis", iVar2);
        EVENTS_FLUSH_INTERVAL_MILLIS = fVar9;
        f fVar10 = new f("POLLING_INTERVAL_MILLIS", 9, "pollingIntervalMillis", iVar2);
        POLLING_INTERVAL_MILLIS = fVar10;
        f fVar11 = new f("RECONNECT_TIME_MILLIS", 10, "reconnectTimeMillis", iVar2);
        RECONNECT_TIME_MILLIS = fVar11;
        f fVar12 = new f("SAMPLING_INTERVAL", 11, "samplingInterval", iVar2);
        SAMPLING_INTERVAL = fVar12;
        f fVar13 = new f("SOCKET_TIMEOUT_MILLIS", 12, "socketTimeoutMillis", iVar2);
        SOCKET_TIMEOUT_MILLIS = fVar13;
        f fVar14 = new f("START_WAIT_MILLIS", 13, "startWaitMillis", iVar2);
        START_WAIT_MILLIS = fVar14;
        f fVar15 = new f("STREAMING_DISABLED", 14, "streamingDisabled", iVar);
        STREAMING_DISABLED = fVar15;
        f fVar16 = new f("USER_KEYS_CAPACITY", 15, "userKeysCapacity", iVar2);
        USER_KEYS_CAPACITY = fVar16;
        f fVar17 = new f("USER_KEYS_FLUSH_INTERVAL_MILLIS", 16, "userKeysFlushIntervalMillis", iVar2);
        USER_KEYS_FLUSH_INTERVAL_MILLIS = fVar17;
        f fVar18 = new f("USING_PROXY", 17, "usingProxy", iVar);
        USING_PROXY = fVar18;
        f fVar19 = new f("USING_PROXY_AUTHENTICATOR", 18, "usingProxyAuthenticator", iVar);
        USING_PROXY_AUTHENTICATOR = fVar19;
        f fVar20 = new f("USING_RELAY_DAEMON", 19, "usingRelayDaemon", iVar);
        USING_RELAY_DAEMON = fVar20;
        f fVar21 = new f("BACKGROUND_POLLING_INTERVAL_MILLIS", 20, "backgroundPollingIntervalMillis", iVar2);
        BACKGROUND_POLLING_INTERVAL_MILLIS = fVar21;
        f fVar22 = new f("BACKGROUND_POLLING_DISABLED", 21, "backgroundPollingDisabled", iVar);
        BACKGROUND_POLLING_DISABLED = fVar22;
        f fVar23 = new f("EVALUATION_REASONS_REQUESTED", 22, "evaluationReasonsRequested", iVar);
        EVALUATION_REASONS_REQUESTED = fVar23;
        f fVar24 = new f("MAX_CACHED_USERS", 23, "maxCachedUsers", iVar2);
        MAX_CACHED_USERS = fVar24;
        f fVar25 = new f("MOBILE_KEY_COUNT", 24, "mobileKeyCount", iVar2);
        MOBILE_KEY_COUNT = fVar25;
        f fVar26 = new f("USE_REPORT", 25, "useReport", iVar);
        USE_REPORT = fVar26;
        $VALUES = new f[]{fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, fVar8, fVar9, fVar10, fVar11, fVar12, fVar13, fVar14, fVar15, fVar16, fVar17, fVar18, fVar19, fVar20, fVar21, fVar22, fVar23, fVar24, fVar25, fVar26};
    }

    private f(String str, int i, String str2, com.launchdarkly.sdk.i iVar) {
        super(str, i);
        this.name = str2;
        this.type = iVar;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }
}
