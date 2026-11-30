package com.disney.id.android.telemetry.persistence;

import androidx.room.f0;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.telemetry.TelemetryEvent;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.ui.BiometricActivity;
import f9.o;
import f9.s;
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

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 *2\u00020\u0001:\u0001*B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\nJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0096@¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0014\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0015\u0010\u000eJ\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0096@¢\u0006\u0004\b\u0016\u0010\u000eJ\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u001c\u0010\u001aJ\u0018\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u001e\u0010!\u001a\u00020\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\fH\u0096@¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO_Impl;", "Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO;", "Landroidx/room/f0;", "__db", "<init>", "(Landroidx/room/f0;)V", "Lcom/disney/id/android/telemetry/TelemetryEvent;", "event", "", "insert", "(Lcom/disney/id/android/telemetry/TelemetryEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lln0/i;", "", "observeEventCount", "()Lln0/i;", "getCompletedEvents", "getCompletedEventCount", "getEventCount", "getUnfinishedEvents", "", LightboxActivity.EVENT_ID_EXTRA, "getEvent", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fromEventWithId", IdentityBridge.CONVERSATION_ID, "limit", "deleteOldestEvents", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventIds", "deleteEvents", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/f0;", "Landroidx/room/j;", "__insertAdapterOfTelemetryEvent", "Landroidx/room/j;", "Landroidx/room/h;", "__deleteAdapterOfTelemetryEvent", "Landroidx/room/h;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TelemetryEventDAO_Impl implements TelemetryEventDAO {
    private final f0 __db;
    private final androidx.room.h<TelemetryEvent> __deleteAdapterOfTelemetryEvent;
    private final androidx.room.j<TelemetryEvent> __insertAdapterOfTelemetryEvent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<KClass<?>> getRequiredConverters() {
            return CollectionsKt.emptyList();
        }

        private Companion() {
        }
    }

    public TelemetryEventDAO_Impl(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "__db");
        this.__db = f0Var;
        this.__insertAdapterOfTelemetryEvent = new androidx.room.j<TelemetryEvent>() { // from class: com.disney.id.android.telemetry.persistence.TelemetryEventDAO_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `TelemetryEvent` (`action_name`,`browser`,`event_id`,`client_id`,`connection_type`,`conversation_id`,`detected_country`,`device_id`,`error_category`,`error_codes`,`event_end_time`,`event_start_time`,`info`,`make_model`,`mobile_launch_id`,`os`,`process_time`,`sdk_install_id`,`sdk_version`,`swid`,`throttle_level`,`timestamp`,`transaction_id`,`eventCompleted`,`reporting`,`context`,`source`,`scope`,`tags`,`language`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(j9.d statement, TelemetryEvent entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.S0(1, entity.getActionName());
                String browser = entity.getBrowser();
                if (browser == null) {
                    statement.p(2);
                } else {
                    statement.S0(2, browser);
                }
                statement.S0(3, entity.getEventId());
                statement.S0(4, entity.getClientId());
                String connectionType = entity.getConnectionType();
                if (connectionType == null) {
                    statement.p(5);
                } else {
                    statement.S0(5, connectionType);
                }
                statement.S0(6, entity.getConversationId());
                String detectedCountry = entity.getDetectedCountry();
                if (detectedCountry == null) {
                    statement.p(7);
                } else {
                    statement.S0(7, detectedCountry);
                }
                String deviceId = entity.getDeviceId();
                if (deviceId == null) {
                    statement.p(8);
                } else {
                    statement.S0(8, deviceId);
                }
                String errorCategory = entity.getErrorCategory();
                if (errorCategory == null) {
                    statement.p(9);
                } else {
                    statement.S0(9, errorCategory);
                }
                String errorCodes = entity.getErrorCodes();
                if (errorCodes == null) {
                    statement.p(10);
                } else {
                    statement.S0(10, errorCodes);
                }
                String eventEndTime = entity.getEventEndTime();
                if (eventEndTime == null) {
                    statement.p(11);
                } else {
                    statement.S0(11, eventEndTime);
                }
                String eventStartTime = entity.getEventStartTime();
                if (eventStartTime == null) {
                    statement.p(12);
                } else {
                    statement.S0(12, eventStartTime);
                }
                String info = entity.getInfo();
                if (info == null) {
                    statement.p(13);
                } else {
                    statement.S0(13, info);
                }
                String makeModel = entity.getMakeModel();
                if (makeModel == null) {
                    statement.p(14);
                } else {
                    statement.S0(14, makeModel);
                }
                String mobileLaunchId = entity.getMobileLaunchId();
                if (mobileLaunchId == null) {
                    statement.p(15);
                } else {
                    statement.S0(15, mobileLaunchId);
                }
                String os2 = entity.getOs();
                if (os2 == null) {
                    statement.p(16);
                } else {
                    statement.S0(16, os2);
                }
                statement.S0(17, entity.getProcessTime());
                String sdkInstallId = entity.getSdkInstallId();
                if (sdkInstallId == null) {
                    statement.p(18);
                } else {
                    statement.S0(18, sdkInstallId);
                }
                String sdkVersion = entity.getSdkVersion();
                if (sdkVersion == null) {
                    statement.p(19);
                } else {
                    statement.S0(19, sdkVersion);
                }
                String swid = entity.getSwid();
                if (swid == null) {
                    statement.p(20);
                } else {
                    statement.S0(20, swid);
                }
                String throttleLevel = entity.getThrottleLevel();
                if (throttleLevel == null) {
                    statement.p(21);
                } else {
                    statement.S0(21, throttleLevel);
                }
                String timestamp = entity.getTimestamp();
                if (timestamp == null) {
                    statement.p(22);
                } else {
                    statement.S0(22, timestamp);
                }
                String transactionId = entity.getTransactionId();
                if (transactionId == null) {
                    statement.p(23);
                } else {
                    statement.S0(23, transactionId);
                }
                statement.d(24, entity.getEventCompleted() ? 1L : 0L);
                String reporting = entity.getReporting();
                if (reporting == null) {
                    statement.p(25);
                } else {
                    statement.S0(25, reporting);
                }
                String reportingContext = entity.getReportingContext();
                if (reportingContext == null) {
                    statement.p(26);
                } else {
                    statement.S0(26, reportingContext);
                }
                String reportingSource = entity.getReportingSource();
                if (reportingSource == null) {
                    statement.p(27);
                } else {
                    statement.S0(27, reportingSource);
                }
                String scope = entity.getScope();
                if (scope == null) {
                    statement.p(28);
                } else {
                    statement.S0(28, scope);
                }
                String tags = entity.getTags();
                if (tags == null) {
                    statement.p(29);
                } else {
                    statement.S0(29, tags);
                }
                String language = entity.getLanguage();
                if (language == null) {
                    statement.p(30);
                } else {
                    statement.S0(30, language);
                }
            }
        };
        this.__deleteAdapterOfTelemetryEvent = new androidx.room.h<TelemetryEvent>() { // from class: com.disney.id.android.telemetry.persistence.TelemetryEventDAO_Impl.2
            protected String createQuery() {
                return "DELETE FROM `TelemetryEvent` WHERE `event_id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(j9.d statement, TelemetryEvent entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.S0(1, entity.getEventId());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TelemetryEvent conversationId$lambda$9(String str, String str2, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.S0(1, str2);
            int iD = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME);
            int iD2 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_BROWSER);
            int iD3 = o.d(dVarD0, "event_id");
            int iD4 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID);
            int iD5 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE);
            int iD6 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID);
            int iD7 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY);
            int iD8 = o.d(dVarD0, "device_id");
            int iD9 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY);
            int iD10 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES);
            int iD11 = o.d(dVarD0, "event_end_time");
            int iD12 = o.d(dVarD0, "event_start_time");
            int iD13 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            int iD14 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL);
            int iD15 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID);
            int iD16 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_OS);
            int iD17 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME);
            int iD18 = o.d(dVarD0, "sdk_install_id");
            int iD19 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION);
            int iD20 = o.d(dVarD0, "swid");
            int iD21 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL);
            int iD22 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_TIMESTAMP);
            int iD23 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID);
            int iD24 = o.d(dVarD0, "eventCompleted");
            int iD25 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_REPORTING);
            int iD26 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            int iD27 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
            int iD28 = o.d(dVarD0, "scope");
            int iD29 = o.d(dVarD0, "tags");
            int iD30 = o.d(dVarD0, BiometricActivity.EXTRA_LANGUAGE);
            if (!dVarD0.B0()) {
                throw new IllegalStateException("The query result was empty, but expected a single row to return a NON-NULL object of type <com.disney.id.android.telemetry.TelemetryEvent>.");
            }
            TelemetryEvent telemetryEvent = new TelemetryEvent(dVarD0.V1(iD), dVarD0.isNull(iD2) ? null : dVarD0.V1(iD2), dVarD0.V1(iD3), dVarD0.V1(iD4), dVarD0.isNull(iD5) ? null : dVarD0.V1(iD5), dVarD0.V1(iD6), dVarD0.isNull(iD7) ? null : dVarD0.V1(iD7), dVarD0.isNull(iD8) ? null : dVarD0.V1(iD8), dVarD0.isNull(iD9) ? null : dVarD0.V1(iD9), dVarD0.isNull(iD10) ? null : dVarD0.V1(iD10), dVarD0.isNull(iD11) ? null : dVarD0.V1(iD11), dVarD0.isNull(iD12) ? null : dVarD0.V1(iD12), dVarD0.isNull(iD13) ? null : dVarD0.V1(iD13), dVarD0.isNull(iD14) ? null : dVarD0.V1(iD14), dVarD0.isNull(iD15) ? null : dVarD0.V1(iD15), dVarD0.isNull(iD16) ? null : dVarD0.V1(iD16), dVarD0.V1(iD17), dVarD0.isNull(iD18) ? null : dVarD0.V1(iD18), dVarD0.isNull(iD19) ? null : dVarD0.V1(iD19), dVarD0.isNull(iD20) ? null : dVarD0.V1(iD20), dVarD0.isNull(iD21) ? null : dVarD0.V1(iD21), dVarD0.isNull(iD22) ? null : dVarD0.V1(iD22), dVarD0.isNull(iD23) ? null : dVarD0.V1(iD23), ((int) dVarD0.getLong(iD24)) != 0, dVarD0.isNull(iD25) ? null : dVarD0.V1(iD25), dVarD0.isNull(iD26) ? null : dVarD0.V1(iD26), dVarD0.isNull(iD27) ? null : dVarD0.V1(iD27), dVarD0.isNull(iD28) ? null : dVarD0.V1(iD28), dVarD0.isNull(iD29) ? null : dVarD0.V1(iD29), dVarD0.isNull(iD30) ? null : dVarD0.V1(iD30));
            dVarD0.close();
            return telemetryEvent;
        } catch (Throwable th) {
            dVarD0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit delete$lambda$1(TelemetryEventDAO_Impl telemetryEventDAO_Impl, TelemetryEvent telemetryEvent, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        telemetryEventDAO_Impl.__deleteAdapterOfTelemetryEvent.handle(bVar, telemetryEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteEvents$lambda$11(String str, List list, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            Iterator it = list.iterator();
            int i = 1;
            while (it.hasNext()) {
                dVarD0.S0(i, (String) it.next());
                i++;
            }
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteOldestEvents$lambda$10(String str, int i, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.d(1, i);
            dVarD0.B0();
            return Unit.INSTANCE;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getAll$lambda$2(String str, j9.b bVar) {
        int i;
        String strV1;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            int iD = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME);
            int iD2 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_BROWSER);
            int iD3 = o.d(dVarD0, "event_id");
            int iD4 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID);
            int iD5 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE);
            int iD6 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID);
            int iD7 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY);
            int iD8 = o.d(dVarD0, "device_id");
            int iD9 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY);
            int iD10 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES);
            int iD11 = o.d(dVarD0, "event_end_time");
            int iD12 = o.d(dVarD0, "event_start_time");
            int iD13 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            int iD14 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL);
            int iD15 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID);
            int iD16 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_OS);
            int iD17 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME);
            int iD18 = o.d(dVarD0, "sdk_install_id");
            int iD19 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION);
            int iD20 = o.d(dVarD0, "swid");
            int iD21 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL);
            int iD22 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_TIMESTAMP);
            int iD23 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID);
            int iD24 = o.d(dVarD0, "eventCompleted");
            int iD25 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_REPORTING);
            int iD26 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            int iD27 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
            int iD28 = o.d(dVarD0, "scope");
            int iD29 = o.d(dVarD0, "tags");
            int iD30 = o.d(dVarD0, BiometricActivity.EXTRA_LANGUAGE);
            ArrayList arrayList = new ArrayList();
            while (dVarD0.B0()) {
                String strV2 = dVarD0.V1(iD);
                String strV3 = dVarD0.isNull(iD2) ? null : dVarD0.V1(iD2);
                String strV4 = dVarD0.V1(iD3);
                String strV5 = dVarD0.V1(iD4);
                String strV6 = dVarD0.isNull(iD5) ? null : dVarD0.V1(iD5);
                String strV7 = dVarD0.V1(iD6);
                String strV8 = dVarD0.isNull(iD7) ? null : dVarD0.V1(iD7);
                String strV9 = dVarD0.isNull(iD8) ? null : dVarD0.V1(iD8);
                String strV10 = dVarD0.isNull(iD9) ? null : dVarD0.V1(iD9);
                String strV11 = dVarD0.isNull(iD10) ? null : dVarD0.V1(iD10);
                String strV12 = dVarD0.isNull(iD11) ? null : dVarD0.V1(iD11);
                String strV13 = dVarD0.isNull(iD12) ? null : dVarD0.V1(iD12);
                String strV14 = dVarD0.isNull(iD13) ? null : dVarD0.V1(iD13);
                if (dVarD0.isNull(iD14)) {
                    i = iD;
                    strV1 = null;
                } else {
                    i = iD;
                    strV1 = dVarD0.V1(iD14);
                }
                String strV15 = dVarD0.isNull(iD15) ? null : dVarD0.V1(iD15);
                int i2 = iD15;
                int i3 = iD16;
                String strV16 = dVarD0.isNull(i3) ? null : dVarD0.V1(i3);
                iD16 = i3;
                int i4 = iD17;
                String strV17 = dVarD0.V1(i4);
                iD17 = i4;
                int i5 = iD18;
                String strV18 = dVarD0.isNull(i5) ? null : dVarD0.V1(i5);
                iD18 = i5;
                int i6 = iD19;
                String strV19 = dVarD0.isNull(i6) ? null : dVarD0.V1(i6);
                iD19 = i6;
                int i7 = iD20;
                String strV20 = dVarD0.isNull(i7) ? null : dVarD0.V1(i7);
                iD20 = i7;
                int i8 = iD21;
                String strV21 = dVarD0.isNull(i8) ? null : dVarD0.V1(i8);
                iD21 = i8;
                int i9 = iD22;
                String strV22 = dVarD0.isNull(i9) ? null : dVarD0.V1(i9);
                iD22 = i9;
                iD23 = iD23;
                String strV23 = dVarD0.isNull(iD23) ? null : dVarD0.V1(iD23);
                int i10 = iD24;
                int i11 = iD2;
                boolean z = ((int) dVarD0.getLong(i10)) != 0;
                int i12 = iD25;
                String strV24 = dVarD0.isNull(i12) ? null : dVarD0.V1(i12);
                int i13 = iD26;
                String strV25 = dVarD0.isNull(i13) ? null : dVarD0.V1(i13);
                int i14 = iD27;
                String strV26 = dVarD0.isNull(i14) ? null : dVarD0.V1(i14);
                iD27 = i14;
                int i15 = iD28;
                String strV27 = dVarD0.isNull(i15) ? null : dVarD0.V1(i15);
                iD28 = i15;
                int i16 = iD29;
                String strV28 = dVarD0.isNull(i16) ? null : dVarD0.V1(i16);
                iD29 = i16;
                int i17 = iD30;
                iD30 = i17;
                arrayList.add(new TelemetryEvent(strV2, strV3, strV4, strV5, strV6, strV7, strV8, strV9, strV10, strV11, strV12, strV13, strV14, strV1, strV15, strV16, strV17, strV18, strV19, strV20, strV21, strV22, strV23, z, strV24, strV25, strV26, strV27, strV28, dVarD0.isNull(i17) ? null : dVarD0.V1(i17)));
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
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getCompletedEventCount$lambda$5(String str, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            return dVarD0.B0() ? (int) dVarD0.getLong(0) : 0;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getCompletedEvents$lambda$4(String str, j9.b bVar) {
        int i;
        String strV1;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            int iD = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME);
            int iD2 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_BROWSER);
            int iD3 = o.d(dVarD0, "event_id");
            int iD4 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID);
            int iD5 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE);
            int iD6 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID);
            int iD7 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY);
            int iD8 = o.d(dVarD0, "device_id");
            int iD9 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY);
            int iD10 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES);
            int iD11 = o.d(dVarD0, "event_end_time");
            int iD12 = o.d(dVarD0, "event_start_time");
            int iD13 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            int iD14 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL);
            int iD15 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID);
            int iD16 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_OS);
            int iD17 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME);
            int iD18 = o.d(dVarD0, "sdk_install_id");
            int iD19 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION);
            int iD20 = o.d(dVarD0, "swid");
            int iD21 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL);
            int iD22 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_TIMESTAMP);
            int iD23 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID);
            int iD24 = o.d(dVarD0, "eventCompleted");
            int iD25 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_REPORTING);
            int iD26 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            int iD27 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
            int iD28 = o.d(dVarD0, "scope");
            int iD29 = o.d(dVarD0, "tags");
            int iD30 = o.d(dVarD0, BiometricActivity.EXTRA_LANGUAGE);
            ArrayList arrayList = new ArrayList();
            while (dVarD0.B0()) {
                String strV2 = dVarD0.V1(iD);
                String strV3 = dVarD0.isNull(iD2) ? null : dVarD0.V1(iD2);
                String strV4 = dVarD0.V1(iD3);
                String strV5 = dVarD0.V1(iD4);
                String strV6 = dVarD0.isNull(iD5) ? null : dVarD0.V1(iD5);
                String strV7 = dVarD0.V1(iD6);
                String strV8 = dVarD0.isNull(iD7) ? null : dVarD0.V1(iD7);
                String strV9 = dVarD0.isNull(iD8) ? null : dVarD0.V1(iD8);
                String strV10 = dVarD0.isNull(iD9) ? null : dVarD0.V1(iD9);
                String strV11 = dVarD0.isNull(iD10) ? null : dVarD0.V1(iD10);
                String strV12 = dVarD0.isNull(iD11) ? null : dVarD0.V1(iD11);
                String strV13 = dVarD0.isNull(iD12) ? null : dVarD0.V1(iD12);
                String strV14 = dVarD0.isNull(iD13) ? null : dVarD0.V1(iD13);
                if (dVarD0.isNull(iD14)) {
                    i = iD;
                    strV1 = null;
                } else {
                    i = iD;
                    strV1 = dVarD0.V1(iD14);
                }
                String strV15 = dVarD0.isNull(iD15) ? null : dVarD0.V1(iD15);
                int i2 = iD15;
                int i3 = iD16;
                String strV16 = dVarD0.isNull(i3) ? null : dVarD0.V1(i3);
                iD16 = i3;
                int i4 = iD17;
                String strV17 = dVarD0.V1(i4);
                iD17 = i4;
                int i5 = iD18;
                String strV18 = dVarD0.isNull(i5) ? null : dVarD0.V1(i5);
                iD18 = i5;
                int i6 = iD19;
                String strV19 = dVarD0.isNull(i6) ? null : dVarD0.V1(i6);
                iD19 = i6;
                int i7 = iD20;
                String strV20 = dVarD0.isNull(i7) ? null : dVarD0.V1(i7);
                iD20 = i7;
                int i8 = iD21;
                String strV21 = dVarD0.isNull(i8) ? null : dVarD0.V1(i8);
                iD21 = i8;
                int i9 = iD22;
                String strV22 = dVarD0.isNull(i9) ? null : dVarD0.V1(i9);
                iD22 = i9;
                iD23 = iD23;
                String strV23 = dVarD0.isNull(iD23) ? null : dVarD0.V1(iD23);
                int i10 = iD24;
                int i11 = iD2;
                boolean z = ((int) dVarD0.getLong(i10)) != 0;
                int i12 = iD25;
                String strV24 = dVarD0.isNull(i12) ? null : dVarD0.V1(i12);
                int i13 = iD26;
                String strV25 = dVarD0.isNull(i13) ? null : dVarD0.V1(i13);
                int i14 = iD27;
                String strV26 = dVarD0.isNull(i14) ? null : dVarD0.V1(i14);
                iD27 = i14;
                int i15 = iD28;
                String strV27 = dVarD0.isNull(i15) ? null : dVarD0.V1(i15);
                iD28 = i15;
                int i16 = iD29;
                String strV28 = dVarD0.isNull(i16) ? null : dVarD0.V1(i16);
                iD29 = i16;
                int i17 = iD30;
                iD30 = i17;
                arrayList.add(new TelemetryEvent(strV2, strV3, strV4, strV5, strV6, strV7, strV8, strV9, strV10, strV11, strV12, strV13, strV14, strV1, strV15, strV16, strV17, strV18, strV19, strV20, strV21, strV22, strV23, z, strV24, strV25, strV26, strV27, strV28, dVarD0.isNull(i17) ? null : dVarD0.V1(i17)));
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
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TelemetryEvent getEvent$lambda$8(String str, String str2, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            dVarD0.S0(1, str2);
            int iD = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME);
            int iD2 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_BROWSER);
            int iD3 = o.d(dVarD0, "event_id");
            int iD4 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID);
            int iD5 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE);
            int iD6 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID);
            int iD7 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY);
            int iD8 = o.d(dVarD0, "device_id");
            int iD9 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY);
            int iD10 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES);
            int iD11 = o.d(dVarD0, "event_end_time");
            int iD12 = o.d(dVarD0, "event_start_time");
            int iD13 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            int iD14 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL);
            int iD15 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID);
            int iD16 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_OS);
            int iD17 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME);
            int iD18 = o.d(dVarD0, "sdk_install_id");
            int iD19 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION);
            int iD20 = o.d(dVarD0, "swid");
            int iD21 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL);
            int iD22 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_TIMESTAMP);
            int iD23 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID);
            int iD24 = o.d(dVarD0, "eventCompleted");
            int iD25 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_REPORTING);
            int iD26 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            int iD27 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
            int iD28 = o.d(dVarD0, "scope");
            int iD29 = o.d(dVarD0, "tags");
            int iD30 = o.d(dVarD0, BiometricActivity.EXTRA_LANGUAGE);
            TelemetryEvent telemetryEvent = null;
            if (dVarD0.B0()) {
                telemetryEvent = new TelemetryEvent(dVarD0.V1(iD), dVarD0.isNull(iD2) ? null : dVarD0.V1(iD2), dVarD0.V1(iD3), dVarD0.V1(iD4), dVarD0.isNull(iD5) ? null : dVarD0.V1(iD5), dVarD0.V1(iD6), dVarD0.isNull(iD7) ? null : dVarD0.V1(iD7), dVarD0.isNull(iD8) ? null : dVarD0.V1(iD8), dVarD0.isNull(iD9) ? null : dVarD0.V1(iD9), dVarD0.isNull(iD10) ? null : dVarD0.V1(iD10), dVarD0.isNull(iD11) ? null : dVarD0.V1(iD11), dVarD0.isNull(iD12) ? null : dVarD0.V1(iD12), dVarD0.isNull(iD13) ? null : dVarD0.V1(iD13), dVarD0.isNull(iD14) ? null : dVarD0.V1(iD14), dVarD0.isNull(iD15) ? null : dVarD0.V1(iD15), dVarD0.isNull(iD16) ? null : dVarD0.V1(iD16), dVarD0.V1(iD17), dVarD0.isNull(iD18) ? null : dVarD0.V1(iD18), dVarD0.isNull(iD19) ? null : dVarD0.V1(iD19), dVarD0.isNull(iD20) ? null : dVarD0.V1(iD20), dVarD0.isNull(iD21) ? null : dVarD0.V1(iD21), dVarD0.isNull(iD22) ? null : dVarD0.V1(iD22), dVarD0.isNull(iD23) ? null : dVarD0.V1(iD23), ((int) dVarD0.getLong(iD24)) != 0, dVarD0.isNull(iD25) ? null : dVarD0.V1(iD25), dVarD0.isNull(iD26) ? null : dVarD0.V1(iD26), dVarD0.isNull(iD27) ? null : dVarD0.V1(iD27), dVarD0.isNull(iD28) ? null : dVarD0.V1(iD28), dVarD0.isNull(iD29) ? null : dVarD0.V1(iD29), dVarD0.isNull(iD30) ? null : dVarD0.V1(iD30));
            }
            return telemetryEvent;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getEventCount$lambda$6(String str, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            return dVarD0.B0() ? (int) dVarD0.getLong(0) : 0;
        } finally {
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getUnfinishedEvents$lambda$7(String str, j9.b bVar) {
        int i;
        String strV1;
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            int iD = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME);
            int iD2 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_BROWSER);
            int iD3 = o.d(dVarD0, "event_id");
            int iD4 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID);
            int iD5 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE);
            int iD6 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID);
            int iD7 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY);
            int iD8 = o.d(dVarD0, "device_id");
            int iD9 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY);
            int iD10 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES);
            int iD11 = o.d(dVarD0, "event_end_time");
            int iD12 = o.d(dVarD0, "event_start_time");
            int iD13 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            int iD14 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL);
            int iD15 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID);
            int iD16 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_OS);
            int iD17 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME);
            int iD18 = o.d(dVarD0, "sdk_install_id");
            int iD19 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION);
            int iD20 = o.d(dVarD0, "swid");
            int iD21 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL);
            int iD22 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_TIMESTAMP);
            int iD23 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID);
            int iD24 = o.d(dVarD0, "eventCompleted");
            int iD25 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_REPORTING);
            int iD26 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            int iD27 = o.d(dVarD0, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
            int iD28 = o.d(dVarD0, "scope");
            int iD29 = o.d(dVarD0, "tags");
            int iD30 = o.d(dVarD0, BiometricActivity.EXTRA_LANGUAGE);
            ArrayList arrayList = new ArrayList();
            while (dVarD0.B0()) {
                String strV2 = dVarD0.V1(iD);
                String strV3 = dVarD0.isNull(iD2) ? null : dVarD0.V1(iD2);
                String strV4 = dVarD0.V1(iD3);
                String strV5 = dVarD0.V1(iD4);
                String strV6 = dVarD0.isNull(iD5) ? null : dVarD0.V1(iD5);
                String strV7 = dVarD0.V1(iD6);
                String strV8 = dVarD0.isNull(iD7) ? null : dVarD0.V1(iD7);
                String strV9 = dVarD0.isNull(iD8) ? null : dVarD0.V1(iD8);
                String strV10 = dVarD0.isNull(iD9) ? null : dVarD0.V1(iD9);
                String strV11 = dVarD0.isNull(iD10) ? null : dVarD0.V1(iD10);
                String strV12 = dVarD0.isNull(iD11) ? null : dVarD0.V1(iD11);
                String strV13 = dVarD0.isNull(iD12) ? null : dVarD0.V1(iD12);
                String strV14 = dVarD0.isNull(iD13) ? null : dVarD0.V1(iD13);
                if (dVarD0.isNull(iD14)) {
                    i = iD;
                    strV1 = null;
                } else {
                    i = iD;
                    strV1 = dVarD0.V1(iD14);
                }
                String strV15 = dVarD0.isNull(iD15) ? null : dVarD0.V1(iD15);
                int i2 = iD15;
                int i3 = iD16;
                String strV16 = dVarD0.isNull(i3) ? null : dVarD0.V1(i3);
                iD16 = i3;
                int i4 = iD17;
                String strV17 = dVarD0.V1(i4);
                iD17 = i4;
                int i5 = iD18;
                String strV18 = dVarD0.isNull(i5) ? null : dVarD0.V1(i5);
                iD18 = i5;
                int i6 = iD19;
                String strV19 = dVarD0.isNull(i6) ? null : dVarD0.V1(i6);
                iD19 = i6;
                int i7 = iD20;
                String strV20 = dVarD0.isNull(i7) ? null : dVarD0.V1(i7);
                iD20 = i7;
                int i8 = iD21;
                String strV21 = dVarD0.isNull(i8) ? null : dVarD0.V1(i8);
                iD21 = i8;
                int i9 = iD22;
                String strV22 = dVarD0.isNull(i9) ? null : dVarD0.V1(i9);
                iD22 = i9;
                iD23 = iD23;
                String strV23 = dVarD0.isNull(iD23) ? null : dVarD0.V1(iD23);
                int i10 = iD24;
                int i11 = iD2;
                boolean z = ((int) dVarD0.getLong(i10)) != 0;
                int i12 = iD25;
                String strV24 = dVarD0.isNull(i12) ? null : dVarD0.V1(i12);
                int i13 = iD26;
                String strV25 = dVarD0.isNull(i13) ? null : dVarD0.V1(i13);
                int i14 = iD27;
                String strV26 = dVarD0.isNull(i14) ? null : dVarD0.V1(i14);
                iD27 = i14;
                int i15 = iD28;
                String strV27 = dVarD0.isNull(i15) ? null : dVarD0.V1(i15);
                iD28 = i15;
                int i16 = iD29;
                String strV28 = dVarD0.isNull(i16) ? null : dVarD0.V1(i16);
                iD29 = i16;
                int i17 = iD30;
                iD30 = i17;
                arrayList.add(new TelemetryEvent(strV2, strV3, strV4, strV5, strV6, strV7, strV8, strV9, strV10, strV11, strV12, strV13, strV14, strV1, strV15, strV16, strV17, strV18, strV19, strV20, strV21, strV22, strV23, z, strV24, strV25, strV26, strV27, strV28, dVarD0.isNull(i17) ? null : dVarD0.V1(i17)));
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
            dVarD0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insert$lambda$0(TelemetryEventDAO_Impl telemetryEventDAO_Impl, TelemetryEvent telemetryEvent, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        telemetryEventDAO_Impl.__insertAdapterOfTelemetryEvent.insert(bVar, telemetryEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int observeEventCount$lambda$3(String str, j9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "_connection");
        j9.d dVarD0 = bVar.D0(str);
        try {
            return dVarD0.B0() ? (int) dVarD0.getLong(0) : 0;
        } finally {
            dVarD0.close();
        }
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    public Object conversationId(final String str, Continuation<? super TelemetryEvent> continuation) {
        final String str2 = "SELECT * FROM telemetryevent WHERE event_id LIKE ?";
        return f9.c.f(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.d
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.conversationId$lambda$9(str2, str, (j9.b) obj);
            }
        }, continuation);
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    public Object delete(final TelemetryEvent telemetryEvent, Continuation<? super Unit> continuation) {
        Object objF = f9.c.f(this.__db, false, true, new Function1() { // from class: com.disney.id.android.telemetry.persistence.h
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.delete$lambda$1(this.a, telemetryEvent, (j9.b) obj);
            }
        }, continuation);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : Unit.INSTANCE;
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    public Object deleteEvents(final List<String> list, Continuation<? super Unit> continuation) {
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM telemetryevent WHERE event_id IN (");
        s.a(sb, list.size());
        sb.append(")");
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Object objF = f9.c.f(this.__db, false, true, new Function1() { // from class: com.disney.id.android.telemetry.persistence.g
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.deleteEvents$lambda$11(string, list, (j9.b) obj);
            }
        }, continuation);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : Unit.INSTANCE;
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    public Object deleteOldestEvents(final int i, Continuation<? super Unit> continuation) {
        final String str = "DELETE FROM telemetryevent WHERE event_id IN (SELECT event_id FROM telemetryevent ORDER BY rowid ASC LIMIT ?)";
        Object objF = f9.c.f(this.__db, false, true, new Function1() { // from class: com.disney.id.android.telemetry.persistence.f
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.deleteOldestEvents$lambda$10(str, i, (j9.b) obj);
            }
        }, continuation);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : Unit.INSTANCE;
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    public Object getAll(Continuation<? super List<TelemetryEvent>> continuation) {
        final String str = "SELECT * FROM telemetryevent";
        return f9.c.f(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.b
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.getAll$lambda$2(str, (j9.b) obj);
            }
        }, continuation);
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    public Object getCompletedEventCount(Continuation<? super Integer> continuation) {
        final String str = "SELECT COUNT(*) FROM telemetryevent WHERE eventCompleted = 1";
        return f9.c.f(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.m
            public final Object invoke(Object obj) {
                return Integer.valueOf(TelemetryEventDAO_Impl.getCompletedEventCount$lambda$5(str, (j9.b) obj));
            }
        }, continuation);
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    public Object getCompletedEvents(Continuation<? super List<TelemetryEvent>> continuation) {
        final String str = "SELECT * FROM telemetryevent WHERE eventCompleted = 1";
        return f9.c.f(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.l
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.getCompletedEvents$lambda$4(str, (j9.b) obj);
            }
        }, continuation);
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    public Object getEvent(final String str, Continuation<? super TelemetryEvent> continuation) {
        final String str2 = "SELECT * FROM telemetryevent WHERE event_id LIKE ?";
        return f9.c.f(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.c
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.getEvent$lambda$8(str2, str, (j9.b) obj);
            }
        }, continuation);
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    public Object getEventCount(Continuation<? super Integer> continuation) {
        final String str = "SELECT COUNT(*) FROM telemetryevent";
        return f9.c.f(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.k
            public final Object invoke(Object obj) {
                return Integer.valueOf(TelemetryEventDAO_Impl.getEventCount$lambda$6(str, (j9.b) obj));
            }
        }, continuation);
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    public Object getUnfinishedEvents(Continuation<? super List<TelemetryEvent>> continuation) {
        final String str = "SELECT * FROM telemetryevent WHERE eventCompleted = 0";
        return f9.c.f(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.e
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.getUnfinishedEvents$lambda$7(str, (j9.b) obj);
            }
        }, continuation);
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    public Object insert(final TelemetryEvent telemetryEvent, Continuation<? super Unit> continuation) {
        Object objF = f9.c.f(this.__db, false, true, new Function1() { // from class: com.disney.id.android.telemetry.persistence.j
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.insert$lambda$0(this.a, telemetryEvent, (j9.b) obj);
            }
        }, continuation);
        return objF == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF : Unit.INSTANCE;
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    public ln0.i<Integer> observeEventCount() {
        final String str = "SELECT COUNT(*) FROM telemetryevent";
        return a9.k.a(this.__db, false, new String[]{"telemetryevent"}, new Function1() { // from class: com.disney.id.android.telemetry.persistence.i
            public final Object invoke(Object obj) {
                return Integer.valueOf(TelemetryEventDAO_Impl.observeEventCount$lambda$3(str, (j9.b) obj));
            }
        });
    }
}
