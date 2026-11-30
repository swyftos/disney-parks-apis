package com.disney.id.android.telemetry.persistence;

import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.telemetry.TelemetryEvent;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import java.util.ArrayList;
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

/* JADX INFO: compiled from: TelemetryEventDAO_Impl.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0001\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H\u0096@¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H\u0096@¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H\u0096@¢\u0006\u0002\u0010\u0012J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO_Impl;", "Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO;", "__db", "Landroidx/room/RoomDatabase;", "<init>", "(Landroidx/room/RoomDatabase;)V", "__insertAdapterOfTelemetryEvent", "Landroidx/room/EntityInsertAdapter;", "Lcom/disney/id/android/telemetry/TelemetryEvent;", "__deleteAdapterOfTelemetryEvent", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "insert", "", "event", "(Lcom/disney/id/android/telemetry/TelemetryEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "getAll", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCompletedEvents", "getUnfinishedEvents", "getEvent", LightboxActivity.EVENT_ID_EXTRA, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "conversationId", "fromEventWithId", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class TelemetryEventDAO_Impl implements TelemetryEventDAO {
    private final RoomDatabase __db;
    private final EntityDeleteOrUpdateAdapter<TelemetryEvent> __deleteAdapterOfTelemetryEvent;
    private final EntityInsertAdapter<TelemetryEvent> __insertAdapterOfTelemetryEvent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public TelemetryEventDAO_Impl(RoomDatabase roomDatabase) {
        Intrinsics.checkNotNullParameter(roomDatabase, "__db");
        this.__db = roomDatabase;
        this.__insertAdapterOfTelemetryEvent = new EntityInsertAdapter<TelemetryEvent>() { // from class: com.disney.id.android.telemetry.persistence.TelemetryEventDAO_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `TelemetryEvent` (`action_name`,`anon`,`browser`,`event_id`,`client_id`,`connection_type`,`conversation_id`,`detected_country`,`device_id`,`error_category`,`error_codes`,`event_end_time`,`event_start_time`,`info`,`make_model`,`mobile_launch_id`,`os`,`process_time`,`sdk_install_id`,`sdk_version`,`swid`,`throttle_level`,`timestamp`,`transaction_id`,`eventCompleted`,`reporting`,`context`,`source`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(SQLiteStatement statement, TelemetryEvent entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.bindText(1, entity.getActionName());
                statement.bindLong(2, entity.getAnon() ? 1L : 0L);
                String browser = entity.getBrowser();
                if (browser == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindText(3, browser);
                }
                statement.bindText(4, entity.getEventId());
                statement.bindText(5, entity.getClientId());
                String connectionType = entity.getConnectionType();
                if (connectionType == null) {
                    statement.bindNull(6);
                } else {
                    statement.bindText(6, connectionType);
                }
                statement.bindText(7, entity.getConversationId());
                String detectedCountry = entity.getDetectedCountry();
                if (detectedCountry == null) {
                    statement.bindNull(8);
                } else {
                    statement.bindText(8, detectedCountry);
                }
                String deviceId = entity.getDeviceId();
                if (deviceId == null) {
                    statement.bindNull(9);
                } else {
                    statement.bindText(9, deviceId);
                }
                String errorCategory = entity.getErrorCategory();
                if (errorCategory == null) {
                    statement.bindNull(10);
                } else {
                    statement.bindText(10, errorCategory);
                }
                String errorCodes = entity.getErrorCodes();
                if (errorCodes == null) {
                    statement.bindNull(11);
                } else {
                    statement.bindText(11, errorCodes);
                }
                String eventEndTime = entity.getEventEndTime();
                if (eventEndTime == null) {
                    statement.bindNull(12);
                } else {
                    statement.bindText(12, eventEndTime);
                }
                String eventStartTime = entity.getEventStartTime();
                if (eventStartTime == null) {
                    statement.bindNull(13);
                } else {
                    statement.bindText(13, eventStartTime);
                }
                String info = entity.getInfo();
                if (info == null) {
                    statement.bindNull(14);
                } else {
                    statement.bindText(14, info);
                }
                String makeModel = entity.getMakeModel();
                if (makeModel == null) {
                    statement.bindNull(15);
                } else {
                    statement.bindText(15, makeModel);
                }
                String mobileLaunchId = entity.getMobileLaunchId();
                if (mobileLaunchId == null) {
                    statement.bindNull(16);
                } else {
                    statement.bindText(16, mobileLaunchId);
                }
                String os = entity.getOs();
                if (os == null) {
                    statement.bindNull(17);
                } else {
                    statement.bindText(17, os);
                }
                statement.bindText(18, entity.getProcessTime());
                String sdkInstallId = entity.getSdkInstallId();
                if (sdkInstallId == null) {
                    statement.bindNull(19);
                } else {
                    statement.bindText(19, sdkInstallId);
                }
                String sdkVersion = entity.getSdkVersion();
                if (sdkVersion == null) {
                    statement.bindNull(20);
                } else {
                    statement.bindText(20, sdkVersion);
                }
                String swid = entity.getSwid();
                if (swid == null) {
                    statement.bindNull(21);
                } else {
                    statement.bindText(21, swid);
                }
                String throttleLevel = entity.getThrottleLevel();
                if (throttleLevel == null) {
                    statement.bindNull(22);
                } else {
                    statement.bindText(22, throttleLevel);
                }
                String timestamp = entity.getTimestamp();
                if (timestamp == null) {
                    statement.bindNull(23);
                } else {
                    statement.bindText(23, timestamp);
                }
                String transactionId = entity.getTransactionId();
                if (transactionId == null) {
                    statement.bindNull(24);
                } else {
                    statement.bindText(24, transactionId);
                }
                statement.bindLong(25, entity.getEventCompleted() ? 1L : 0L);
                String reporting = entity.getReporting();
                if (reporting == null) {
                    statement.bindNull(26);
                } else {
                    statement.bindText(26, reporting);
                }
                String reportingContext = entity.getReportingContext();
                if (reportingContext == null) {
                    statement.bindNull(27);
                } else {
                    statement.bindText(27, reportingContext);
                }
                String reportingSource = entity.getReportingSource();
                if (reportingSource == null) {
                    statement.bindNull(28);
                } else {
                    statement.bindText(28, reportingSource);
                }
            }
        };
        this.__deleteAdapterOfTelemetryEvent = new EntityDeleteOrUpdateAdapter<TelemetryEvent>() { // from class: com.disney.id.android.telemetry.persistence.TelemetryEventDAO_Impl.2
            protected String createQuery() {
                return "DELETE FROM `TelemetryEvent` WHERE `event_id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(SQLiteStatement statement, TelemetryEvent entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.bindText(1, entity.getEventId());
            }
        };
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    public Object insert(final TelemetryEvent telemetryEvent, Continuation<? super Unit> continuation) {
        Object objPerformSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.disney.id.android.telemetry.persistence.TelemetryEventDAO_Impl$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.insert$lambda$0(this.f$0, telemetryEvent, (SQLiteConnection) obj);
            }
        }, continuation);
        return objPerformSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPerformSuspending : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insert$lambda$0(TelemetryEventDAO_Impl telemetryEventDAO_Impl, TelemetryEvent telemetryEvent, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        telemetryEventDAO_Impl.__insertAdapterOfTelemetryEvent.insert(sQLiteConnection, telemetryEvent);
        return Unit.INSTANCE;
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    public Object delete(final TelemetryEvent telemetryEvent, Continuation<? super Unit> continuation) {
        Object objPerformSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.disney.id.android.telemetry.persistence.TelemetryEventDAO_Impl$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.delete$lambda$1(this.f$0, telemetryEvent, (SQLiteConnection) obj);
            }
        }, continuation);
        return objPerformSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPerformSuspending : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit delete$lambda$1(TelemetryEventDAO_Impl telemetryEventDAO_Impl, TelemetryEvent telemetryEvent, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        telemetryEventDAO_Impl.__deleteAdapterOfTelemetryEvent.handle(sQLiteConnection, telemetryEvent);
        return Unit.INSTANCE;
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    public Object getAll(Continuation<? super List<TelemetryEvent>> continuation) {
        final String str = "SELECT * FROM telemetryevent";
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.TelemetryEventDAO_Impl$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.getAll$lambda$2(str, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getAll$lambda$2(String str, SQLiteConnection sQLiteConnection) {
        String text;
        int i;
        String text2;
        int i2;
        String text3;
        int i3;
        String text4;
        int i4;
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ANON);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_BROWSER);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "event_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_id");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "event_end_time");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "event_start_time");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_OS);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sdk_install_id");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "swid");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL);
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "eventCompleted");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_REPORTING);
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "context");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                int i5 = columnIndexOrThrow14;
                ArrayList arrayList2 = arrayList;
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2)) != 0;
                String text6 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                String text7 = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text8 = sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                String text10 = sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                String text11 = sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8);
                String text12 = sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                String text13 = sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10);
                String text14 = sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11);
                String text15 = sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12);
                String text16 = sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13);
                if (sQLiteStatementPrepare.isNull(i5)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    text = sQLiteStatementPrepare.getText(i5);
                    i = columnIndexOrThrow;
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow15)) {
                    i2 = columnIndexOrThrow15;
                    text2 = null;
                } else {
                    text2 = sQLiteStatementPrepare.getText(columnIndexOrThrow15);
                    i2 = columnIndexOrThrow15;
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow16)) {
                    i3 = columnIndexOrThrow17;
                    text3 = null;
                } else {
                    text3 = sQLiteStatementPrepare.getText(columnIndexOrThrow16);
                    i3 = columnIndexOrThrow17;
                }
                if (sQLiteStatementPrepare.isNull(i3)) {
                    i4 = columnIndexOrThrow18;
                    text4 = null;
                } else {
                    text4 = sQLiteStatementPrepare.getText(i3);
                    i4 = columnIndexOrThrow18;
                }
                String text17 = sQLiteStatementPrepare.getText(i4);
                int i6 = i4;
                int i7 = columnIndexOrThrow19;
                String text18 = sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7);
                columnIndexOrThrow19 = i7;
                int i8 = columnIndexOrThrow20;
                String text19 = sQLiteStatementPrepare.isNull(i8) ? null : sQLiteStatementPrepare.getText(i8);
                columnIndexOrThrow20 = i8;
                int i9 = columnIndexOrThrow21;
                String text20 = sQLiteStatementPrepare.isNull(i9) ? null : sQLiteStatementPrepare.getText(i9);
                columnIndexOrThrow21 = i9;
                int i10 = columnIndexOrThrow22;
                String text21 = sQLiteStatementPrepare.isNull(i10) ? null : sQLiteStatementPrepare.getText(i10);
                columnIndexOrThrow22 = i10;
                int i11 = columnIndexOrThrow23;
                String text22 = sQLiteStatementPrepare.isNull(i11) ? null : sQLiteStatementPrepare.getText(i11);
                columnIndexOrThrow23 = i11;
                columnIndexOrThrow24 = columnIndexOrThrow24;
                String text23 = sQLiteStatementPrepare.isNull(columnIndexOrThrow24) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow24);
                int i12 = columnIndexOrThrow25;
                int i13 = columnIndexOrThrow2;
                boolean z2 = ((int) sQLiteStatementPrepare.getLong(i12)) != 0;
                int i14 = columnIndexOrThrow26;
                int i15 = columnIndexOrThrow27;
                int i16 = columnIndexOrThrow28;
                columnIndexOrThrow28 = i16;
                arrayList2.add(new TelemetryEvent(text5, z, text6, text7, text8, text9, text10, text11, text12, text13, text14, text15, text16, text, text2, text3, text4, text17, text18, text19, text20, text21, text22, text23, z2, sQLiteStatementPrepare.isNull(i14) ? null : sQLiteStatementPrepare.getText(i14), sQLiteStatementPrepare.isNull(i15) ? null : sQLiteStatementPrepare.getText(i15), sQLiteStatementPrepare.isNull(i16) ? null : sQLiteStatementPrepare.getText(i16)));
                columnIndexOrThrow26 = i14;
                columnIndexOrThrow2 = i13;
                columnIndexOrThrow25 = i12;
                columnIndexOrThrow27 = i15;
                columnIndexOrThrow14 = i5;
                columnIndexOrThrow3 = columnIndexOrThrow3;
                arrayList = arrayList2;
                columnIndexOrThrow = i;
                columnIndexOrThrow15 = i2;
                columnIndexOrThrow16 = columnIndexOrThrow16;
                columnIndexOrThrow17 = i3;
                columnIndexOrThrow18 = i6;
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    public Object getCompletedEvents(Continuation<? super List<TelemetryEvent>> continuation) {
        final String str = "SELECT * FROM telemetryevent WHERE eventCompleted = 1";
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.TelemetryEventDAO_Impl$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.getCompletedEvents$lambda$3(str, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getCompletedEvents$lambda$3(String str, SQLiteConnection sQLiteConnection) {
        String text;
        int i;
        String text2;
        int i2;
        String text3;
        int i3;
        String text4;
        int i4;
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ANON);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_BROWSER);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "event_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_id");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "event_end_time");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "event_start_time");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_OS);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sdk_install_id");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "swid");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL);
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "eventCompleted");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_REPORTING);
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "context");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                int i5 = columnIndexOrThrow14;
                ArrayList arrayList2 = arrayList;
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2)) != 0;
                String text6 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                String text7 = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text8 = sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                String text10 = sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                String text11 = sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8);
                String text12 = sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                String text13 = sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10);
                String text14 = sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11);
                String text15 = sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12);
                String text16 = sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13);
                if (sQLiteStatementPrepare.isNull(i5)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    text = sQLiteStatementPrepare.getText(i5);
                    i = columnIndexOrThrow;
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow15)) {
                    i2 = columnIndexOrThrow15;
                    text2 = null;
                } else {
                    text2 = sQLiteStatementPrepare.getText(columnIndexOrThrow15);
                    i2 = columnIndexOrThrow15;
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow16)) {
                    i3 = columnIndexOrThrow17;
                    text3 = null;
                } else {
                    text3 = sQLiteStatementPrepare.getText(columnIndexOrThrow16);
                    i3 = columnIndexOrThrow17;
                }
                if (sQLiteStatementPrepare.isNull(i3)) {
                    i4 = columnIndexOrThrow18;
                    text4 = null;
                } else {
                    text4 = sQLiteStatementPrepare.getText(i3);
                    i4 = columnIndexOrThrow18;
                }
                String text17 = sQLiteStatementPrepare.getText(i4);
                int i6 = i4;
                int i7 = columnIndexOrThrow19;
                String text18 = sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7);
                columnIndexOrThrow19 = i7;
                int i8 = columnIndexOrThrow20;
                String text19 = sQLiteStatementPrepare.isNull(i8) ? null : sQLiteStatementPrepare.getText(i8);
                columnIndexOrThrow20 = i8;
                int i9 = columnIndexOrThrow21;
                String text20 = sQLiteStatementPrepare.isNull(i9) ? null : sQLiteStatementPrepare.getText(i9);
                columnIndexOrThrow21 = i9;
                int i10 = columnIndexOrThrow22;
                String text21 = sQLiteStatementPrepare.isNull(i10) ? null : sQLiteStatementPrepare.getText(i10);
                columnIndexOrThrow22 = i10;
                int i11 = columnIndexOrThrow23;
                String text22 = sQLiteStatementPrepare.isNull(i11) ? null : sQLiteStatementPrepare.getText(i11);
                columnIndexOrThrow23 = i11;
                columnIndexOrThrow24 = columnIndexOrThrow24;
                String text23 = sQLiteStatementPrepare.isNull(columnIndexOrThrow24) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow24);
                int i12 = columnIndexOrThrow25;
                int i13 = columnIndexOrThrow2;
                boolean z2 = ((int) sQLiteStatementPrepare.getLong(i12)) != 0;
                int i14 = columnIndexOrThrow26;
                int i15 = columnIndexOrThrow27;
                int i16 = columnIndexOrThrow28;
                columnIndexOrThrow28 = i16;
                arrayList2.add(new TelemetryEvent(text5, z, text6, text7, text8, text9, text10, text11, text12, text13, text14, text15, text16, text, text2, text3, text4, text17, text18, text19, text20, text21, text22, text23, z2, sQLiteStatementPrepare.isNull(i14) ? null : sQLiteStatementPrepare.getText(i14), sQLiteStatementPrepare.isNull(i15) ? null : sQLiteStatementPrepare.getText(i15), sQLiteStatementPrepare.isNull(i16) ? null : sQLiteStatementPrepare.getText(i16)));
                columnIndexOrThrow26 = i14;
                columnIndexOrThrow2 = i13;
                columnIndexOrThrow25 = i12;
                columnIndexOrThrow27 = i15;
                columnIndexOrThrow14 = i5;
                columnIndexOrThrow3 = columnIndexOrThrow3;
                arrayList = arrayList2;
                columnIndexOrThrow = i;
                columnIndexOrThrow15 = i2;
                columnIndexOrThrow16 = columnIndexOrThrow16;
                columnIndexOrThrow17 = i3;
                columnIndexOrThrow18 = i6;
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    public Object getUnfinishedEvents(Continuation<? super List<TelemetryEvent>> continuation) {
        final String str = "SELECT * FROM telemetryevent WHERE eventCompleted = 0";
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.TelemetryEventDAO_Impl$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.getUnfinishedEvents$lambda$4(str, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getUnfinishedEvents$lambda$4(String str, SQLiteConnection sQLiteConnection) {
        String text;
        int i;
        String text2;
        int i2;
        String text3;
        int i3;
        String text4;
        int i4;
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ANON);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_BROWSER);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "event_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_id");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "event_end_time");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "event_start_time");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_OS);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sdk_install_id");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "swid");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL);
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "eventCompleted");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_REPORTING);
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "context");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                int i5 = columnIndexOrThrow14;
                ArrayList arrayList2 = arrayList;
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2)) != 0;
                String text6 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                String text7 = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text8 = sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                String text10 = sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                String text11 = sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8);
                String text12 = sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                String text13 = sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10);
                String text14 = sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11);
                String text15 = sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12);
                String text16 = sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13);
                if (sQLiteStatementPrepare.isNull(i5)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    text = sQLiteStatementPrepare.getText(i5);
                    i = columnIndexOrThrow;
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow15)) {
                    i2 = columnIndexOrThrow15;
                    text2 = null;
                } else {
                    text2 = sQLiteStatementPrepare.getText(columnIndexOrThrow15);
                    i2 = columnIndexOrThrow15;
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow16)) {
                    i3 = columnIndexOrThrow17;
                    text3 = null;
                } else {
                    text3 = sQLiteStatementPrepare.getText(columnIndexOrThrow16);
                    i3 = columnIndexOrThrow17;
                }
                if (sQLiteStatementPrepare.isNull(i3)) {
                    i4 = columnIndexOrThrow18;
                    text4 = null;
                } else {
                    text4 = sQLiteStatementPrepare.getText(i3);
                    i4 = columnIndexOrThrow18;
                }
                String text17 = sQLiteStatementPrepare.getText(i4);
                int i6 = i4;
                int i7 = columnIndexOrThrow19;
                String text18 = sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7);
                columnIndexOrThrow19 = i7;
                int i8 = columnIndexOrThrow20;
                String text19 = sQLiteStatementPrepare.isNull(i8) ? null : sQLiteStatementPrepare.getText(i8);
                columnIndexOrThrow20 = i8;
                int i9 = columnIndexOrThrow21;
                String text20 = sQLiteStatementPrepare.isNull(i9) ? null : sQLiteStatementPrepare.getText(i9);
                columnIndexOrThrow21 = i9;
                int i10 = columnIndexOrThrow22;
                String text21 = sQLiteStatementPrepare.isNull(i10) ? null : sQLiteStatementPrepare.getText(i10);
                columnIndexOrThrow22 = i10;
                int i11 = columnIndexOrThrow23;
                String text22 = sQLiteStatementPrepare.isNull(i11) ? null : sQLiteStatementPrepare.getText(i11);
                columnIndexOrThrow23 = i11;
                columnIndexOrThrow24 = columnIndexOrThrow24;
                String text23 = sQLiteStatementPrepare.isNull(columnIndexOrThrow24) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow24);
                int i12 = columnIndexOrThrow25;
                int i13 = columnIndexOrThrow2;
                boolean z2 = ((int) sQLiteStatementPrepare.getLong(i12)) != 0;
                int i14 = columnIndexOrThrow26;
                int i15 = columnIndexOrThrow27;
                int i16 = columnIndexOrThrow28;
                columnIndexOrThrow28 = i16;
                arrayList2.add(new TelemetryEvent(text5, z, text6, text7, text8, text9, text10, text11, text12, text13, text14, text15, text16, text, text2, text3, text4, text17, text18, text19, text20, text21, text22, text23, z2, sQLiteStatementPrepare.isNull(i14) ? null : sQLiteStatementPrepare.getText(i14), sQLiteStatementPrepare.isNull(i15) ? null : sQLiteStatementPrepare.getText(i15), sQLiteStatementPrepare.isNull(i16) ? null : sQLiteStatementPrepare.getText(i16)));
                columnIndexOrThrow26 = i14;
                columnIndexOrThrow2 = i13;
                columnIndexOrThrow25 = i12;
                columnIndexOrThrow27 = i15;
                columnIndexOrThrow14 = i5;
                columnIndexOrThrow3 = columnIndexOrThrow3;
                arrayList = arrayList2;
                columnIndexOrThrow = i;
                columnIndexOrThrow15 = i2;
                columnIndexOrThrow16 = columnIndexOrThrow16;
                columnIndexOrThrow17 = i3;
                columnIndexOrThrow18 = i6;
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    public Object getEvent(final String str, Continuation<? super TelemetryEvent> continuation) {
        final String str2 = "SELECT * FROM telemetryevent WHERE event_id LIKE ?";
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.TelemetryEventDAO_Impl$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.getEvent$lambda$5(str2, str, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TelemetryEvent getEvent$lambda$5(String str, String str2, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            sQLiteStatementPrepare.bindText(1, str2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ANON);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_BROWSER);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "event_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_id");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "event_end_time");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "event_start_time");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_OS);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sdk_install_id");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "swid");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL);
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "eventCompleted");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_REPORTING);
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "context");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
            TelemetryEvent telemetryEvent = null;
            if (sQLiteStatementPrepare.step()) {
                telemetryEvent = new TelemetryEvent(sQLiteStatementPrepare.getText(columnIndexOrThrow), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2)) != 0, sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.getText(columnIndexOrThrow4), sQLiteStatementPrepare.getText(columnIndexOrThrow5), sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6), sQLiteStatementPrepare.getText(columnIndexOrThrow7), sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8), sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9), sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10), sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11), sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12), sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13), sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14), sQLiteStatementPrepare.isNull(columnIndexOrThrow15) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow15), sQLiteStatementPrepare.isNull(columnIndexOrThrow16) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow16), sQLiteStatementPrepare.isNull(columnIndexOrThrow17) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow17), sQLiteStatementPrepare.getText(columnIndexOrThrow18), sQLiteStatementPrepare.isNull(columnIndexOrThrow19) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow19), sQLiteStatementPrepare.isNull(columnIndexOrThrow20) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow20), sQLiteStatementPrepare.isNull(columnIndexOrThrow21) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow21), sQLiteStatementPrepare.isNull(columnIndexOrThrow22) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow22), sQLiteStatementPrepare.isNull(columnIndexOrThrow23) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow23), sQLiteStatementPrepare.isNull(columnIndexOrThrow24) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow24), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow25)) != 0, sQLiteStatementPrepare.isNull(columnIndexOrThrow26) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow26), sQLiteStatementPrepare.isNull(columnIndexOrThrow27) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow27), sQLiteStatementPrepare.isNull(columnIndexOrThrow28) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow28));
            }
            return telemetryEvent;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryEventDAO
    public Object conversationId(final String str, Continuation<? super TelemetryEvent> continuation) {
        final String str2 = "SELECT * FROM telemetryevent WHERE event_id LIKE ?";
        return DBUtil.performSuspending(this.__db, true, false, new Function1() { // from class: com.disney.id.android.telemetry.persistence.TelemetryEventDAO_Impl$$ExternalSyntheticLambda6
            public final Object invoke(Object obj) {
                return TelemetryEventDAO_Impl.conversationId$lambda$6(str2, str, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TelemetryEvent conversationId$lambda$6(String str, String str2, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            sQLiteStatementPrepare.bindText(1, str2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ANON);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_BROWSER);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "event_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_id");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "event_end_time");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "event_start_time");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_OS);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sdk_install_id");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "swid");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL);
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timestamp");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "eventCompleted");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_REPORTING);
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "context");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
            if (!sQLiteStatementPrepare.step()) {
                throw new IllegalStateException("The query result was empty, but expected a single row to return a NON-NULL object of type <com.disney.id.android.telemetry.TelemetryEvent>.".toString());
            }
            TelemetryEvent telemetryEvent = new TelemetryEvent(sQLiteStatementPrepare.getText(columnIndexOrThrow), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2)) != 0, sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.getText(columnIndexOrThrow4), sQLiteStatementPrepare.getText(columnIndexOrThrow5), sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6), sQLiteStatementPrepare.getText(columnIndexOrThrow7), sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8), sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9), sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10), sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11), sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12), sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13), sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14), sQLiteStatementPrepare.isNull(columnIndexOrThrow15) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow15), sQLiteStatementPrepare.isNull(columnIndexOrThrow16) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow16), sQLiteStatementPrepare.isNull(columnIndexOrThrow17) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow17), sQLiteStatementPrepare.getText(columnIndexOrThrow18), sQLiteStatementPrepare.isNull(columnIndexOrThrow19) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow19), sQLiteStatementPrepare.isNull(columnIndexOrThrow20) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow20), sQLiteStatementPrepare.isNull(columnIndexOrThrow21) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow21), sQLiteStatementPrepare.isNull(columnIndexOrThrow22) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow22), sQLiteStatementPrepare.isNull(columnIndexOrThrow23) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow23), sQLiteStatementPrepare.isNull(columnIndexOrThrow24) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow24), ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow25)) != 0, sQLiteStatementPrepare.isNull(columnIndexOrThrow26) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow26), sQLiteStatementPrepare.isNull(columnIndexOrThrow27) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow27), sQLiteStatementPrepare.isNull(columnIndexOrThrow28) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow28));
            sQLiteStatementPrepare.close();
            return telemetryEvent;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    /* JADX INFO: compiled from: TelemetryEventDAO_Impl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<KClass<?>> getRequiredConverters() {
            return CollectionsKt.emptyList();
        }
    }
}
