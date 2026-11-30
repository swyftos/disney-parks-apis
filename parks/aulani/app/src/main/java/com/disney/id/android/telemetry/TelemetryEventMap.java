package com.disney.id.android.telemetry;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.analytics.GuestFacingErrorEvent;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TelemetryEventMap.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\bQ\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001Bù\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J«\u0002\u0010S\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u0003HÆ\u0001J\u0013\u0010T\u001a\u00020\u00052\b\u0010U\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010V\u001a\u00020WHÖ\u0001J\t\u0010X\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010 R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010 R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010 R\u0016\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010 R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010 R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010 R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010 R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010 R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010 R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010 R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010 R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010 R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010 R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010 R\u0016\u0010\u001c\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010 ¨\u0006Y"}, d2 = {"Lcom/disney/id/android/telemetry/TelemetryEventMap;", "", LightboxActivity.ACTION_NAME_EXTRA, "", OneIDTrackerEvent.EVENT_PARAM_ANON, "", OneIDTrackerEvent.EVENT_PARAM_BROWSER, "clientId", "connectionType", "conversationId", "detectedCountry", "deviceId", GuestFacingErrorEvent.ATTRIBUTE_ERROR_CATEGORY_KEY, "errorCodes", "eventEndTime", "eventStartTime", OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "level", "makeModel", "mobileLaunchId", OneIDTrackerEvent.EVENT_PARAM_OS, "processTime", "sdkInstallId", "sdkVersion", "swid", "throttleLevel", "timestamp", "transactionId", "appId", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActionName", "()Ljava/lang/String;", "getAnon", "()Z", "getBrowser", "getClientId", "getConnectionType", "getConversationId", "getDetectedCountry", "getDeviceId", "getErrorCategory", "getErrorCodes", "getEventEndTime", "getEventStartTime", "getInfo", "getLevel", "getMakeModel", "getMobileLaunchId", "getOs", "getProcessTime", "getSdkInstallId", "getSdkVersion", "getSwid", "getThrottleLevel", "getTimestamp", "getTransactionId", "getAppId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "copy", "equals", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class TelemetryEventMap {
    public static final int $stable = 0;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME)
    private final String actionName;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_ANON)
    private final boolean anon;

    @SerializedName(AnalyticsConstants.EventDataKeys.Lifecycle.APP_ID)
    private final String appId;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_BROWSER)
    private final String browser;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID)
    private final String clientId;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE)
    private final String connectionType;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID)
    private final String conversationId;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY)
    private final String detectedCountry;

    @SerializedName("device_id")
    private final String deviceId;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY)
    private final String errorCategory;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES)
    private final String errorCodes;

    @SerializedName("event_end_time")
    private final String eventEndTime;

    @SerializedName("event_start_time")
    private final String eventStartTime;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO)
    private final String info;

    @SerializedName("level")
    private final String level;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL)
    private final String makeModel;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID)
    private final String mobileLaunchId;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_OS)
    private final String os;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME)
    private final String processTime;

    @SerializedName("sdk_install_id")
    private final String sdkInstallId;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION)
    private final String sdkVersion;

    @SerializedName("swid")
    private final String swid;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL)
    private final String throttleLevel;

    @SerializedName("timestamp")
    private final String timestamp;

    @SerializedName(OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID)
    private final String transactionId;

    public static /* synthetic */ TelemetryEventMap copy$default(TelemetryEventMap telemetryEventMap, String str, boolean z, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, int i, Object obj) {
        String str25;
        String str26;
        String str27 = (i & 1) != 0 ? telemetryEventMap.actionName : str;
        boolean z2 = (i & 2) != 0 ? telemetryEventMap.anon : z;
        String str28 = (i & 4) != 0 ? telemetryEventMap.browser : str2;
        String str29 = (i & 8) != 0 ? telemetryEventMap.clientId : str3;
        String str30 = (i & 16) != 0 ? telemetryEventMap.connectionType : str4;
        String str31 = (i & 32) != 0 ? telemetryEventMap.conversationId : str5;
        String str32 = (i & 64) != 0 ? telemetryEventMap.detectedCountry : str6;
        String str33 = (i & 128) != 0 ? telemetryEventMap.deviceId : str7;
        String str34 = (i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? telemetryEventMap.errorCategory : str8;
        String str35 = (i & 512) != 0 ? telemetryEventMap.errorCodes : str9;
        String str36 = (i & 1024) != 0 ? telemetryEventMap.eventEndTime : str10;
        String str37 = (i & 2048) != 0 ? telemetryEventMap.eventStartTime : str11;
        String str38 = (i & 4096) != 0 ? telemetryEventMap.info : str12;
        String str39 = (i & 8192) != 0 ? telemetryEventMap.level : str13;
        String str40 = str27;
        String str41 = (i & 16384) != 0 ? telemetryEventMap.makeModel : str14;
        String str42 = (i & 32768) != 0 ? telemetryEventMap.mobileLaunchId : str15;
        String str43 = (i & ArrayPool.STANDARD_BUFFER_SIZE_BYTES) != 0 ? telemetryEventMap.os : str16;
        String str44 = (i & 131072) != 0 ? telemetryEventMap.processTime : str17;
        String str45 = (i & 262144) != 0 ? telemetryEventMap.sdkInstallId : str18;
        String str46 = (i & 524288) != 0 ? telemetryEventMap.sdkVersion : str19;
        String str47 = (i & 1048576) != 0 ? telemetryEventMap.swid : str20;
        String str48 = (i & 2097152) != 0 ? telemetryEventMap.throttleLevel : str21;
        String str49 = (i & 4194304) != 0 ? telemetryEventMap.timestamp : str22;
        String str50 = (i & 8388608) != 0 ? telemetryEventMap.transactionId : str23;
        if ((i & 16777216) != 0) {
            str26 = str50;
            str25 = telemetryEventMap.appId;
        } else {
            str25 = str24;
            str26 = str50;
        }
        return telemetryEventMap.copy(str40, z2, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str41, str42, str43, str44, str45, str46, str47, str48, str49, str26, str25);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActionName() {
        return this.actionName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getErrorCodes() {
        return this.errorCodes;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getEventEndTime() {
        return this.eventEndTime;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getEventStartTime() {
        return this.eventStartTime;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getLevel() {
        return this.level;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getMakeModel() {
        return this.makeModel;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getMobileLaunchId() {
        return this.mobileLaunchId;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getOs() {
        return this.os;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getProcessTime() {
        return this.processTime;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getSdkInstallId() {
        return this.sdkInstallId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAnon() {
        return this.anon;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getThrottleLevel() {
        return this.throttleLevel;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getTransactionId() {
        return this.transactionId;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBrowser() {
        return this.browser;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getConnectionType() {
        return this.connectionType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDetectedCountry() {
        return this.detectedCountry;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getErrorCategory() {
        return this.errorCategory;
    }

    public final TelemetryEventMap copy(String actionName, boolean anon, String browser, String clientId, String connectionType, String conversationId, String detectedCountry, String deviceId, String errorCategory, String errorCodes, String eventEndTime, String eventStartTime, String info, String level, String makeModel, String mobileLaunchId, String os, String processTime, String sdkInstallId, String sdkVersion, String swid, String throttleLevel, String timestamp, String transactionId, String appId) {
        Intrinsics.checkNotNullParameter(actionName, LightboxActivity.ACTION_NAME_EXTRA);
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(appId, "appId");
        return new TelemetryEventMap(actionName, anon, browser, clientId, connectionType, conversationId, detectedCountry, deviceId, errorCategory, errorCodes, eventEndTime, eventStartTime, info, level, makeModel, mobileLaunchId, os, processTime, sdkInstallId, sdkVersion, swid, throttleLevel, timestamp, transactionId, appId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryEventMap)) {
            return false;
        }
        TelemetryEventMap telemetryEventMap = (TelemetryEventMap) other;
        return Intrinsics.areEqual(this.actionName, telemetryEventMap.actionName) && this.anon == telemetryEventMap.anon && Intrinsics.areEqual(this.browser, telemetryEventMap.browser) && Intrinsics.areEqual(this.clientId, telemetryEventMap.clientId) && Intrinsics.areEqual(this.connectionType, telemetryEventMap.connectionType) && Intrinsics.areEqual(this.conversationId, telemetryEventMap.conversationId) && Intrinsics.areEqual(this.detectedCountry, telemetryEventMap.detectedCountry) && Intrinsics.areEqual(this.deviceId, telemetryEventMap.deviceId) && Intrinsics.areEqual(this.errorCategory, telemetryEventMap.errorCategory) && Intrinsics.areEqual(this.errorCodes, telemetryEventMap.errorCodes) && Intrinsics.areEqual(this.eventEndTime, telemetryEventMap.eventEndTime) && Intrinsics.areEqual(this.eventStartTime, telemetryEventMap.eventStartTime) && Intrinsics.areEqual(this.info, telemetryEventMap.info) && Intrinsics.areEqual(this.level, telemetryEventMap.level) && Intrinsics.areEqual(this.makeModel, telemetryEventMap.makeModel) && Intrinsics.areEqual(this.mobileLaunchId, telemetryEventMap.mobileLaunchId) && Intrinsics.areEqual(this.os, telemetryEventMap.os) && Intrinsics.areEqual(this.processTime, telemetryEventMap.processTime) && Intrinsics.areEqual(this.sdkInstallId, telemetryEventMap.sdkInstallId) && Intrinsics.areEqual(this.sdkVersion, telemetryEventMap.sdkVersion) && Intrinsics.areEqual(this.swid, telemetryEventMap.swid) && Intrinsics.areEqual(this.throttleLevel, telemetryEventMap.throttleLevel) && Intrinsics.areEqual(this.timestamp, telemetryEventMap.timestamp) && Intrinsics.areEqual(this.transactionId, telemetryEventMap.transactionId) && Intrinsics.areEqual(this.appId, telemetryEventMap.appId);
    }

    public int hashCode() {
        int iHashCode = ((this.actionName.hashCode() * 31) + Boolean.hashCode(this.anon)) * 31;
        String str = this.browser;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.clientId.hashCode()) * 31;
        String str2 = this.connectionType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.conversationId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.detectedCountry;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deviceId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.errorCategory;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.errorCodes;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.eventEndTime;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.eventStartTime;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.info;
        int iHashCode11 = (((iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31) + this.level.hashCode()) * 31;
        String str11 = this.makeModel;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.mobileLaunchId;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.os;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.processTime;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.sdkInstallId;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.sdkVersion;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.swid;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.throttleLevel;
        int iHashCode19 = (iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.timestamp;
        int iHashCode20 = (iHashCode19 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.transactionId;
        return ((iHashCode20 + (str20 != null ? str20.hashCode() : 0)) * 31) + this.appId.hashCode();
    }

    public String toString() {
        return "TelemetryEventMap(actionName=" + this.actionName + ", anon=" + this.anon + ", browser=" + this.browser + ", clientId=" + this.clientId + ", connectionType=" + this.connectionType + ", conversationId=" + this.conversationId + ", detectedCountry=" + this.detectedCountry + ", deviceId=" + this.deviceId + ", errorCategory=" + this.errorCategory + ", errorCodes=" + this.errorCodes + ", eventEndTime=" + this.eventEndTime + ", eventStartTime=" + this.eventStartTime + ", info=" + this.info + ", level=" + this.level + ", makeModel=" + this.makeModel + ", mobileLaunchId=" + this.mobileLaunchId + ", os=" + this.os + ", processTime=" + this.processTime + ", sdkInstallId=" + this.sdkInstallId + ", sdkVersion=" + this.sdkVersion + ", swid=" + this.swid + ", throttleLevel=" + this.throttleLevel + ", timestamp=" + this.timestamp + ", transactionId=" + this.transactionId + ", appId=" + this.appId + ")";
    }

    public TelemetryEventMap(String str, boolean z, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24) {
        Intrinsics.checkNotNullParameter(str, LightboxActivity.ACTION_NAME_EXTRA);
        Intrinsics.checkNotNullParameter(str3, "clientId");
        Intrinsics.checkNotNullParameter(str13, "level");
        Intrinsics.checkNotNullParameter(str24, "appId");
        this.actionName = str;
        this.anon = z;
        this.browser = str2;
        this.clientId = str3;
        this.connectionType = str4;
        this.conversationId = str5;
        this.detectedCountry = str6;
        this.deviceId = str7;
        this.errorCategory = str8;
        this.errorCodes = str9;
        this.eventEndTime = str10;
        this.eventStartTime = str11;
        this.info = str12;
        this.level = str13;
        this.makeModel = str14;
        this.mobileLaunchId = str15;
        this.os = str16;
        this.processTime = str17;
        this.sdkInstallId = str18;
        this.sdkVersion = str19;
        this.swid = str20;
        this.throttleLevel = str21;
        this.timestamp = str22;
        this.transactionId = str23;
        this.appId = str24;
    }

    public final String getActionName() {
        return this.actionName;
    }

    public final boolean getAnon() {
        return this.anon;
    }

    public final String getBrowser() {
        return this.browser;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getConnectionType() {
        return this.connectionType;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getDetectedCountry() {
        return this.detectedCountry;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getErrorCategory() {
        return this.errorCategory;
    }

    public final String getErrorCodes() {
        return this.errorCodes;
    }

    public final String getEventEndTime() {
        return this.eventEndTime;
    }

    public final String getEventStartTime() {
        return this.eventStartTime;
    }

    public final String getInfo() {
        return this.info;
    }

    public final String getLevel() {
        return this.level;
    }

    public final String getMakeModel() {
        return this.makeModel;
    }

    public final String getMobileLaunchId() {
        return this.mobileLaunchId;
    }

    public final String getOs() {
        return this.os;
    }

    public final String getProcessTime() {
        return this.processTime;
    }

    public final String getSdkInstallId() {
        return this.sdkInstallId;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final String getSwid() {
        return this.swid;
    }

    public final String getThrottleLevel() {
        return this.throttleLevel;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final String getTransactionId() {
        return this.transactionId;
    }

    public final String getAppId() {
        return this.appId;
    }

    public /* synthetic */ TelemetryEventMap(String str, boolean z, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, (i & 16777216) != 0 ? "IDENTITY-SDK-V5" : str24);
    }
}
