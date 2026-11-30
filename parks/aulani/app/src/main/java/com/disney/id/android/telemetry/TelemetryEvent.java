package com.disney.id.android.telemetry;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.analytics.GuestFacingErrorEvent;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: TelemetryEvent.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\b\n\u0002\b\u0003\b\u0081\b\u0018\u0000 j2\u00020\u0001:\u0001jB\u0093\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0005\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b \u0010!J\u0006\u0010@\u001a\u00020AJ*\u0010B\u001a\u00020\u00002\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003J\u0018\u0010E\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\u00032\u0006\u0010F\u001a\u00020\u0003H\u0002J\b\u0010G\u001a\u00020\u0003H\u0002J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0005HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JË\u0002\u0010d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010e\u001a\u00020\u00052\b\u0010f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010g\u001a\u00020hHÖ\u0001J\t\u0010i\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010#R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010#R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010#R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010#R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010#R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010#R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010#R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010#R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010#R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010#R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010#R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010#R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010#R\u0016\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010#R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010#R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010#R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010#R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010#R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010#R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010#R\u0016\u0010\u001c\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010%R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010#R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010#R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010#¨\u0006k"}, d2 = {"Lcom/disney/id/android/telemetry/TelemetryEvent;", "", LightboxActivity.ACTION_NAME_EXTRA, "", OneIDTrackerEvent.EVENT_PARAM_ANON, "", OneIDTrackerEvent.EVENT_PARAM_BROWSER, LightboxActivity.EVENT_ID_EXTRA, "clientId", "connectionType", "conversationId", "detectedCountry", "deviceId", GuestFacingErrorEvent.ATTRIBUTE_ERROR_CATEGORY_KEY, "errorCodes", "eventEndTime", "eventStartTime", OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "makeModel", "mobileLaunchId", OneIDTrackerEvent.EVENT_PARAM_OS, "processTime", "sdkInstallId", "sdkVersion", "swid", "throttleLevel", "timestamp", "transactionId", "eventCompleted", OneIDTrackerEvent.EVENT_PARAM_REPORTING, "reportingContext", "reportingSource", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActionName", "()Ljava/lang/String;", "getAnon", "()Z", "getBrowser", "getEventId", "getClientId", "getConnectionType", "getConversationId", "getDetectedCountry", "getDeviceId", "getErrorCategory", "getErrorCodes", "getEventEndTime", "getEventStartTime", "getInfo", "getMakeModel", "getMobileLaunchId", "getOs", "getProcessTime", "getSdkInstallId", "getSdkVersion", "getSwid", "getThrottleLevel", "getTimestamp", "getTransactionId", "getEventCompleted", "getReporting", "getReportingContext", "getReportingSource", "toTelemetryEventMap", "Lcom/disney/id/android/telemetry/TelemetryEventMap;", "updateEvent", "category", "codes", "mostSevereErrorCategory", "oldCategory", "logLevel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class TelemetryEvent {
    public static final int $stable = 0;
    public static final String ERROR_LOG_LEVEL_STRING_VALUE = "50";
    public static final String INFO_LOG_LEVEL_STRING_VALUE = "30";
    private static final String TAG = "TelemetryEvent";
    public static final String WARNING_LOG_LEVEL_STRING_VALUE = "40";
    private final String actionName;
    private final boolean anon;
    private final String browser;
    private final String clientId;
    private final String connectionType;
    private final String conversationId;
    private final String detectedCountry;
    private final String deviceId;
    private final String errorCategory;
    private final String errorCodes;
    private final boolean eventCompleted;
    private final String eventEndTime;
    private final String eventId;
    private final String eventStartTime;
    private final String info;
    private final String makeModel;
    private final String mobileLaunchId;
    private final String os;
    private final String processTime;
    private final String reporting;
    private final String reportingContext;
    private final String reportingSource;
    private final String sdkInstallId;
    private final String sdkVersion;
    private final String swid;
    private final String throttleLevel;
    private final String timestamp;
    private final String transactionId;

    public static /* synthetic */ TelemetryEvent copy$default(TelemetryEvent telemetryEvent, String str, boolean z, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, boolean z2, String str24, String str25, String str26, int i, Object obj) {
        String str27;
        String str28;
        String str29 = (i & 1) != 0 ? telemetryEvent.actionName : str;
        boolean z3 = (i & 2) != 0 ? telemetryEvent.anon : z;
        String str30 = (i & 4) != 0 ? telemetryEvent.browser : str2;
        String str31 = (i & 8) != 0 ? telemetryEvent.eventId : str3;
        String str32 = (i & 16) != 0 ? telemetryEvent.clientId : str4;
        String str33 = (i & 32) != 0 ? telemetryEvent.connectionType : str5;
        String str34 = (i & 64) != 0 ? telemetryEvent.conversationId : str6;
        String str35 = (i & 128) != 0 ? telemetryEvent.detectedCountry : str7;
        String str36 = (i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? telemetryEvent.deviceId : str8;
        String str37 = (i & 512) != 0 ? telemetryEvent.errorCategory : str9;
        String str38 = (i & 1024) != 0 ? telemetryEvent.errorCodes : str10;
        String str39 = (i & 2048) != 0 ? telemetryEvent.eventEndTime : str11;
        String str40 = (i & 4096) != 0 ? telemetryEvent.eventStartTime : str12;
        String str41 = (i & 8192) != 0 ? telemetryEvent.info : str13;
        String str42 = str29;
        String str43 = (i & 16384) != 0 ? telemetryEvent.makeModel : str14;
        String str44 = (i & 32768) != 0 ? telemetryEvent.mobileLaunchId : str15;
        String str45 = (i & ArrayPool.STANDARD_BUFFER_SIZE_BYTES) != 0 ? telemetryEvent.os : str16;
        String str46 = (i & 131072) != 0 ? telemetryEvent.processTime : str17;
        String str47 = (i & 262144) != 0 ? telemetryEvent.sdkInstallId : str18;
        String str48 = (i & 524288) != 0 ? telemetryEvent.sdkVersion : str19;
        String str49 = (i & 1048576) != 0 ? telemetryEvent.swid : str20;
        String str50 = (i & 2097152) != 0 ? telemetryEvent.throttleLevel : str21;
        String str51 = (i & 4194304) != 0 ? telemetryEvent.timestamp : str22;
        String str52 = (i & 8388608) != 0 ? telemetryEvent.transactionId : str23;
        boolean z4 = (i & 16777216) != 0 ? telemetryEvent.eventCompleted : z2;
        String str53 = (i & 33554432) != 0 ? telemetryEvent.reporting : str24;
        String str54 = (i & 67108864) != 0 ? telemetryEvent.reportingContext : str25;
        if ((i & 134217728) != 0) {
            str28 = str54;
            str27 = telemetryEvent.reportingSource;
        } else {
            str27 = str26;
            str28 = str54;
        }
        return telemetryEvent.copy(str42, z3, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, str43, str44, str45, str46, str47, str48, str49, str50, str51, str52, z4, str53, str28, str27);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActionName() {
        return this.actionName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getErrorCategory() {
        return this.errorCategory;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getErrorCodes() {
        return this.errorCodes;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getEventEndTime() {
        return this.eventEndTime;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getEventStartTime() {
        return this.eventStartTime;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getInfo() {
        return this.info;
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
    public final boolean getEventCompleted() {
        return this.eventCompleted;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getReporting() {
        return this.reporting;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getReportingContext() {
        return this.reportingContext;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getReportingSource() {
        return this.reportingSource;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBrowser() {
        return this.browser;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEventId() {
        return this.eventId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getConnectionType() {
        return this.connectionType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDetectedCountry() {
        return this.detectedCountry;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    public final TelemetryEvent copy(String actionName, boolean anon, String browser, String eventId, String clientId, String connectionType, String conversationId, String detectedCountry, String deviceId, String errorCategory, String errorCodes, String eventEndTime, String eventStartTime, String info, String makeModel, String mobileLaunchId, String os, String processTime, String sdkInstallId, String sdkVersion, String swid, String throttleLevel, String timestamp, String transactionId, boolean eventCompleted, String reporting, String reportingContext, String reportingSource) {
        Intrinsics.checkNotNullParameter(actionName, LightboxActivity.ACTION_NAME_EXTRA);
        Intrinsics.checkNotNullParameter(eventId, LightboxActivity.EVENT_ID_EXTRA);
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(processTime, "processTime");
        return new TelemetryEvent(actionName, anon, browser, eventId, clientId, connectionType, conversationId, detectedCountry, deviceId, errorCategory, errorCodes, eventEndTime, eventStartTime, info, makeModel, mobileLaunchId, os, processTime, sdkInstallId, sdkVersion, swid, throttleLevel, timestamp, transactionId, eventCompleted, reporting, reportingContext, reportingSource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryEvent)) {
            return false;
        }
        TelemetryEvent telemetryEvent = (TelemetryEvent) other;
        return Intrinsics.areEqual(this.actionName, telemetryEvent.actionName) && this.anon == telemetryEvent.anon && Intrinsics.areEqual(this.browser, telemetryEvent.browser) && Intrinsics.areEqual(this.eventId, telemetryEvent.eventId) && Intrinsics.areEqual(this.clientId, telemetryEvent.clientId) && Intrinsics.areEqual(this.connectionType, telemetryEvent.connectionType) && Intrinsics.areEqual(this.conversationId, telemetryEvent.conversationId) && Intrinsics.areEqual(this.detectedCountry, telemetryEvent.detectedCountry) && Intrinsics.areEqual(this.deviceId, telemetryEvent.deviceId) && Intrinsics.areEqual(this.errorCategory, telemetryEvent.errorCategory) && Intrinsics.areEqual(this.errorCodes, telemetryEvent.errorCodes) && Intrinsics.areEqual(this.eventEndTime, telemetryEvent.eventEndTime) && Intrinsics.areEqual(this.eventStartTime, telemetryEvent.eventStartTime) && Intrinsics.areEqual(this.info, telemetryEvent.info) && Intrinsics.areEqual(this.makeModel, telemetryEvent.makeModel) && Intrinsics.areEqual(this.mobileLaunchId, telemetryEvent.mobileLaunchId) && Intrinsics.areEqual(this.os, telemetryEvent.os) && Intrinsics.areEqual(this.processTime, telemetryEvent.processTime) && Intrinsics.areEqual(this.sdkInstallId, telemetryEvent.sdkInstallId) && Intrinsics.areEqual(this.sdkVersion, telemetryEvent.sdkVersion) && Intrinsics.areEqual(this.swid, telemetryEvent.swid) && Intrinsics.areEqual(this.throttleLevel, telemetryEvent.throttleLevel) && Intrinsics.areEqual(this.timestamp, telemetryEvent.timestamp) && Intrinsics.areEqual(this.transactionId, telemetryEvent.transactionId) && this.eventCompleted == telemetryEvent.eventCompleted && Intrinsics.areEqual(this.reporting, telemetryEvent.reporting) && Intrinsics.areEqual(this.reportingContext, telemetryEvent.reportingContext) && Intrinsics.areEqual(this.reportingSource, telemetryEvent.reportingSource);
    }

    public int hashCode() {
        int iHashCode = ((this.actionName.hashCode() * 31) + Boolean.hashCode(this.anon)) * 31;
        String str = this.browser;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.eventId.hashCode()) * 31) + this.clientId.hashCode()) * 31;
        String str2 = this.connectionType;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.conversationId.hashCode()) * 31;
        String str3 = this.detectedCountry;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.deviceId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.errorCategory;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.errorCodes;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.eventEndTime;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.eventStartTime;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.info;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.makeModel;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.mobileLaunchId;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.os;
        int iHashCode13 = (((iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31) + this.processTime.hashCode()) * 31;
        String str13 = this.sdkInstallId;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.sdkVersion;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.swid;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.throttleLevel;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.timestamp;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.transactionId;
        int iHashCode19 = (((iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31) + Boolean.hashCode(this.eventCompleted)) * 31;
        String str19 = this.reporting;
        int iHashCode20 = (iHashCode19 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.reportingContext;
        int iHashCode21 = (iHashCode20 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.reportingSource;
        return iHashCode21 + (str21 != null ? str21.hashCode() : 0);
    }

    public String toString() {
        return "TelemetryEvent(actionName=" + this.actionName + ", anon=" + this.anon + ", browser=" + this.browser + ", eventId=" + this.eventId + ", clientId=" + this.clientId + ", connectionType=" + this.connectionType + ", conversationId=" + this.conversationId + ", detectedCountry=" + this.detectedCountry + ", deviceId=" + this.deviceId + ", errorCategory=" + this.errorCategory + ", errorCodes=" + this.errorCodes + ", eventEndTime=" + this.eventEndTime + ", eventStartTime=" + this.eventStartTime + ", info=" + this.info + ", makeModel=" + this.makeModel + ", mobileLaunchId=" + this.mobileLaunchId + ", os=" + this.os + ", processTime=" + this.processTime + ", sdkInstallId=" + this.sdkInstallId + ", sdkVersion=" + this.sdkVersion + ", swid=" + this.swid + ", throttleLevel=" + this.throttleLevel + ", timestamp=" + this.timestamp + ", transactionId=" + this.transactionId + ", eventCompleted=" + this.eventCompleted + ", reporting=" + this.reporting + ", reportingContext=" + this.reportingContext + ", reportingSource=" + this.reportingSource + ")";
    }

    public TelemetryEvent(String str, boolean z, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, boolean z2, String str24, String str25, String str26) {
        Intrinsics.checkNotNullParameter(str, LightboxActivity.ACTION_NAME_EXTRA);
        Intrinsics.checkNotNullParameter(str3, LightboxActivity.EVENT_ID_EXTRA);
        Intrinsics.checkNotNullParameter(str4, "clientId");
        Intrinsics.checkNotNullParameter(str6, "conversationId");
        Intrinsics.checkNotNullParameter(str17, "processTime");
        this.actionName = str;
        this.anon = z;
        this.browser = str2;
        this.eventId = str3;
        this.clientId = str4;
        this.connectionType = str5;
        this.conversationId = str6;
        this.detectedCountry = str7;
        this.deviceId = str8;
        this.errorCategory = str9;
        this.errorCodes = str10;
        this.eventEndTime = str11;
        this.eventStartTime = str12;
        this.info = str13;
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
        this.eventCompleted = z2;
        this.reporting = str24;
        this.reportingContext = str25;
        this.reportingSource = str26;
    }

    public /* synthetic */ TelemetryEvent(String str, boolean z, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, boolean z2, String str24, String str25, String str26, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, (i & 16777216) != 0 ? false : z2, str24, str25, str26);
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

    public final String getEventId() {
        return this.eventId;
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

    public final boolean getEventCompleted() {
        return this.eventCompleted;
    }

    public final String getReporting() {
        return this.reporting;
    }

    public final String getReportingContext() {
        return this.reportingContext;
    }

    public final String getReportingSource() {
        return this.reportingSource;
    }

    public final TelemetryEventMap toTelemetryEventMap() {
        return new TelemetryEventMap(this.actionName, this.anon, this.browser, this.clientId, this.connectionType, this.conversationId, this.detectedCountry, this.deviceId, this.errorCategory, this.errorCodes, this.eventEndTime, this.eventStartTime, this.info, logLevel(), this.makeModel, this.mobileLaunchId, this.os, this.processTime, this.sdkInstallId, this.sdkVersion, this.swid, this.throttleLevel, this.timestamp, this.transactionId, null, 16777216, null);
    }

    public static /* synthetic */ TelemetryEvent updateEvent$default(TelemetryEvent telemetryEvent, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return telemetryEvent.updateEvent(str, str2, str3);
    }

    public final TelemetryEvent updateEvent(String category, String codes, String info) {
        String str;
        String str2;
        String str3;
        String str4;
        String strMostSevereErrorCategory = category;
        String str5 = codes;
        String str6 = this.errorCategory;
        String str7 = this.errorCodes;
        String str8 = this.info;
        if (strMostSevereErrorCategory != null) {
            if (str6 != null) {
                strMostSevereErrorCategory = mostSevereErrorCategory(strMostSevereErrorCategory, str6);
                Stumper.Companion.i$default(Stumper.INSTANCE, TAG, "EVENT UPDATE CATEGORY " + ((Object) strMostSevereErrorCategory), null, null, 12, null);
            }
            str = strMostSevereErrorCategory;
        } else {
            str = str6;
        }
        if (str5 != null) {
            if (str7 != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                str5 = String.format("%s,%s", Arrays.copyOf(new Object[]{str7, str5}, 2));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                Stumper.Companion.i$default(Stumper.INSTANCE, TAG, "EVENT UPDATE CODES " + ((Object) str5), null, null, 12, null);
            }
            str2 = str5;
        } else {
            str2 = str7;
        }
        if (info != null) {
            if (str8 != null) {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                str4 = String.format("%s,%s", Arrays.copyOf(new Object[]{str8, info}, 2));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                Stumper.Companion.i$default(Stumper.INSTANCE, TAG, "EVENT UPDATE INFO " + ((Object) str4), null, null, 12, null);
            } else {
                str4 = info;
            }
            str3 = str4;
        } else {
            str3 = str8;
        }
        return copy$default(this, null, false, null, null, null, null, null, null, null, str, str2, null, null, str3, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 268425727, null);
    }

    private final String mostSevereErrorCategory(String category, String oldCategory) {
        int iSeverityOfError = TelemetryErrorCategory.INSTANCE.severityOfError(category);
        return (iSeverityOfError == -1 || iSeverityOfError > TelemetryErrorCategory.INSTANCE.severityOfError(oldCategory)) ? oldCategory : category;
    }

    private final String logLevel() {
        String str = this.errorCategory;
        if (str != null) {
            if (Intrinsics.areEqual(str, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN.getDescription())) {
                return WARNING_LOG_LEVEL_STRING_VALUE;
            }
            return ERROR_LOG_LEVEL_STRING_VALUE;
        }
        return INFO_LOG_LEVEL_STRING_VALUE;
    }
}
