package com.disney.id.android.telemetry;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.ui.BiometricActivity;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b+\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\b\u0081\b\u0018\u0000 u2\u00020\u0001:\u0001uB»\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b#\u0010$J\u0006\u0010F\u001a\u00020GJ\u0006\u0010H\u001a\u00020IJS\u0010J\u001a\u00020\u00002\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010G¢\u0006\u0002\u0010MJ\u0018\u0010N\u001a\u00020\u00032\u0006\u0010K\u001a\u00020\u00032\u0006\u0010O\u001a\u00020\u0003H\u0002J\b\u0010P\u001a\u00020\u0003H\u0002J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u001bHÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jñ\u0002\u0010p\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010q\u001a\u00020\u001b2\b\u0010r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010s\u001a\u00020GHÖ\u0001J\t\u0010t\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010&R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010&R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010&R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010&R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010&R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010&R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010&R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010&R\u0016\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010&R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010&R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010&R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010&R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010&R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010&R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010&R\u0016\u0010\u001a\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010&R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010&R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010&R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010&R\u0018\u0010 \u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010&R\u0018\u0010!\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010&R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010&¨\u0006v"}, d2 = {"Lcom/disney/id/android/telemetry/TelemetryEvent;", C4Constants.LogDomain.DEFAULT, LightboxActivity.ACTION_NAME_EXTRA, C4Constants.LogDomain.DEFAULT, OneIDTrackerEvent.EVENT_PARAM_BROWSER, LightboxActivity.EVENT_ID_EXTRA, "clientId", "connectionType", IdentityBridge.CONVERSATION_ID, "detectedCountry", "deviceId", "errorCategory", "errorCodes", "eventEndTime", "eventStartTime", OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "makeModel", "mobileLaunchId", OneIDTrackerEvent.EVENT_PARAM_OS, "processTime", "sdkInstallId", "sdkVersion", "swid", "throttleLevel", OneIDTrackerEvent.EVENT_PARAM_TIMESTAMP, "transactionId", "eventCompleted", C4Constants.LogDomain.DEFAULT, OneIDTrackerEvent.EVENT_PARAM_REPORTING, "reportingContext", "reportingSource", "scope", "tags", BiometricActivity.EXTRA_LANGUAGE, "httpStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActionName", "()Ljava/lang/String;", "getBrowser", "getEventId", "getClientId", "getConnectionType", "getConversationId", "getDetectedCountry", "getDeviceId", "getErrorCategory", "getErrorCodes", "getEventEndTime", "getEventStartTime", "getInfo", "getMakeModel", "getMobileLaunchId", "getOs", "getProcessTime", "getSdkInstallId", "getSdkVersion", "getSwid", "getThrottleLevel", "getTimestamp", "getTransactionId", "getEventCompleted", "()Z", "getReporting", "getReportingContext", "getReportingSource", "getScope", "getTags", "getLanguage", "getHttpStatus", "estimatedSerializedBytes", C4Constants.LogDomain.DEFAULT, "toTelemetryEventMap", "Lcom/disney/id/android/telemetry/TelemetryEventMap;", "updateEvent", "category", "codes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/disney/id/android/telemetry/TelemetryEvent;", "mostSevereErrorCategory", "oldCategory", "logLevel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "copy", "equals", "other", "hashCode", "toString", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nTelemetryEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryEvent.kt\ncom/disney/id/android/telemetry/TelemetryEvent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,359:1\n1#2:360\n*E\n"})
public final /* data */ class TelemetryEvent {
    public static final int $stable = 0;
    private static final int ENVELOPE_BYTES = 128;

    @NotNull
    public static final String ERROR_LOG_LEVEL_STRING_VALUE = "50";

    @NotNull
    public static final String INFO_LOG_LEVEL_STRING_VALUE = "30";
    private static final int PER_FIELD_OVERHEAD_BYTES = 24;

    @NotNull
    private static final String TAG = "TelemetryEvent";

    @NotNull
    public static final String WARNING_LOG_LEVEL_STRING_VALUE = "40";

    @NotNull
    private final String actionName;

    @Nullable
    private final String browser;

    @NotNull
    private final String clientId;

    @Nullable
    private final String connectionType;

    @NotNull
    private final String conversationId;

    @Nullable
    private final String detectedCountry;

    @Nullable
    private final String deviceId;

    @Nullable
    private final String errorCategory;

    @Nullable
    private final String errorCodes;
    private final boolean eventCompleted;

    @Nullable
    private final String eventEndTime;

    @NotNull
    private final String eventId;

    @Nullable
    private final String eventStartTime;

    @Nullable
    private final String httpStatus;

    @Nullable
    private final String info;

    @Nullable
    private final String language;

    @Nullable
    private final String makeModel;

    @Nullable
    private final String mobileLaunchId;

    @Nullable
    private final String os;

    @NotNull
    private final String processTime;

    @Nullable
    private final String reporting;

    @Nullable
    private final String reportingContext;

    @Nullable
    private final String reportingSource;

    @Nullable
    private final String scope;

    @Nullable
    private final String sdkInstallId;

    @Nullable
    private final String sdkVersion;

    @Nullable
    private final String swid;

    @Nullable
    private final String tags;

    @Nullable
    private final String throttleLevel;

    @Nullable
    private final String timestamp;

    @Nullable
    private final String transactionId;

    public TelemetryEvent(@NotNull String str, @Nullable String str2, @NotNull String str3, @NotNull String str4, @Nullable String str5, @NotNull String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @NotNull String str17, @Nullable String str18, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable String str22, @Nullable String str23, boolean z, @Nullable String str24, @Nullable String str25, @Nullable String str26, @Nullable String str27, @Nullable String str28, @Nullable String str29, @Nullable String str30) {
        Intrinsics.checkNotNullParameter(str, LightboxActivity.ACTION_NAME_EXTRA);
        Intrinsics.checkNotNullParameter(str3, LightboxActivity.EVENT_ID_EXTRA);
        Intrinsics.checkNotNullParameter(str4, "clientId");
        Intrinsics.checkNotNullParameter(str6, IdentityBridge.CONVERSATION_ID);
        Intrinsics.checkNotNullParameter(str17, "processTime");
        this.actionName = str;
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
        this.eventCompleted = z;
        this.reporting = str24;
        this.reportingContext = str25;
        this.reportingSource = str26;
        this.scope = str27;
        this.tags = str28;
        this.language = str29;
        this.httpStatus = str30;
    }

    public static /* synthetic */ TelemetryEvent copy$default(TelemetryEvent telemetryEvent, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, boolean z, String str24, String str25, String str26, String str27, String str28, String str29, String str30, int i, Object obj) {
        String str31;
        String str32;
        String str33 = (i & 1) != 0 ? telemetryEvent.actionName : str;
        String str34 = (i & 2) != 0 ? telemetryEvent.browser : str2;
        String str35 = (i & 4) != 0 ? telemetryEvent.eventId : str3;
        String str36 = (i & 8) != 0 ? telemetryEvent.clientId : str4;
        String str37 = (i & 16) != 0 ? telemetryEvent.connectionType : str5;
        String str38 = (i & 32) != 0 ? telemetryEvent.conversationId : str6;
        String str39 = (i & 64) != 0 ? telemetryEvent.detectedCountry : str7;
        String str40 = (i & 128) != 0 ? telemetryEvent.deviceId : str8;
        String str41 = (i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? telemetryEvent.errorCategory : str9;
        String str42 = (i & 512) != 0 ? telemetryEvent.errorCodes : str10;
        String str43 = (i & 1024) != 0 ? telemetryEvent.eventEndTime : str11;
        String str44 = (i & 2048) != 0 ? telemetryEvent.eventStartTime : str12;
        String str45 = (i & C4Constants.DocumentFlags.EXISTS) != 0 ? telemetryEvent.info : str13;
        String str46 = (i & 8192) != 0 ? telemetryEvent.makeModel : str14;
        String str47 = str33;
        String str48 = (i & 16384) != 0 ? telemetryEvent.mobileLaunchId : str15;
        String str49 = (i & 32768) != 0 ? telemetryEvent.os : str16;
        String str50 = (i & 65536) != 0 ? telemetryEvent.processTime : str17;
        String str51 = (i & 131072) != 0 ? telemetryEvent.sdkInstallId : str18;
        String str52 = (i & 262144) != 0 ? telemetryEvent.sdkVersion : str19;
        String str53 = (i & 524288) != 0 ? telemetryEvent.swid : str20;
        String str54 = (i & 1048576) != 0 ? telemetryEvent.throttleLevel : str21;
        String str55 = (i & 2097152) != 0 ? telemetryEvent.timestamp : str22;
        String str56 = (i & 4194304) != 0 ? telemetryEvent.transactionId : str23;
        boolean z2 = (i & 8388608) != 0 ? telemetryEvent.eventCompleted : z;
        String str57 = (i & 16777216) != 0 ? telemetryEvent.reporting : str24;
        String str58 = (i & 33554432) != 0 ? telemetryEvent.reportingContext : str25;
        String str59 = (i & 67108864) != 0 ? telemetryEvent.reportingSource : str26;
        String str60 = (i & 134217728) != 0 ? telemetryEvent.scope : str27;
        String str61 = (i & 268435456) != 0 ? telemetryEvent.tags : str28;
        String str62 = (i & 536870912) != 0 ? telemetryEvent.language : str29;
        if ((i & 1073741824) != 0) {
            str32 = str62;
            str31 = telemetryEvent.httpStatus;
        } else {
            str31 = str30;
            str32 = str62;
        }
        return telemetryEvent.copy(str47, str34, str35, str36, str37, str38, str39, str40, str41, str42, str43, str44, str45, str46, str48, str49, str50, str51, str52, str53, str54, str55, str56, z2, str57, str58, str59, str60, str61, str32, str31);
    }

    private final String logLevel() {
        String str = this.errorCategory;
        if (str != null) {
            return Intrinsics.areEqual(str, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN.getDescription()) ? WARNING_LOG_LEVEL_STRING_VALUE : ERROR_LOG_LEVEL_STRING_VALUE;
        }
        return INFO_LOG_LEVEL_STRING_VALUE;
    }

    private final String mostSevereErrorCategory(String category, String oldCategory) {
        TelemetryErrorCategory.Companion companion = TelemetryErrorCategory.INSTANCE;
        int iSeverityOfError = companion.severityOfError(category);
        return (iSeverityOfError == -1 || iSeverityOfError > companion.severityOfError(oldCategory)) ? oldCategory : category;
    }

    public static /* synthetic */ TelemetryEvent updateEvent$default(TelemetryEvent telemetryEvent, String str, String str2, String str3, String str4, String str5, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        if ((i & 32) != 0) {
            num = null;
        }
        return telemetryEvent.updateEvent(str, str2, str3, str4, str5, num);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActionName() {
        return this.actionName;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getErrorCodes() {
        return this.errorCodes;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getEventEndTime() {
        return this.eventEndTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getEventStartTime() {
        return this.eventStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getMakeModel() {
        return this.makeModel;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getMobileLaunchId() {
        return this.mobileLaunchId;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getOs() {
        return this.os;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getProcessTime() {
        return this.processTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getSdkInstallId() {
        return this.sdkInstallId;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBrowser() {
        return this.browser;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getThrottleLevel() {
        return this.throttleLevel;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getTransactionId() {
        return this.transactionId;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final boolean getEventCompleted() {
        return this.eventCompleted;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getReporting() {
        return this.reporting;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getReportingContext() {
        return this.reportingContext;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getReportingSource() {
        return this.reportingSource;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getTags() {
        return this.tags;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEventId() {
        return this.eventId;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    @Nullable
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getHttpStatus() {
        return this.httpStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getConnectionType() {
        return this.connectionType;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDetectedCountry() {
        return this.detectedCountry;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getErrorCategory() {
        return this.errorCategory;
    }

    @NotNull
    public final TelemetryEvent copy(@NotNull String actionName, @Nullable String browser, @NotNull String eventId, @NotNull String clientId, @Nullable String connectionType, @NotNull String conversationId, @Nullable String detectedCountry, @Nullable String deviceId, @Nullable String errorCategory, @Nullable String errorCodes, @Nullable String eventEndTime, @Nullable String eventStartTime, @Nullable String info, @Nullable String makeModel, @Nullable String mobileLaunchId, @Nullable String os, @NotNull String processTime, @Nullable String sdkInstallId, @Nullable String sdkVersion, @Nullable String swid, @Nullable String throttleLevel, @Nullable String timestamp, @Nullable String transactionId, boolean eventCompleted, @Nullable String reporting, @Nullable String reportingContext, @Nullable String reportingSource, @Nullable String scope, @Nullable String tags, @Nullable String language, @Nullable String httpStatus) {
        Intrinsics.checkNotNullParameter(actionName, LightboxActivity.ACTION_NAME_EXTRA);
        Intrinsics.checkNotNullParameter(eventId, LightboxActivity.EVENT_ID_EXTRA);
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(conversationId, IdentityBridge.CONVERSATION_ID);
        Intrinsics.checkNotNullParameter(processTime, "processTime");
        return new TelemetryEvent(actionName, browser, eventId, clientId, connectionType, conversationId, detectedCountry, deviceId, errorCategory, errorCodes, eventEndTime, eventStartTime, info, makeModel, mobileLaunchId, os, processTime, sdkInstallId, sdkVersion, swid, throttleLevel, timestamp, transactionId, eventCompleted, reporting, reportingContext, reportingSource, scope, tags, language, httpStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryEvent)) {
            return false;
        }
        TelemetryEvent telemetryEvent = (TelemetryEvent) other;
        return Intrinsics.areEqual(this.actionName, telemetryEvent.actionName) && Intrinsics.areEqual(this.browser, telemetryEvent.browser) && Intrinsics.areEqual(this.eventId, telemetryEvent.eventId) && Intrinsics.areEqual(this.clientId, telemetryEvent.clientId) && Intrinsics.areEqual(this.connectionType, telemetryEvent.connectionType) && Intrinsics.areEqual(this.conversationId, telemetryEvent.conversationId) && Intrinsics.areEqual(this.detectedCountry, telemetryEvent.detectedCountry) && Intrinsics.areEqual(this.deviceId, telemetryEvent.deviceId) && Intrinsics.areEqual(this.errorCategory, telemetryEvent.errorCategory) && Intrinsics.areEqual(this.errorCodes, telemetryEvent.errorCodes) && Intrinsics.areEqual(this.eventEndTime, telemetryEvent.eventEndTime) && Intrinsics.areEqual(this.eventStartTime, telemetryEvent.eventStartTime) && Intrinsics.areEqual(this.info, telemetryEvent.info) && Intrinsics.areEqual(this.makeModel, telemetryEvent.makeModel) && Intrinsics.areEqual(this.mobileLaunchId, telemetryEvent.mobileLaunchId) && Intrinsics.areEqual(this.os, telemetryEvent.os) && Intrinsics.areEqual(this.processTime, telemetryEvent.processTime) && Intrinsics.areEqual(this.sdkInstallId, telemetryEvent.sdkInstallId) && Intrinsics.areEqual(this.sdkVersion, telemetryEvent.sdkVersion) && Intrinsics.areEqual(this.swid, telemetryEvent.swid) && Intrinsics.areEqual(this.throttleLevel, telemetryEvent.throttleLevel) && Intrinsics.areEqual(this.timestamp, telemetryEvent.timestamp) && Intrinsics.areEqual(this.transactionId, telemetryEvent.transactionId) && this.eventCompleted == telemetryEvent.eventCompleted && Intrinsics.areEqual(this.reporting, telemetryEvent.reporting) && Intrinsics.areEqual(this.reportingContext, telemetryEvent.reportingContext) && Intrinsics.areEqual(this.reportingSource, telemetryEvent.reportingSource) && Intrinsics.areEqual(this.scope, telemetryEvent.scope) && Intrinsics.areEqual(this.tags, telemetryEvent.tags) && Intrinsics.areEqual(this.language, telemetryEvent.language) && Intrinsics.areEqual(this.httpStatus, telemetryEvent.httpStatus);
    }

    public final int estimatedSerializedBytes() {
        int length = 0;
        for (String str : CollectionsKt.listOf(new String[]{this.actionName, this.browser, this.eventId, this.clientId, this.connectionType, this.conversationId, this.detectedCountry, this.deviceId, this.errorCategory, this.errorCodes, this.eventEndTime, this.eventStartTime, this.info, this.makeModel, this.mobileLaunchId, this.os, this.processTime, this.sdkInstallId, this.sdkVersion, this.swid, this.throttleLevel, this.timestamp, this.transactionId, this.reporting, this.reportingContext, this.reportingSource, this.scope, this.tags, this.language, this.httpStatus})) {
            length += (str != null ? str.length() : 0) + 24;
        }
        return length + 128;
    }

    @NotNull
    public final String getActionName() {
        return this.actionName;
    }

    @Nullable
    public final String getBrowser() {
        return this.browser;
    }

    @NotNull
    public final String getClientId() {
        return this.clientId;
    }

    @Nullable
    public final String getConnectionType() {
        return this.connectionType;
    }

    @NotNull
    public final String getConversationId() {
        return this.conversationId;
    }

    @Nullable
    public final String getDetectedCountry() {
        return this.detectedCountry;
    }

    @Nullable
    public final String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    public final String getErrorCategory() {
        return this.errorCategory;
    }

    @Nullable
    public final String getErrorCodes() {
        return this.errorCodes;
    }

    public final boolean getEventCompleted() {
        return this.eventCompleted;
    }

    @Nullable
    public final String getEventEndTime() {
        return this.eventEndTime;
    }

    @NotNull
    public final String getEventId() {
        return this.eventId;
    }

    @Nullable
    public final String getEventStartTime() {
        return this.eventStartTime;
    }

    @Nullable
    public final String getHttpStatus() {
        return this.httpStatus;
    }

    @Nullable
    public final String getInfo() {
        return this.info;
    }

    @Nullable
    public final String getLanguage() {
        return this.language;
    }

    @Nullable
    public final String getMakeModel() {
        return this.makeModel;
    }

    @Nullable
    public final String getMobileLaunchId() {
        return this.mobileLaunchId;
    }

    @Nullable
    public final String getOs() {
        return this.os;
    }

    @NotNull
    public final String getProcessTime() {
        return this.processTime;
    }

    @Nullable
    public final String getReporting() {
        return this.reporting;
    }

    @Nullable
    public final String getReportingContext() {
        return this.reportingContext;
    }

    @Nullable
    public final String getReportingSource() {
        return this.reportingSource;
    }

    @Nullable
    public final String getScope() {
        return this.scope;
    }

    @Nullable
    public final String getSdkInstallId() {
        return this.sdkInstallId;
    }

    @Nullable
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    @Nullable
    public final String getSwid() {
        return this.swid;
    }

    @Nullable
    public final String getTags() {
        return this.tags;
    }

    @Nullable
    public final String getThrottleLevel() {
        return this.throttleLevel;
    }

    @Nullable
    public final String getTimestamp() {
        return this.timestamp;
    }

    @Nullable
    public final String getTransactionId() {
        return this.transactionId;
    }

    public int hashCode() {
        int iHashCode = this.actionName.hashCode() * 31;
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
        int iHashCode22 = (iHashCode21 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.scope;
        int iHashCode23 = (iHashCode22 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.tags;
        int iHashCode24 = (iHashCode23 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.language;
        int iHashCode25 = (iHashCode24 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.httpStatus;
        return iHashCode25 + (str25 != null ? str25.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TelemetryEvent(actionName=" + this.actionName + ", browser=" + this.browser + ", eventId=" + this.eventId + ", clientId=" + this.clientId + ", connectionType=" + this.connectionType + ", conversationId=" + this.conversationId + ", detectedCountry=" + this.detectedCountry + ", deviceId=" + this.deviceId + ", errorCategory=" + this.errorCategory + ", errorCodes=" + this.errorCodes + ", eventEndTime=" + this.eventEndTime + ", eventStartTime=" + this.eventStartTime + ", info=" + this.info + ", makeModel=" + this.makeModel + ", mobileLaunchId=" + this.mobileLaunchId + ", os=" + this.os + ", processTime=" + this.processTime + ", sdkInstallId=" + this.sdkInstallId + ", sdkVersion=" + this.sdkVersion + ", swid=" + this.swid + ", throttleLevel=" + this.throttleLevel + ", timestamp=" + this.timestamp + ", transactionId=" + this.transactionId + ", eventCompleted=" + this.eventCompleted + ", reporting=" + this.reporting + ", reportingContext=" + this.reportingContext + ", reportingSource=" + this.reportingSource + ", scope=" + this.scope + ", tags=" + this.tags + ", language=" + this.language + ", httpStatus=" + this.httpStatus + ")";
    }

    @NotNull
    public final TelemetryEventMap toTelemetryEventMap() {
        return new TelemetryEventMap(this.actionName, this.browser, this.clientId, this.connectionType, this.conversationId, this.detectedCountry, this.deviceId, this.errorCategory, this.errorCodes, this.eventEndTime, this.eventStartTime, this.info, logLevel(), this.makeModel, this.mobileLaunchId, this.os, this.processTime, this.sdkInstallId, this.sdkVersion, this.swid, this.throttleLevel, this.timestamp, this.transactionId, this.scope, null, this.tags, this.language, this.httpStatus, 16777216, null);
    }

    @NotNull
    public final TelemetryEvent updateEvent(@Nullable String category, @Nullable String codes, @Nullable String info, @Nullable String scope, @Nullable String tags, @Nullable Integer httpStatus) {
        String string;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String strMostSevereErrorCategory = category;
        String str7 = codes;
        String str8 = this.errorCategory;
        String str9 = this.errorCodes;
        String str10 = this.info;
        String str11 = this.tags;
        String str12 = this.scope;
        String str13 = str12 == null ? scope : str12;
        if (httpStatus == null || (string = httpStatus.toString()) == null) {
            string = this.httpStatus;
        }
        String str14 = string;
        if (strMostSevereErrorCategory != null) {
            if (str8 != null) {
                strMostSevereErrorCategory = mostSevereErrorCategory(strMostSevereErrorCategory, str8);
                Stumper.Companion.i$default(Stumper.INSTANCE, TAG, "EVENT UPDATE CATEGORY " + ((Object) strMostSevereErrorCategory), null, null, 12, null);
            }
            str = strMostSevereErrorCategory;
        } else {
            str = str8;
        }
        if (str7 != null) {
            if (str9 != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                str7 = String.format("%s,%s", Arrays.copyOf(new Object[]{str9, str7}, 2));
                Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                Stumper.Companion.i$default(Stumper.INSTANCE, TAG, "EVENT UPDATE CODES " + ((Object) str7), null, null, 12, null);
            }
            str2 = str7;
        } else {
            str2 = str9;
        }
        if (info != null) {
            if (str10 != null) {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                str6 = String.format("%s,%s", Arrays.copyOf(new Object[]{str10, info}, 2));
                Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                Stumper.Companion.i$default(Stumper.INSTANCE, TAG, "EVENT UPDATE INFO " + ((Object) str6), null, null, 12, null);
            } else {
                str6 = info;
            }
            str3 = str6;
        } else {
            str3 = str10;
        }
        if (tags != null) {
            if (str11 != null) {
                StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                str5 = String.format("%s,%s", Arrays.copyOf(new Object[]{str11, tags}, 2));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                Stumper.Companion.i$default(Stumper.INSTANCE, TAG, "EVENT UPDATE TAGS " + ((Object) str5), null, null, 12, null);
            } else {
                str5 = tags;
            }
            str4 = str5;
        } else {
            str4 = str11;
        }
        return copy$default(this, null, null, null, null, null, null, null, null, str, str2, null, null, str3, null, null, null, null, null, null, null, null, null, null, false, null, null, null, str13, str4, null, str14, 671083775, null);
    }

    public /* synthetic */ TelemetryEvent(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, boolean z, String str24, String str25, String str26, String str27, String str28, String str29, String str30, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, (i & 8388608) != 0 ? false : z, str24, str25, str26, (i & 134217728) != 0 ? null : str27, (i & 268435456) != 0 ? null : str28, (i & 536870912) != 0 ? null : str29, (i & 1073741824) != 0 ? null : str30);
    }
}
