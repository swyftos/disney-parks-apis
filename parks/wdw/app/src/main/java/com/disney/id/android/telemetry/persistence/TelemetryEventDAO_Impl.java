package com.disney.id.android.telemetry.persistence;

import androidx.room.f0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.telemetry.TelemetryEvent;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.ui.BiometricActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import m9.o;
import m9.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 ,2\u00020\u0001:\u0001,B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\nJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0096@¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0014\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0015\u0010\u000eJ\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0096@¢\u0006\u0004\b\u0016\u0010\u000eJ\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u001c\u0010\u001aJ\u0018\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u001e\u0010\u001aJ\u0018\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b \u0010!J\u001e\u0010#\u001a\u00020\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00170\fH\u0096@¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO_Impl;", "Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/disney/id/android/telemetry/TelemetryEvent;", "event", C4Constants.LogDomain.DEFAULT, "insert", "(Lcom/disney/id/android/telemetry/TelemetryEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", C4Constants.LogDomain.DEFAULT, "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lpo0/i;", C4Constants.LogDomain.DEFAULT, "observeEventCount", "()Lpo0/i;", "getCompletedEvents", "getCompletedEventCount", "getEventCount", "getUnfinishedEvents", C4Constants.LogDomain.DEFAULT, LightboxActivity.EVENT_ID_EXTRA, "getEvent", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transactionId", "getEventByTransactionId", "fromEventWithId", IdentityBridge.CONVERSATION_ID, "limit", "deleteOldestEvents", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventIds", "deleteEvents", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfTelemetryEvent", "Landroidx/room/j;", "Landroidx/room/h;", "__deleteAdapterOfTelemetryEvent", "Landroidx/room/h;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class TelemetryEventDAO_Impl implements TelemetryEventDAO {

    @NotNull
    private final f0 __db;

    @NotNull
    private final androidx.room.h<TelemetryEvent> __deleteAdapterOfTelemetryEvent;

    @NotNull
    private final androidx.room.j<TelemetryEvent> __insertAdapterOfTelemetryEvent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO_Impl$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "getRequiredConverters", C4Constants.LogDomain.DEFAULT, "Lkotlin/reflect/KClass;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<KClass<?>> getRequiredConverters() {
            return CollectionsKt.emptyList();
        }

        private Companion() {
        }
    }

    public TelemetryEventDAO_Impl(@NotNull f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfTelemetryEvent = new androidx.room.j<TelemetryEvent>() { // from class: com.disney.id.android.telemetry.persistence.TelemetryEventDAO_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `TelemetryEvent` (`action_name`,`browser`,`event_id`,`client_id`,`connection_type`,`conversation_id`,`detected_country`,`device_id`,`error_category`,`error_codes`,`event_end_time`,`event_start_time`,`info`,`make_model`,`mobile_launch_id`,`os`,`process_time`,`sdk_install_id`,`sdk_version`,`swid`,`throttle_level`,`timestamp`,`transaction_id`,`eventCompleted`,`reporting`,`context`,`source`,`scope`,`tags`,`language`,`http_status`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, TelemetryEvent entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.R0(1, entity.getActionName());
                String browser = entity.getBrowser();
                if (browser == null) {
                    statement.h(2);
                } else {
                    statement.R0(2, browser);
                }
                statement.R0(3, entity.getEventId());
                statement.R0(4, entity.getClientId());
                String connectionType = entity.getConnectionType();
                if (connectionType == null) {
                    statement.h(5);
                } else {
                    statement.R0(5, connectionType);
                }
                statement.R0(6, entity.getConversationId());
                String detectedCountry = entity.getDetectedCountry();
                if (detectedCountry == null) {
                    statement.h(7);
                } else {
                    statement.R0(7, detectedCountry);
                }
                String deviceId = entity.getDeviceId();
                if (deviceId == null) {
                    statement.h(8);
                } else {
                    statement.R0(8, deviceId);
                }
                String errorCategory = entity.getErrorCategory();
                if (errorCategory == null) {
                    statement.h(9);
                } else {
                    statement.R0(9, errorCategory);
                }
                String errorCodes = entity.getErrorCodes();
                if (errorCodes == null) {
                    statement.h(10);
                } else {
                    statement.R0(10, errorCodes);
                }
                String eventEndTime = entity.getEventEndTime();
                if (eventEndTime == null) {
                    statement.h(11);
                } else {
                    statement.R0(11, eventEndTime);
                }
                String eventStartTime = entity.getEventStartTime();
                if (eventStartTime == null) {
                    statement.h(12);
                } else {
                    statement.R0(12, eventStartTime);
                }
                String info = entity.getInfo();
                if (info == null) {
                    statement.h(13);
                } else {
                    statement.R0(13, info);
                }
                String makeModel = entity.getMakeModel();
                if (makeModel == null) {
                    statement.h(14);
                } else {
                    statement.R0(14, makeModel);
                }
                String mobileLaunchId = entity.getMobileLaunchId();
                if (mobileLaunchId == null) {
                    statement.h(15);
                } else {
                    statement.R0(15, mobileLaunchId);
                }
                String os = entity.getOs();
                if (os == null) {
                    statement.h(16);
                } else {
                    statement.R0(16, os);
                }
                statement.R0(17, entity.getProcessTime());
                String sdkInstallId = entity.getSdkInstallId();
                if (sdkInstallId == null) {
                    statement.h(18);
                } else {
                    statement.R0(18, sdkInstallId);
                }
                String sdkVersion = entity.getSdkVersion();
                if (sdkVersion == null) {
                    statement.h(19);
                } else {
                    statement.R0(19, sdkVersion);
                }
                String swid = entity.getSwid();
                if (swid == null) {
                    statement.h(20);
                } else {
                    statement.R0(20, swid);
                }
                String throttleLevel = entity.getThrottleLevel();
                if (throttleLevel == null) {
                    statement.h(21);
                } else {
                    statement.R0(21, throttleLevel);
                }
                String timestamp = entity.getTimestamp();
                if (timestamp == null) {
                    statement.h(22);
                } else {
                    statement.R0(22, timestamp);
                }
                String transactionId = entity.getTransactionId();
                if (transactionId == null) {
                    statement.h(23);
                } else {
                    statement.R0(23, transactionId);
                }
                statement.f(24, entity.getEventCompleted() ? 1L : 0L);
                String reporting = entity.getReporting();
                if (reporting == null) {
                    statement.h(25);
                } else {
                    statement.R0(25, reporting);
                }
                String reportingContext = entity.getReportingContext();
                if (reportingContext == null) {
                    statement.h(26);
                } else {
                    statement.R0(26, reportingContext);
                }
                String reportingSource = entity.getReportingSource();
                if (reportingSource == null) {
                    statement.h(27);
                } else {
                    statement.R0(27, reportingSource);
                }
                String scope = entity.getScope();
                if (scope == null) {
                    statement.h(28);
                } else {
                    statement.R0(28, scope);
                }
                String tags = entity.getTags();
                if (tags == null) {
                    statement.h(29);
                } else {
                    statement.R0(29, tags);
                }
                String language = entity.getLanguage();
                if (language == null) {
                    statement.h(30);
                } else {
                    statement.R0(30, language);
                }
                String httpStatus = entity.getHttpStatus();
                if (httpStatus == null) {
                    statement.h(31);
                } else {
                    statement.R0(31, httpStatus);
                }
            }
        };
        this.__deleteAdapterOfTelemetryEvent = new androidx.room.h<TelemetryEvent>() { // from class: com.disney.id.android.telemetry.persistence.TelemetryEventDAO_Impl.2
            protected String createQuery() {
                return "DELETE FROM `TelemetryEvent` WHERE `event_id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(q9.d statement, TelemetryEvent entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.R0(1, entity.getEventId());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TelemetryEvent conversationId$lambda$10(String str, String str2, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.R0(1, str2);
            int iD = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME);
            int iD2 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_BROWSER);
            int iD3 = o.d(dVarC0, "event_id");
            int iD4 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID);
            int iD5 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE);
            int iD6 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID);
            int iD7 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY);
            int iD8 = o.d(dVarC0, "device_id");
            int iD9 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY);
            int iD10 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES);
            int iD11 = o.d(dVarC0, "event_end_time");
            int iD12 = o.d(dVarC0, "event_start_time");
            int iD13 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            int iD14 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL);
            int iD15 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID);
            int iD16 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_OS);
            int iD17 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME);
            int iD18 = o.d(dVarC0, "sdk_install_id");
            int iD19 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION);
            int iD20 = o.d(dVarC0, "swid");
            int iD21 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL);
            int iD22 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_TIMESTAMP);
            int iD23 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID);
            int iD24 = o.d(dVarC0, "eventCompleted");
            int iD25 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_REPORTING);
            int iD26 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            int iD27 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
            int iD28 = o.d(dVarC0, "scope");
            int iD29 = o.d(dVarC0, "tags");
            int iD30 = o.d(dVarC0, BiometricActivity.EXTRA_LANGUAGE);
            int iD31 = o.d(dVarC0, "http_status");
            if (!dVarC0.A0()) {
                throw new IllegalStateException("The query result was empty, but expected a single row to return a NON-NULL object of type <com.disney.id.android.telemetry.TelemetryEvent>.");
            }
            TelemetryEvent telemetryEvent = new TelemetryEvent(dVarC0.L1(iD), dVarC0.isNull(iD2) ? null : dVarC0.L1(iD2), dVarC0.L1(iD3), dVarC0.L1(iD4), dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5), dVarC0.L1(iD6), dVarC0.isNull(iD7) ? null : dVarC0.L1(iD7), dVarC0.isNull(iD8) ? null : dVarC0.L1(iD8), dVarC0.isNull(iD9) ? null : dVarC0.L1(iD9), dVarC0.isNull(iD10) ? null : dVarC0.L1(iD10), dVarC0.isNull(iD11) ? null : dVarC0.L1(iD11), dVarC0.isNull(iD12) ? null : dVarC0.L1(iD12), dVarC0.isNull(iD13) ? null : dVarC0.L1(iD13), dVarC0.isNull(iD14) ? null : dVarC0.L1(iD14), dVarC0.isNull(iD15) ? null : dVarC0.L1(iD15), dVarC0.isNull(iD16) ? null : dVarC0.L1(iD16), dVarC0.L1(iD17), dVarC0.isNull(iD18) ? null : dVarC0.L1(iD18), dVarC0.isNull(iD19) ? null : dVarC0.L1(iD19), dVarC0.isNull(iD20) ? null : dVarC0.L1(iD20), dVarC0.isNull(iD21) ? null : dVarC0.L1(iD21), dVarC0.isNull(iD22) ? null : dVarC0.L1(iD22), dVarC0.isNull(iD23) ? null : dVarC0.L1(iD23), ((int) dVarC0.getLong(iD24)) != 0, dVarC0.isNull(iD25) ? null : dVarC0.L1(iD25), dVarC0.isNull(iD26) ? null : dVarC0.L1(iD26), dVarC0.isNull(iD27) ? null : dVarC0.L1(iD27), dVarC0.isNull(iD28) ? null : dVarC0.L1(iD28), dVarC0.isNull(iD29) ? null : dVarC0.L1(iD29), dVarC0.isNull(iD30) ? null : dVarC0.L1(iD30), dVarC0.isNull(iD31) ? null : dVarC0.L1(iD31));
            dVarC0.close();
            return telemetryEvent;
        } catch (Throwable th) {
            dVarC0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit delete$lambda$1(TelemetryEventDAO_Impl telemetryEventDAO_Impl, TelemetryEvent telemetryEvent, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        telemetryEventDAO_Impl.__deleteAdapterOfTelemetryEvent.handle(bVar, telemetryEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteEvents$lambda$12(String str, List list, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            Iterator it = list.iterator();
            int i = 1;
            while (it.hasNext()) {
                dVarC0.R0(i, (String) it.next());
                i++;
            }
            dVarC0.A0();
            return Unit.INSTANCE;
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteOldestEvents$lambda$11(String str, int i, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.f(1, i);
            dVarC0.A0();
            return Unit.INSTANCE;
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getAll$lambda$2(String str, q9.b bVar) {
        int i;
        String strL1;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            int iD = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME);
            int iD2 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_BROWSER);
            int iD3 = o.d(dVarC0, "event_id");
            int iD4 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID);
            int iD5 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE);
            int iD6 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID);
            int iD7 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY);
            int iD8 = o.d(dVarC0, "device_id");
            int iD9 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY);
            int iD10 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES);
            int iD11 = o.d(dVarC0, "event_end_time");
            int iD12 = o.d(dVarC0, "event_start_time");
            int iD13 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            int iD14 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL);
            int iD15 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID);
            int iD16 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_OS);
            int iD17 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME);
            int iD18 = o.d(dVarC0, "sdk_install_id");
            int iD19 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION);
            int iD20 = o.d(dVarC0, "swid");
            int iD21 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL);
            int iD22 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_TIMESTAMP);
            int iD23 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID);
            int iD24 = o.d(dVarC0, "eventCompleted");
            int iD25 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_REPORTING);
            int iD26 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            int iD27 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
            int iD28 = o.d(dVarC0, "scope");
            int iD29 = o.d(dVarC0, "tags");
            int iD30 = o.d(dVarC0, BiometricActivity.EXTRA_LANGUAGE);
            int iD31 = o.d(dVarC0, "http_status");
            ArrayList arrayList = new ArrayList();
            while (dVarC0.A0()) {
                String strL2 = dVarC0.L1(iD);
                String strL3 = dVarC0.isNull(iD2) ? null : dVarC0.L1(iD2);
                String strL4 = dVarC0.L1(iD3);
                String strL5 = dVarC0.L1(iD4);
                String strL6 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                String strL7 = dVarC0.L1(iD6);
                String strL8 = dVarC0.isNull(iD7) ? null : dVarC0.L1(iD7);
                String strL9 = dVarC0.isNull(iD8) ? null : dVarC0.L1(iD8);
                String strL10 = dVarC0.isNull(iD9) ? null : dVarC0.L1(iD9);
                String strL11 = dVarC0.isNull(iD10) ? null : dVarC0.L1(iD10);
                String strL12 = dVarC0.isNull(iD11) ? null : dVarC0.L1(iD11);
                String strL13 = dVarC0.isNull(iD12) ? null : dVarC0.L1(iD12);
                String strL14 = dVarC0.isNull(iD13) ? null : dVarC0.L1(iD13);
                if (dVarC0.isNull(iD14)) {
                    i = iD;
                    strL1 = null;
                } else {
                    i = iD;
                    strL1 = dVarC0.L1(iD14);
                }
                String strL15 = dVarC0.isNull(iD15) ? null : dVarC0.L1(iD15);
                int i2 = iD15;
                int i3 = iD16;
                String strL16 = dVarC0.isNull(i3) ? null : dVarC0.L1(i3);
                iD16 = i3;
                int i4 = iD17;
                String strL17 = dVarC0.L1(i4);
                iD17 = i4;
                int i5 = iD18;
                String strL18 = dVarC0.isNull(i5) ? null : dVarC0.L1(i5);
                iD18 = i5;
                int i6 = iD19;
                String strL19 = dVarC0.isNull(i6) ? null : dVarC0.L1(i6);
                iD19 = i6;
                int i7 = iD20;
                String strL20 = dVarC0.isNull(i7) ? null : dVarC0.L1(i7);
                iD20 = i7;
                int i8 = iD21;
                String strL21 = dVarC0.isNull(i8) ? null : dVarC0.L1(i8);
                iD21 = i8;
                int i9 = iD22;
                String strL22 = dVarC0.isNull(i9) ? null : dVarC0.L1(i9);
                iD22 = i9;
                iD23 = iD23;
                String strL23 = dVarC0.isNull(iD23) ? null : dVarC0.L1(iD23);
                int i10 = iD24;
                int i11 = iD2;
                boolean z = ((int) dVarC0.getLong(i10)) != 0;
                int i12 = iD25;
                String strL24 = dVarC0.isNull(i12) ? null : dVarC0.L1(i12);
                int i13 = iD26;
                String strL25 = dVarC0.isNull(i13) ? null : dVarC0.L1(i13);
                int i14 = iD27;
                String strL26 = dVarC0.isNull(i14) ? null : dVarC0.L1(i14);
                iD27 = i14;
                int i15 = iD28;
                String strL27 = dVarC0.isNull(i15) ? null : dVarC0.L1(i15);
                iD28 = i15;
                int i16 = iD29;
                String strL28 = dVarC0.isNull(i16) ? null : dVarC0.L1(i16);
                iD29 = i16;
                int i17 = iD30;
                String strL29 = dVarC0.isNull(i17) ? null : dVarC0.L1(i17);
                iD30 = i17;
                int i18 = iD31;
                iD31 = i18;
                arrayList.add(new TelemetryEvent(strL2, strL3, strL4, strL5, strL6, strL7, strL8, strL9, strL10, strL11, strL12, strL13, strL14, strL1, strL15, strL16, strL17, strL18, strL19, strL20, strL21, strL22, strL23, z, strL24, strL25, strL26, strL27, strL28, strL29, dVarC0.isNull(i18) ? null : dVarC0.L1(i18)));
                iD25 = i12;
                iD2 = i11;
                iD24 = i10;
                iD = i;
                iD26 = i13;
                iD15 = i2;
                iD3 = iD3;
            }
            return arrayList;
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getCompletedEventCount$lambda$5(String str, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            return dVarC0.A0() ? (int) dVarC0.getLong(0) : 0;
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getCompletedEvents$lambda$4(String str, q9.b bVar) {
        int i;
        String strL1;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            int iD = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME);
            int iD2 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_BROWSER);
            int iD3 = o.d(dVarC0, "event_id");
            int iD4 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID);
            int iD5 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE);
            int iD6 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID);
            int iD7 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY);
            int iD8 = o.d(dVarC0, "device_id");
            int iD9 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY);
            int iD10 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES);
            int iD11 = o.d(dVarC0, "event_end_time");
            int iD12 = o.d(dVarC0, "event_start_time");
            int iD13 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            int iD14 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL);
            int iD15 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID);
            int iD16 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_OS);
            int iD17 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME);
            int iD18 = o.d(dVarC0, "sdk_install_id");
            int iD19 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION);
            int iD20 = o.d(dVarC0, "swid");
            int iD21 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL);
            int iD22 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_TIMESTAMP);
            int iD23 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID);
            int iD24 = o.d(dVarC0, "eventCompleted");
            int iD25 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_REPORTING);
            int iD26 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            int iD27 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
            int iD28 = o.d(dVarC0, "scope");
            int iD29 = o.d(dVarC0, "tags");
            int iD30 = o.d(dVarC0, BiometricActivity.EXTRA_LANGUAGE);
            int iD31 = o.d(dVarC0, "http_status");
            ArrayList arrayList = new ArrayList();
            while (dVarC0.A0()) {
                String strL2 = dVarC0.L1(iD);
                String strL3 = dVarC0.isNull(iD2) ? null : dVarC0.L1(iD2);
                String strL4 = dVarC0.L1(iD3);
                String strL5 = dVarC0.L1(iD4);
                String strL6 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                String strL7 = dVarC0.L1(iD6);
                String strL8 = dVarC0.isNull(iD7) ? null : dVarC0.L1(iD7);
                String strL9 = dVarC0.isNull(iD8) ? null : dVarC0.L1(iD8);
                String strL10 = dVarC0.isNull(iD9) ? null : dVarC0.L1(iD9);
                String strL11 = dVarC0.isNull(iD10) ? null : dVarC0.L1(iD10);
                String strL12 = dVarC0.isNull(iD11) ? null : dVarC0.L1(iD11);
                String strL13 = dVarC0.isNull(iD12) ? null : dVarC0.L1(iD12);
                String strL14 = dVarC0.isNull(iD13) ? null : dVarC0.L1(iD13);
                if (dVarC0.isNull(iD14)) {
                    i = iD;
                    strL1 = null;
                } else {
                    i = iD;
                    strL1 = dVarC0.L1(iD14);
                }
                String strL15 = dVarC0.isNull(iD15) ? null : dVarC0.L1(iD15);
                int i2 = iD15;
                int i3 = iD16;
                String strL16 = dVarC0.isNull(i3) ? null : dVarC0.L1(i3);
                iD16 = i3;
                int i4 = iD17;
                String strL17 = dVarC0.L1(i4);
                iD17 = i4;
                int i5 = iD18;
                String strL18 = dVarC0.isNull(i5) ? null : dVarC0.L1(i5);
                iD18 = i5;
                int i6 = iD19;
                String strL19 = dVarC0.isNull(i6) ? null : dVarC0.L1(i6);
                iD19 = i6;
                int i7 = iD20;
                String strL20 = dVarC0.isNull(i7) ? null : dVarC0.L1(i7);
                iD20 = i7;
                int i8 = iD21;
                String strL21 = dVarC0.isNull(i8) ? null : dVarC0.L1(i8);
                iD21 = i8;
                int i9 = iD22;
                String strL22 = dVarC0.isNull(i9) ? null : dVarC0.L1(i9);
                iD22 = i9;
                iD23 = iD23;
                String strL23 = dVarC0.isNull(iD23) ? null : dVarC0.L1(iD23);
                int i10 = iD24;
                int i11 = iD2;
                boolean z = ((int) dVarC0.getLong(i10)) != 0;
                int i12 = iD25;
                String strL24 = dVarC0.isNull(i12) ? null : dVarC0.L1(i12);
                int i13 = iD26;
                String strL25 = dVarC0.isNull(i13) ? null : dVarC0.L1(i13);
                int i14 = iD27;
                String strL26 = dVarC0.isNull(i14) ? null : dVarC0.L1(i14);
                iD27 = i14;
                int i15 = iD28;
                String strL27 = dVarC0.isNull(i15) ? null : dVarC0.L1(i15);
                iD28 = i15;
                int i16 = iD29;
                String strL28 = dVarC0.isNull(i16) ? null : dVarC0.L1(i16);
                iD29 = i16;
                int i17 = iD30;
                String strL29 = dVarC0.isNull(i17) ? null : dVarC0.L1(i17);
                iD30 = i17;
                int i18 = iD31;
                iD31 = i18;
                arrayList.add(new TelemetryEvent(strL2, strL3, strL4, strL5, strL6, strL7, strL8, strL9, strL10, strL11, strL12, strL13, strL14, strL1, strL15, strL16, strL17, strL18, strL19, strL20, strL21, strL22, strL23, z, strL24, strL25, strL26, strL27, strL28, strL29, dVarC0.isNull(i18) ? null : dVarC0.L1(i18)));
                iD25 = i12;
                iD2 = i11;
                iD24 = i10;
                iD = i;
                iD26 = i13;
                iD15 = i2;
                iD3 = iD3;
            }
            return arrayList;
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TelemetryEvent getEvent$lambda$8(String str, String str2, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.R0(1, str2);
            int iD = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME);
            int iD2 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_BROWSER);
            int iD3 = o.d(dVarC0, "event_id");
            int iD4 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID);
            int iD5 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE);
            int iD6 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID);
            int iD7 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY);
            int iD8 = o.d(dVarC0, "device_id");
            int iD9 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY);
            int iD10 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES);
            int iD11 = o.d(dVarC0, "event_end_time");
            int iD12 = o.d(dVarC0, "event_start_time");
            int iD13 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            int iD14 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL);
            int iD15 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID);
            int iD16 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_OS);
            int iD17 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME);
            int iD18 = o.d(dVarC0, "sdk_install_id");
            int iD19 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION);
            int iD20 = o.d(dVarC0, "swid");
            int iD21 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL);
            int iD22 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_TIMESTAMP);
            int iD23 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID);
            int iD24 = o.d(dVarC0, "eventCompleted");
            int iD25 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_REPORTING);
            int iD26 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            int iD27 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
            int iD28 = o.d(dVarC0, "scope");
            int iD29 = o.d(dVarC0, "tags");
            int iD30 = o.d(dVarC0, BiometricActivity.EXTRA_LANGUAGE);
            int iD31 = o.d(dVarC0, "http_status");
            TelemetryEvent telemetryEvent = null;
            if (dVarC0.A0()) {
                telemetryEvent = new TelemetryEvent(dVarC0.L1(iD), dVarC0.isNull(iD2) ? null : dVarC0.L1(iD2), dVarC0.L1(iD3), dVarC0.L1(iD4), dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5), dVarC0.L1(iD6), dVarC0.isNull(iD7) ? null : dVarC0.L1(iD7), dVarC0.isNull(iD8) ? null : dVarC0.L1(iD8), dVarC0.isNull(iD9) ? null : dVarC0.L1(iD9), dVarC0.isNull(iD10) ? null : dVarC0.L1(iD10), dVarC0.isNull(iD11) ? null : dVarC0.L1(iD11), dVarC0.isNull(iD12) ? null : dVarC0.L1(iD12), dVarC0.isNull(iD13) ? null : dVarC0.L1(iD13), dVarC0.isNull(iD14) ? null : dVarC0.L1(iD14), dVarC0.isNull(iD15) ? null : dVarC0.L1(iD15), dVarC0.isNull(iD16) ? null : dVarC0.L1(iD16), dVarC0.L1(iD17), dVarC0.isNull(iD18) ? null : dVarC0.L1(iD18), dVarC0.isNull(iD19) ? null : dVarC0.L1(iD19), dVarC0.isNull(iD20) ? null : dVarC0.L1(iD20), dVarC0.isNull(iD21) ? null : dVarC0.L1(iD21), dVarC0.isNull(iD22) ? null : dVarC0.L1(iD22), dVarC0.isNull(iD23) ? null : dVarC0.L1(iD23), ((int) dVarC0.getLong(iD24)) != 0, dVarC0.isNull(iD25) ? null : dVarC0.L1(iD25), dVarC0.isNull(iD26) ? null : dVarC0.L1(iD26), dVarC0.isNull(iD27) ? null : dVarC0.L1(iD27), dVarC0.isNull(iD28) ? null : dVarC0.L1(iD28), dVarC0.isNull(iD29) ? null : dVarC0.L1(iD29), dVarC0.isNull(iD30) ? null : dVarC0.L1(iD30), dVarC0.isNull(iD31) ? null : dVarC0.L1(iD31));
            }
            return telemetryEvent;
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TelemetryEvent getEventByTransactionId$lambda$9(String str, String str2, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            dVarC0.R0(1, str2);
            int iD = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME);
            int iD2 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_BROWSER);
            int iD3 = o.d(dVarC0, "event_id");
            int iD4 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID);
            int iD5 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE);
            int iD6 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID);
            int iD7 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY);
            int iD8 = o.d(dVarC0, "device_id");
            int iD9 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY);
            int iD10 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES);
            int iD11 = o.d(dVarC0, "event_end_time");
            int iD12 = o.d(dVarC0, "event_start_time");
            int iD13 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            int iD14 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL);
            int iD15 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID);
            int iD16 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_OS);
            int iD17 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME);
            int iD18 = o.d(dVarC0, "sdk_install_id");
            int iD19 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION);
            int iD20 = o.d(dVarC0, "swid");
            int iD21 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL);
            int iD22 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_TIMESTAMP);
            int iD23 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID);
            int iD24 = o.d(dVarC0, "eventCompleted");
            int iD25 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_REPORTING);
            int iD26 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            int iD27 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
            int iD28 = o.d(dVarC0, "scope");
            int iD29 = o.d(dVarC0, "tags");
            int iD30 = o.d(dVarC0, BiometricActivity.EXTRA_LANGUAGE);
            int iD31 = o.d(dVarC0, "http_status");
            TelemetryEvent telemetryEvent = null;
            if (dVarC0.A0()) {
                telemetryEvent = new TelemetryEvent(dVarC0.L1(iD), dVarC0.isNull(iD2) ? null : dVarC0.L1(iD2), dVarC0.L1(iD3), dVarC0.L1(iD4), dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5), dVarC0.L1(iD6), dVarC0.isNull(iD7) ? null : dVarC0.L1(iD7), dVarC0.isNull(iD8) ? null : dVarC0.L1(iD8), dVarC0.isNull(iD9) ? null : dVarC0.L1(iD9), dVarC0.isNull(iD10) ? null : dVarC0.L1(iD10), dVarC0.isNull(iD11) ? null : dVarC0.L1(iD11), dVarC0.isNull(iD12) ? null : dVarC0.L1(iD12), dVarC0.isNull(iD13) ? null : dVarC0.L1(iD13), dVarC0.isNull(iD14) ? null : dVarC0.L1(iD14), dVarC0.isNull(iD15) ? null : dVarC0.L1(iD15), dVarC0.isNull(iD16) ? null : dVarC0.L1(iD16), dVarC0.L1(iD17), dVarC0.isNull(iD18) ? null : dVarC0.L1(iD18), dVarC0.isNull(iD19) ? null : dVarC0.L1(iD19), dVarC0.isNull(iD20) ? null : dVarC0.L1(iD20), dVarC0.isNull(iD21) ? null : dVarC0.L1(iD21), dVarC0.isNull(iD22) ? null : dVarC0.L1(iD22), dVarC0.isNull(iD23) ? null : dVarC0.L1(iD23), ((int) dVarC0.getLong(iD24)) != 0, dVarC0.isNull(iD25) ? null : dVarC0.L1(iD25), dVarC0.isNull(iD26) ? null : dVarC0.L1(iD26), dVarC0.isNull(iD27) ? null : dVarC0.L1(iD27), dVarC0.isNull(iD28) ? null : dVarC0.L1(iD28), dVarC0.isNull(iD29) ? null : dVarC0.L1(iD29), dVarC0.isNull(iD30) ? null : dVarC0.L1(iD30), dVarC0.isNull(iD31) ? null : dVarC0.L1(iD31));
            }
            return telemetryEvent;
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getEventCount$lambda$6(String str, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            return dVarC0.A0() ? (int) dVarC0.getLong(0) : 0;
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getUnfinishedEvents$lambda$7(String str, q9.b bVar) {
        int i;
        String strL1;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            int iD = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME);
            int iD2 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_BROWSER);
            int iD3 = o.d(dVarC0, "event_id");
            int iD4 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID);
            int iD5 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE);
            int iD6 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID);
            int iD7 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY);
            int iD8 = o.d(dVarC0, "device_id");
            int iD9 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY);
            int iD10 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES);
            int iD11 = o.d(dVarC0, "event_end_time");
            int iD12 = o.d(dVarC0, "event_start_time");
            int iD13 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            int iD14 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL);
            int iD15 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID);
            int iD16 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_OS);
            int iD17 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME);
            int iD18 = o.d(dVarC0, "sdk_install_id");
            int iD19 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION);
            int iD20 = o.d(dVarC0, "swid");
            int iD21 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL);
            int iD22 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_TIMESTAMP);
            int iD23 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID);
            int iD24 = o.d(dVarC0, "eventCompleted");
            int iD25 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_REPORTING);
            int iD26 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            int iD27 = o.d(dVarC0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
            int iD28 = o.d(dVarC0, "scope");
            int iD29 = o.d(dVarC0, "tags");
            int iD30 = o.d(dVarC0, BiometricActivity.EXTRA_LANGUAGE);
            int iD31 = o.d(dVarC0, "http_status");
            ArrayList arrayList = new ArrayList();
            while (dVarC0.A0()) {
                String strL2 = dVarC0.L1(iD);
                String strL3 = dVarC0.isNull(iD2) ? null : dVarC0.L1(iD2);
                String strL4 = dVarC0.L1(iD3);
                String strL5 = dVarC0.L1(iD4);
                String strL6 = dVarC0.isNull(iD5) ? null : dVarC0.L1(iD5);
                String strL7 = dVarC0.L1(iD6);
                String strL8 = dVarC0.isNull(iD7) ? null : dVarC0.L1(iD7);
                String strL9 = dVarC0.isNull(iD8) ? null : dVarC0.L1(iD8);
                String strL10 = dVarC0.isNull(iD9) ? null : dVarC0.L1(iD9);
                String strL11 = dVarC0.isNull(iD10) ? null : dVarC0.L1(iD10);
                String strL12 = dVarC0.isNull(iD11) ? null : dVarC0.L1(iD11);
                String strL13 = dVarC0.isNull(iD12) ? null : dVarC0.L1(iD12);
                String strL14 = dVarC0.isNull(iD13) ? null : dVarC0.L1(iD13);
                if (dVarC0.isNull(iD14)) {
                    i = iD;
                    strL1 = null;
                } else {
                    i = iD;
                    strL1 = dVarC0.L1(iD14);
                }
                String strL15 = dVarC0.isNull(iD15) ? null : dVarC0.L1(iD15);
                int i2 = iD15;
                int i3 = iD16;
                String strL16 = dVarC0.isNull(i3) ? null : dVarC0.L1(i3);
                iD16 = i3;
                int i4 = iD17;
                String strL17 = dVarC0.L1(i4);
                iD17 = i4;
                int i5 = iD18;
                String strL18 = dVarC0.isNull(i5) ? null : dVarC0.L1(i5);
                iD18 = i5;
                int i6 = iD19;
                String strL19 = dVarC0.isNull(i6) ? null : dVarC0.L1(i6);
                iD19 = i6;
                int i7 = iD20;
                String strL20 = dVarC0.isNull(i7) ? null : dVarC0.L1(i7);
                iD20 = i7;
                int i8 = iD21;
                String strL21 = dVarC0.isNull(i8) ? null : dVarC0.L1(i8);
                iD21 = i8;
                int i9 = iD22;
                String strL22 = dVarC0.isNull(i9) ? null : dVarC0.L1(i9);
                iD22 = i9;
                iD23 = iD23;
                String strL23 = dVarC0.isNull(iD23) ? null : dVarC0.L1(iD23);
                int i10 = iD24;
                int i11 = iD2;
                boolean z = ((int) dVarC0.getLong(i10)) != 0;
                int i12 = iD25;
                String strL24 = dVarC0.isNull(i12) ? null : dVarC0.L1(i12);
                int i13 = iD26;
                String strL25 = dVarC0.isNull(i13) ? null : dVarC0.L1(i13);
                int i14 = iD27;
                String strL26 = dVarC0.isNull(i14) ? null : dVarC0.L1(i14);
                iD27 = i14;
                int i15 = iD28;
                String strL27 = dVarC0.isNull(i15) ? null : dVarC0.L1(i15);
                iD28 = i15;
                int i16 = iD29;
                String strL28 = dVarC0.isNull(i16) ? null : dVarC0.L1(i16);
                iD29 = i16;
                int i17 = iD30;
                String strL29 = dVarC0.isNull(i17) ? null : dVarC0.L1(i17);
                iD30 = i17;
                int i18 = iD31;
                iD31 = i18;
                arrayList.add(new TelemetryEvent(strL2, strL3, strL4, strL5, strL6, strL7, strL8, strL9, strL10, strL11, strL12, strL13, strL14, strL1, strL15, strL16, strL17, strL18, strL19, strL20, strL21, strL22, strL23, z, strL24, strL25, strL26, strL27, strL28, strL29, dVarC0.isNull(i18) ? null : dVarC0.L1(i18)));
                iD25 = i12;
                iD2 = i11;
                iD24 = i10;
                iD = i;
                iD26 = i13;
                iD15 = i2;
                iD3 = iD3;
            }
            return arrayList;
        } finally {
            dVarC0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insert$lambda$0(TelemetryEventDAO_Impl telemetryEventDAO_Impl, TelemetryEvent telemetryEvent, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        telemetryEventDAO_Impl.__insertAdapterOfTelemetryEvent.insert(bVar, telemetryEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int observeEventCount$lambda$3(String str, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        q9.d dVarC0 = bVar.C0(str);
        try {
            return dVarC0.A0() ? (int) dVarC0.getLong(0) : 0;
        } finally {
            dVarC0.close();
        }
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    @Nullable
    public Object conversationId(@NotNull final String str, @NotNull Continuation<? super TelemetryEvent> continuation) {
        final String str2 = "SELECT * FROM telemetryevent WHERE event_id LIKE ?";
        return m9.c.h(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.e
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.conversationId$lambda$10(str2, str, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    @Nullable
    public Object delete(@NotNull final TelemetryEvent telemetryEvent, @NotNull Continuation<? super Unit> continuation) {
        Object objH = m9.c.h(this.__db, false, true, new Function1() { // from class: com.disney.id.android.telemetry.persistence.i
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.delete$lambda$1(this.a, telemetryEvent, (q9.b) obj);
            }
        }, continuation);
        return objH == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objH : Unit.INSTANCE;
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    @Nullable
    public Object deleteEvents(@NotNull final List<String> list, @NotNull Continuation<? super Unit> continuation) {
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM telemetryevent WHERE event_id IN (");
        s.a(sb, list.size());
        sb.append(")");
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Object objH = m9.c.h(this.__db, false, true, new Function1() { // from class: com.disney.id.android.telemetry.persistence.h
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.deleteEvents$lambda$12(string, list, (q9.b) obj);
            }
        }, continuation);
        return objH == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objH : Unit.INSTANCE;
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    @Nullable
    public Object deleteOldestEvents(final int i, @NotNull Continuation<? super Unit> continuation) {
        final String str = "DELETE FROM telemetryevent WHERE event_id IN (SELECT event_id FROM telemetryevent ORDER BY rowid ASC LIMIT ?)";
        Object objH = m9.c.h(this.__db, false, true, new Function1() { // from class: com.disney.id.android.telemetry.persistence.g
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.deleteOldestEvents$lambda$11(str, i, (q9.b) obj);
            }
        }, continuation);
        return objH == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objH : Unit.INSTANCE;
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    @Nullable
    public Object getAll(@NotNull Continuation<? super List<TelemetryEvent>> continuation) {
        final String str = "SELECT * FROM telemetryevent";
        return m9.c.h(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.b
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.getAll$lambda$2(str, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    @Nullable
    public Object getCompletedEventCount(@NotNull Continuation<? super Integer> continuation) {
        final String str = "SELECT COUNT(*) FROM telemetryevent WHERE eventCompleted = 1";
        return m9.c.h(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.n
            public final Object invoke(Object obj) {
                return Integer.valueOf(TelemetryEventDAO_Impl.getCompletedEventCount$lambda$5(str, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    @Nullable
    public Object getCompletedEvents(@NotNull Continuation<? super List<TelemetryEvent>> continuation) {
        final String str = "SELECT * FROM telemetryevent WHERE eventCompleted = 1";
        return m9.c.h(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.m
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.getCompletedEvents$lambda$4(str, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    @Nullable
    public Object getEvent(@NotNull final String str, @NotNull Continuation<? super TelemetryEvent> continuation) {
        final String str2 = "SELECT * FROM telemetryevent WHERE event_id LIKE ?";
        return m9.c.h(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.c
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.getEvent$lambda$8(str2, str, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    @Nullable
    public Object getEventByTransactionId(@NotNull final String str, @NotNull Continuation<? super TelemetryEvent> continuation) {
        final String str2 = "SELECT * FROM telemetryevent WHERE transaction_id = ? AND eventCompleted = 0 ORDER BY rowid DESC LIMIT 1";
        return m9.c.h(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.d
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.getEventByTransactionId$lambda$9(str2, str, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    @Nullable
    public Object getEventCount(@NotNull Continuation<? super Integer> continuation) {
        final String str = "SELECT COUNT(*) FROM telemetryevent";
        return m9.c.h(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(TelemetryEventDAO_Impl.getEventCount$lambda$6(str, (q9.b) obj));
            }
        }, continuation);
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    @Nullable
    public Object getUnfinishedEvents(@NotNull Continuation<? super List<TelemetryEvent>> continuation) {
        final String str = "SELECT * FROM telemetryevent WHERE eventCompleted = 0";
        return m9.c.h(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.f
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.getUnfinishedEvents$lambda$7(str, (q9.b) obj);
            }
        }, continuation);
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    @Nullable
    public Object insert(@NotNull final TelemetryEvent telemetryEvent, @NotNull Continuation<? super Unit> continuation) {
        Object objH = m9.c.h(this.__db, false, true, new Function1() { // from class: com.disney.id.android.telemetry.persistence.k
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.insert$lambda$0(this.a, telemetryEvent, (q9.b) obj);
            }
        }, continuation);
        return objH == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objH : Unit.INSTANCE;
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    @NotNull
    public po0.i<Integer> observeEventCount() {
        final String str = "SELECT COUNT(*) FROM telemetryevent";
        return h9.k.a(this.__db, false, new String[]{"telemetryevent"}, new Function1() { // from class: com.disney.id.android.telemetry.persistence.j
            public final Object invoke(Object obj) {
                return Integer.valueOf(TelemetryEventDAO_Impl.observeEventCount$lambda$3(str, (q9.b) obj));
            }
        });
    }
}
