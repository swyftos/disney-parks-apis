package dj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'CLIENT_MODE_TUTORIAL' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0002\b=\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0003\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>¨\u0006?"}, d2 = {"Ldj/c;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "isGdpr", "<init>", "(Ljava/lang/String;IZ)V", "Z", "()Z", "CLIENT_MODE_ACTIVATION_STATE", "CLIENT_MODE_LONG_SNAPSHOT_SCROLL_DELAY_MILLISECONDS", "CLIENT_MODE_SCREENGRAPH_OPTIMIZATION_MODE", "LOCAL_SESSION_REPLAY_MODE", "LOCAL_LOG_VISUALIZER_MODE", "CLIENT_MODE_TUTORIAL", "USER_ID", "INAPP_USER_ID", "SESSION_ID", "SCREEN_NUMBER", "PAUSED_SESSION_ID", "PAUSED_SCREEN_NUMBER", "SCREEN_TIMESTAMP", "DEVELOPER_MODE_ACTIVATION_STATE", "SESSION_REPLAY_GET_REPLAY_LINK", "SESSION_REPLAY_FORCE_START", "SESSION_REPLAY_DEFAULT_MASKING", "SESSION_REPLAY_SHOW_MASKING_INDICATOR", "SESSION_REPLAY_ETR_ENABLED", "DEVELOPER_SESSION_REPLAY_FORCE_QUALITY_LEVEL", "DEVELOPER_SESSION_REPLAY_FORCE_ANIMATION_DETECTION", "DEVELOPER_SESSION_REPLAY_LOG_VIEWLIGHT_TREE", "DEVELOPER_SESSION_REPLAY_IMAGE_QUALITY_VALUE", "DEVELOPER_SESSION_REPLAY_FPS_VALUE", "DEVELOPER_SESSION_REPLAY_MAXIMUM_USAGE_ON_UI_THREAD_IN_MILLI_SEC", "DEVELOPER_SESSION_REPLAY_URL", "DEVELOPER_SESSION_REPLAY_PRESET_URL", "DEVELOPER_SESSION_TIMEOUT_TO_0", "DEVELOPER_OVERRIDE_FEATURE_FLAGS_ENABLED", "DEVELOPER_OVERRIDE_FEATURE_FLAGS_STATES", "TRACKING_ENABLE", "FORGET_ME", "PAUSE_TRACKING", "VERBOSE_LOG", "RECORDING_SEGMENT_SAMPLE", "RECORDING_RATE_CONFIG", "RAW_CONFIGURATION_AS_JSON", "RAW_CONFIGURATION_UPDATED_AT", "TELEMETRY_IS_REPORT_SENT", "TELEMETRY_IS_FORCED_REPORT_SENT", "LONG_SNAPSHOT_EXPLANATION_SHOWN", "TELEMETRY_CUSTOMER_APP_CODE_VERSION", "TELEMETRY_LAST_REPORT_SENT_TIME_STAMP", "TELEMETRY_NETWORK_MONITORING_RATE", "TELEMETRY_PUBLIC_USAGE_RATE", "LAST_APP_VERSION_NUMBER", "IS_MIGRATED_FROM_PREFS_HELPER", "LAST_SEGMENT", "IS_TRACKABLE", "IS_OPT_OUT", "LAST_EVENT_TIMESTAMP", "IS_HIDE_EVENT_PENDING", "SCHEDULED_APP_HIDE_EVENT", "SURVEYS_FINISHED", "SURVEYS_SHOWN", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c {
    public static final c CLIENT_MODE_TUTORIAL;
    public static final c DEVELOPER_MODE_ACTIVATION_STATE;
    public static final c DEVELOPER_SESSION_REPLAY_URL;
    public static final c INAPP_USER_ID;
    public static final c IS_MIGRATED_FROM_PREFS_HELPER;
    public static final c IS_OPT_OUT;
    public static final c PAUSE_TRACKING;
    public static final c SCREEN_TIMESTAMP;
    public static final c SESSION_REPLAY_ETR_ENABLED;
    public static final c SURVEYS_FINISHED;
    public static final c TELEMETRY_IS_FORCED_REPORT_SENT;
    private final boolean isGdpr;
    public static final c CLIENT_MODE_ACTIVATION_STATE = new c("CLIENT_MODE_ACTIVATION_STATE", 0, false, 1, null);
    public static final c CLIENT_MODE_LONG_SNAPSHOT_SCROLL_DELAY_MILLISECONDS = new c("CLIENT_MODE_LONG_SNAPSHOT_SCROLL_DELAY_MILLISECONDS", 1, false, 1, null);
    public static final c CLIENT_MODE_SCREENGRAPH_OPTIMIZATION_MODE = new c("CLIENT_MODE_SCREENGRAPH_OPTIMIZATION_MODE", 2, false, 1, null);
    public static final c LOCAL_SESSION_REPLAY_MODE = new c("LOCAL_SESSION_REPLAY_MODE", 3, false, 1, null);
    public static final c LOCAL_LOG_VISUALIZER_MODE = new c("LOCAL_LOG_VISUALIZER_MODE", 4, false, 1, null);
    public static final c USER_ID = new c("USER_ID", 6, true);
    public static final c SESSION_ID = new c("SESSION_ID", 8, true);
    public static final c SCREEN_NUMBER = new c("SCREEN_NUMBER", 9, true);
    public static final c PAUSED_SESSION_ID = new c("PAUSED_SESSION_ID", 10, true);
    public static final c PAUSED_SCREEN_NUMBER = new c("PAUSED_SCREEN_NUMBER", 11, true);
    public static final c SESSION_REPLAY_GET_REPLAY_LINK = new c("SESSION_REPLAY_GET_REPLAY_LINK", 14, false, 1, null);
    public static final c SESSION_REPLAY_FORCE_START = new c("SESSION_REPLAY_FORCE_START", 15, false, 1, null);
    public static final c SESSION_REPLAY_DEFAULT_MASKING = new c("SESSION_REPLAY_DEFAULT_MASKING", 16, false, 1, null);
    public static final c SESSION_REPLAY_SHOW_MASKING_INDICATOR = new c("SESSION_REPLAY_SHOW_MASKING_INDICATOR", 17, false, 1, null);
    public static final c DEVELOPER_SESSION_REPLAY_FORCE_QUALITY_LEVEL = new c("DEVELOPER_SESSION_REPLAY_FORCE_QUALITY_LEVEL", 19, false, 1, null);
    public static final c DEVELOPER_SESSION_REPLAY_FORCE_ANIMATION_DETECTION = new c("DEVELOPER_SESSION_REPLAY_FORCE_ANIMATION_DETECTION", 20, false, 1, null);
    public static final c DEVELOPER_SESSION_REPLAY_LOG_VIEWLIGHT_TREE = new c("DEVELOPER_SESSION_REPLAY_LOG_VIEWLIGHT_TREE", 21, false, 1, null);
    public static final c DEVELOPER_SESSION_REPLAY_IMAGE_QUALITY_VALUE = new c("DEVELOPER_SESSION_REPLAY_IMAGE_QUALITY_VALUE", 22, false, 1, null);
    public static final c DEVELOPER_SESSION_REPLAY_FPS_VALUE = new c("DEVELOPER_SESSION_REPLAY_FPS_VALUE", 23, false, 1, null);
    public static final c DEVELOPER_SESSION_REPLAY_MAXIMUM_USAGE_ON_UI_THREAD_IN_MILLI_SEC = new c("DEVELOPER_SESSION_REPLAY_MAXIMUM_USAGE_ON_UI_THREAD_IN_MILLI_SEC", 24, false, 1, null);
    public static final c DEVELOPER_SESSION_REPLAY_PRESET_URL = new c("DEVELOPER_SESSION_REPLAY_PRESET_URL", 26, false, 1, null);
    public static final c DEVELOPER_SESSION_TIMEOUT_TO_0 = new c("DEVELOPER_SESSION_TIMEOUT_TO_0", 27, false, 1, null);
    public static final c DEVELOPER_OVERRIDE_FEATURE_FLAGS_ENABLED = new c("DEVELOPER_OVERRIDE_FEATURE_FLAGS_ENABLED", 28, false, 1, null);
    public static final c DEVELOPER_OVERRIDE_FEATURE_FLAGS_STATES = new c("DEVELOPER_OVERRIDE_FEATURE_FLAGS_STATES", 29, false, 1, null);
    public static final c TRACKING_ENABLE = new c("TRACKING_ENABLE", 30, false, 1, null);
    public static final c FORGET_ME = new c("FORGET_ME", 31, false, 1, null);
    public static final c VERBOSE_LOG = new c("VERBOSE_LOG", 33, false, 1, null);
    public static final c RECORDING_SEGMENT_SAMPLE = new c("RECORDING_SEGMENT_SAMPLE", 34, false, 1, null);
    public static final c RECORDING_RATE_CONFIG = new c("RECORDING_RATE_CONFIG", 35, false, 1, null);
    public static final c RAW_CONFIGURATION_AS_JSON = new c("RAW_CONFIGURATION_AS_JSON", 36, false, 1, null);
    public static final c RAW_CONFIGURATION_UPDATED_AT = new c("RAW_CONFIGURATION_UPDATED_AT", 37, false, 1, null);
    public static final c TELEMETRY_IS_REPORT_SENT = new c("TELEMETRY_IS_REPORT_SENT", 38, false, 1, null);
    public static final c LONG_SNAPSHOT_EXPLANATION_SHOWN = new c("LONG_SNAPSHOT_EXPLANATION_SHOWN", 40, false, 1, null);
    public static final c TELEMETRY_CUSTOMER_APP_CODE_VERSION = new c("TELEMETRY_CUSTOMER_APP_CODE_VERSION", 41, false, 1, null);
    public static final c TELEMETRY_LAST_REPORT_SENT_TIME_STAMP = new c("TELEMETRY_LAST_REPORT_SENT_TIME_STAMP", 42, false, 1, null);
    public static final c TELEMETRY_NETWORK_MONITORING_RATE = new c("TELEMETRY_NETWORK_MONITORING_RATE", 43, false, 1, null);
    public static final c TELEMETRY_PUBLIC_USAGE_RATE = new c("TELEMETRY_PUBLIC_USAGE_RATE", 44, false, 1, null);
    public static final c LAST_APP_VERSION_NUMBER = new c("LAST_APP_VERSION_NUMBER", 45, false, 1, null);
    public static final c LAST_SEGMENT = new c("LAST_SEGMENT", 47, true);
    public static final c IS_TRACKABLE = new c("IS_TRACKABLE", 48, true);
    public static final c LAST_EVENT_TIMESTAMP = new c("LAST_EVENT_TIMESTAMP", 50, true);
    public static final c IS_HIDE_EVENT_PENDING = new c("IS_HIDE_EVENT_PENDING", 51, true);
    public static final c SCHEDULED_APP_HIDE_EVENT = new c("SCHEDULED_APP_HIDE_EVENT", 52, true);
    public static final c SURVEYS_SHOWN = new c("SURVEYS_SHOWN", 54, false, 1, null);
    private static final /* synthetic */ c[] $VALUES = $values();

    private static final /* synthetic */ c[] $values() {
        return new c[]{CLIENT_MODE_ACTIVATION_STATE, CLIENT_MODE_LONG_SNAPSHOT_SCROLL_DELAY_MILLISECONDS, CLIENT_MODE_SCREENGRAPH_OPTIMIZATION_MODE, LOCAL_SESSION_REPLAY_MODE, LOCAL_LOG_VISUALIZER_MODE, CLIENT_MODE_TUTORIAL, USER_ID, INAPP_USER_ID, SESSION_ID, SCREEN_NUMBER, PAUSED_SESSION_ID, PAUSED_SCREEN_NUMBER, SCREEN_TIMESTAMP, DEVELOPER_MODE_ACTIVATION_STATE, SESSION_REPLAY_GET_REPLAY_LINK, SESSION_REPLAY_FORCE_START, SESSION_REPLAY_DEFAULT_MASKING, SESSION_REPLAY_SHOW_MASKING_INDICATOR, SESSION_REPLAY_ETR_ENABLED, DEVELOPER_SESSION_REPLAY_FORCE_QUALITY_LEVEL, DEVELOPER_SESSION_REPLAY_FORCE_ANIMATION_DETECTION, DEVELOPER_SESSION_REPLAY_LOG_VIEWLIGHT_TREE, DEVELOPER_SESSION_REPLAY_IMAGE_QUALITY_VALUE, DEVELOPER_SESSION_REPLAY_FPS_VALUE, DEVELOPER_SESSION_REPLAY_MAXIMUM_USAGE_ON_UI_THREAD_IN_MILLI_SEC, DEVELOPER_SESSION_REPLAY_URL, DEVELOPER_SESSION_REPLAY_PRESET_URL, DEVELOPER_SESSION_TIMEOUT_TO_0, DEVELOPER_OVERRIDE_FEATURE_FLAGS_ENABLED, DEVELOPER_OVERRIDE_FEATURE_FLAGS_STATES, TRACKING_ENABLE, FORGET_ME, PAUSE_TRACKING, VERBOSE_LOG, RECORDING_SEGMENT_SAMPLE, RECORDING_RATE_CONFIG, RAW_CONFIGURATION_AS_JSON, RAW_CONFIGURATION_UPDATED_AT, TELEMETRY_IS_REPORT_SENT, TELEMETRY_IS_FORCED_REPORT_SENT, LONG_SNAPSHOT_EXPLANATION_SHOWN, TELEMETRY_CUSTOMER_APP_CODE_VERSION, TELEMETRY_LAST_REPORT_SENT_TIME_STAMP, TELEMETRY_NETWORK_MONITORING_RATE, TELEMETRY_PUBLIC_USAGE_RATE, LAST_APP_VERSION_NUMBER, IS_MIGRATED_FROM_PREFS_HELPER, LAST_SEGMENT, IS_TRACKABLE, IS_OPT_OUT, LAST_EVENT_TIMESTAMP, IS_HIDE_EVENT_PENDING, SCHEDULED_APP_HIDE_EVENT, SURVEYS_FINISHED, SURVEYS_SHOWN};
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        CLIENT_MODE_TUTORIAL = new c("CLIENT_MODE_TUTORIAL", 5, false, 1, defaultConstructorMarker);
        int i = 1;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        boolean z = false;
        INAPP_USER_ID = new c("INAPP_USER_ID", 7, z, i, defaultConstructorMarker2);
        SCREEN_TIMESTAMP = new c("SCREEN_TIMESTAMP", 12, z, i, defaultConstructorMarker2);
        DEVELOPER_MODE_ACTIVATION_STATE = new c("DEVELOPER_MODE_ACTIVATION_STATE", 13, false, 1, defaultConstructorMarker);
        DefaultConstructorMarker defaultConstructorMarker3 = null;
        SESSION_REPLAY_ETR_ENABLED = new c("SESSION_REPLAY_ETR_ENABLED", 18, false, 1, defaultConstructorMarker3);
        DEVELOPER_SESSION_REPLAY_URL = new c("DEVELOPER_SESSION_REPLAY_URL", 25, false, 1, defaultConstructorMarker3);
        PAUSE_TRACKING = new c("PAUSE_TRACKING", 32, false, 1, defaultConstructorMarker3);
        TELEMETRY_IS_FORCED_REPORT_SENT = new c("TELEMETRY_IS_FORCED_REPORT_SENT", 39, false, 1, defaultConstructorMarker3);
        IS_MIGRATED_FROM_PREFS_HELPER = new c("IS_MIGRATED_FROM_PREFS_HELPER", 46, false, 1, defaultConstructorMarker3);
        int i2 = 1;
        DefaultConstructorMarker defaultConstructorMarker4 = null;
        boolean z2 = false;
        IS_OPT_OUT = new c("IS_OPT_OUT", 49, z2, i2, defaultConstructorMarker4);
        SURVEYS_FINISHED = new c("SURVEYS_FINISHED", 53, z2, i2, defaultConstructorMarker4);
    }

    private c(String str, int i, boolean z) {
        super(str, i);
        this.isGdpr = z;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: isGdpr, reason: from getter */
    public final boolean getIsGdpr() {
        return this.isGdpr;
    }

    public /* synthetic */ c(String str, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i2 & 1) != 0 ? false : z);
    }
}
