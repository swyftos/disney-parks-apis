package com.disney.id.android.telemetry.persistence;

import androidx.room.m0;
import androidx.room.r;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.ui.BiometricActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import m9.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase_Impl;", "Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase;", "<init>", "()V", "Landroidx/room/m0;", "createOpenDelegate", "()Landroidx/room/m0;", "Landroidx/room/r;", "createInvalidationTracker", "()Landroidx/room/r;", C4Constants.LogDomain.DEFAULT, "clearAllTables", C4Constants.LogDomain.DEFAULT, "Lkotlin/reflect/KClass;", C4Constants.LogDomain.DEFAULT, "getRequiredTypeConverterClasses", "()Ljava/util/Map;", C4Constants.LogDomain.DEFAULT, "Li9/a;", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Li9/b;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO;", "telemetryDao", "()Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO;", "Lkotlin/Lazy;", "_telemetryEventDAO", "Lkotlin/Lazy;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class TelemetryDatabase_Impl extends TelemetryDatabase {
    public static final int $stable = 8;

    @NotNull
    private final Lazy<TelemetryEventDAO> _telemetryEventDAO = LazyKt.lazy(new Function0() { // from class: com.disney.id.android.telemetry.persistence.a
        public final Object invoke() {
            return TelemetryDatabase_Impl._telemetryEventDAO$lambda$0(this.a);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final TelemetryEventDAO_Impl _telemetryEventDAO$lambda$0(TelemetryDatabase_Impl telemetryDatabase_Impl) {
        return new TelemetryEventDAO_Impl(telemetryDatabase_Impl);
    }

    public void clearAllTables() {
        super.performClear(false, new String[]{"TelemetryEvent"});
    }

    @NotNull
    public List<i9.b> createAutoMigrations(@NotNull Map<KClass<? extends i9.a>, ? extends i9.a> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TelemetryDatabase_AutoMigration_4_5_Impl());
        return arrayList;
    }

    @NotNull
    protected r createInvalidationTracker() {
        return new r(this, new LinkedHashMap(), new LinkedHashMap(), new String[]{"TelemetryEvent"});
    }

    @NotNull
    public Set<KClass<? extends i9.a>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @NotNull
    protected Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(TelemetryEventDAO.class), TelemetryEventDAO_Impl.INSTANCE.getRequiredConverters());
        return linkedHashMap;
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryDatabase
    @NotNull
    public TelemetryEventDAO telemetryDao() {
        return (TelemetryEventDAO) this._telemetryEventDAO.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* JADX INFO: renamed from: createOpenDelegate, reason: merged with bridge method [inline-methods] */
    public m0 m115createOpenDelegate() {
        return new m0() { // from class: com.disney.id.android.telemetry.persistence.TelemetryDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super(6, "9d9e37a3c12bcc2e68d7d4e408c20c77", "4776b4211e77631ee59a0442f0457028");
            }

            public void createAllTables(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS `TelemetryEvent` (`action_name` TEXT NOT NULL, `browser` TEXT, `event_id` TEXT NOT NULL, `client_id` TEXT NOT NULL, `connection_type` TEXT, `conversation_id` TEXT NOT NULL, `detected_country` TEXT, `device_id` TEXT, `error_category` TEXT, `error_codes` TEXT, `event_end_time` TEXT, `event_start_time` TEXT, `info` TEXT, `make_model` TEXT, `mobile_launch_id` TEXT, `os` TEXT, `process_time` TEXT NOT NULL, `sdk_install_id` TEXT, `sdk_version` TEXT, `swid` TEXT, `throttle_level` TEXT, `timestamp` TEXT, `transaction_id` TEXT, `eventCompleted` INTEGER NOT NULL, `reporting` TEXT, `context` TEXT, `source` TEXT, `scope` TEXT, `tags` TEXT, `language` TEXT, `http_status` TEXT, PRIMARY KEY(`event_id`))");
                q9.a.a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                q9.a.a(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '9d9e37a3c12bcc2e68d7d4e408c20c77')");
            }

            public void dropAllTables(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                q9.a.a(connection, "DROP TABLE IF EXISTS `TelemetryEvent`");
            }

            public void onCreate(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            public void onOpen(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                this.this$0.internalInitInvalidationTracker(connection);
            }

            public void onPostMigrate(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            public void onPreMigrate(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                m9.c.b(connection);
            }

            public m0.a onValidateSchema(q9.b connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME, new t.a(OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME, "TEXT", true, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_BROWSER, new t.a(OneIDTrackerEvent.EVENT_PARAM_BROWSER, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("event_id", new t.a("event_id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID, new t.a(OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID, "TEXT", true, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE, new t.a(OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID, new t.a(OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID, "TEXT", true, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY, new t.a(OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("device_id", new t.a("device_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY, new t.a(OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES, new t.a(OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("event_end_time", new t.a("event_end_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("event_start_time", new t.a("event_start_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, new t.a(OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL, new t.a(OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID, new t.a(OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_OS, new t.a(OneIDTrackerEvent.EVENT_PARAM_OS, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME, new t.a(OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME, "TEXT", true, 0, (String) null, 1));
                linkedHashMap.put("sdk_install_id", new t.a("sdk_install_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION, new t.a(OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("swid", new t.a("swid", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL, new t.a(OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_TIMESTAMP, new t.a(OneIDTrackerEvent.EVENT_PARAM_TIMESTAMP, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID, new t.a(OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("eventCompleted", new t.a("eventCompleted", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_REPORTING, new t.a(OneIDTrackerEvent.EVENT_PARAM_REPORTING, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, new t.a(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, new t.a(OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("scope", new t.a("scope", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("tags", new t.a("tags", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(BiometricActivity.EXTRA_LANGUAGE, new t.a(BiometricActivity.EXTRA_LANGUAGE, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("http_status", new t.a("http_status", "TEXT", false, 0, (String) null, 1));
                t tVar = new t("TelemetryEvent", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
                t tVarA = t.e.a(connection, "TelemetryEvent");
                if (tVar.equals(tVarA)) {
                    return new m0.a(true, (String) null);
                }
                return new m0.a(false, "TelemetryEvent(com.disney.id.android.telemetry.TelemetryEvent).\n Expected:\n" + tVar + "\n Found:\n" + tVarA);
            }
        };
    }
}
