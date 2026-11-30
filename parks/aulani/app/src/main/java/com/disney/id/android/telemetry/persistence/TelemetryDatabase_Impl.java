package com.disney.id.android.telemetry.persistence;

import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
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

/* JADX INFO: compiled from: TelemetryDatabase_Impl.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\fH\u0016J\"\u0010\r\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u00100\u000eH\u0014J\u0016\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u000f0\u0012H\u0016J*\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00102\u001a\u0010\u0016\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u000f\u0012\u0004\u0012\u00020\u00130\u000eH\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase_Impl;", "Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase;", "<init>", "()V", "_telemetryEventDAO", "Lkotlin/Lazy;", "Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO;", "createOpenDelegate", "Landroidx/room/RoomOpenDelegate;", "createInvalidationTracker", "Landroidx/room/InvalidationTracker;", "clearAllTables", "", "getRequiredTypeConverterClasses", "", "Lkotlin/reflect/KClass;", "", "getRequiredAutoMigrationSpecClasses", "", "Landroidx/room/migration/AutoMigrationSpec;", "createAutoMigrations", "Landroidx/room/migration/Migration;", "autoMigrationSpecs", "telemetryDao", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class TelemetryDatabase_Impl extends TelemetryDatabase {
    public static final int $stable = 8;
    private final Lazy<TelemetryEventDAO> _telemetryEventDAO = LazyKt.lazy(new Function0() { // from class: com.disney.id.android.telemetry.persistence.TelemetryDatabase_Impl$$ExternalSyntheticLambda0
        public final Object invoke() {
            return TelemetryDatabase_Impl._telemetryEventDAO$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final TelemetryEventDAO_Impl _telemetryEventDAO$lambda$0(TelemetryDatabase_Impl telemetryDatabase_Impl) {
        return new TelemetryEventDAO_Impl(telemetryDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: createOpenDelegate, reason: merged with bridge method [inline-methods] */
    public RoomOpenDelegate m393createOpenDelegate() {
        return new RoomOpenDelegate() { // from class: com.disney.id.android.telemetry.persistence.TelemetryDatabase_Impl$createOpenDelegate$_openDelegate$1
            public void onCreate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            public void onPostMigrate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            {
                super(1, "e1a2447e4aaa0a17c2231d0672fc0c67", "9f799e0d1850f1f6fd2841444d428815");
            }

            public void createAllTables(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `TelemetryEvent` (`action_name` TEXT NOT NULL, `anon` INTEGER NOT NULL, `browser` TEXT, `event_id` TEXT NOT NULL, `client_id` TEXT NOT NULL, `connection_type` TEXT, `conversation_id` TEXT NOT NULL, `detected_country` TEXT, `device_id` TEXT, `error_category` TEXT, `error_codes` TEXT, `event_end_time` TEXT, `event_start_time` TEXT, `info` TEXT, `make_model` TEXT, `mobile_launch_id` TEXT, `os` TEXT, `process_time` TEXT NOT NULL, `sdk_install_id` TEXT, `sdk_version` TEXT, `swid` TEXT, `throttle_level` TEXT, `timestamp` TEXT, `transaction_id` TEXT, `eventCompleted` INTEGER NOT NULL, `reporting` TEXT, `context` TEXT, `source` TEXT, PRIMARY KEY(`event_id`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'e1a2447e4aaa0a17c2231d0672fc0c67')");
            }

            public void dropAllTables(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `TelemetryEvent`");
            }

            public void onOpen(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                this.this$0.internalInitInvalidationTracker(connection);
            }

            public void onPreMigrate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                DBUtil.dropFtsSyncTriggers(connection);
            }

            public RoomOpenDelegate.ValidationResult onValidateSchema(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME, new TableInfo.Column(OneIDTrackerEvent.EVENT_PARAM_ACTION_NAME, "TEXT", true, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_ANON, new TableInfo.Column(OneIDTrackerEvent.EVENT_PARAM_ANON, "INTEGER", true, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_BROWSER, new TableInfo.Column(OneIDTrackerEvent.EVENT_PARAM_BROWSER, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("event_id", new TableInfo.Column("event_id", "TEXT", true, 1, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID, new TableInfo.Column(OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID, "TEXT", true, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE, new TableInfo.Column(OneIDTrackerEvent.EVENT_PARAM_CONNECTION_TYPE, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID, new TableInfo.Column(OneIDTrackerEvent.EVENT_PARAM_CONVERSATION_ID, "TEXT", true, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY, new TableInfo.Column(OneIDTrackerEvent.EVENT_PARAM_DETECTED_COUNTRY, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("device_id", new TableInfo.Column("device_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY, new TableInfo.Column(OneIDTrackerEvent.EVENT_PARAM_ERROR_CATEGORY, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES, new TableInfo.Column(OneIDTrackerEvent.EVENT_PARAM_ERROR_CODES, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("event_end_time", new TableInfo.Column("event_end_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("event_start_time", new TableInfo.Column("event_start_time", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, new TableInfo.Column(OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL, new TableInfo.Column(OneIDTrackerEvent.EVENT_PARAM_MAKE_MODEL, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID, new TableInfo.Column(OneIDTrackerEvent.EVENT_PARAM_MOBILE_LAUNCH_ID, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_OS, new TableInfo.Column(OneIDTrackerEvent.EVENT_PARAM_OS, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME, new TableInfo.Column(OneIDTrackerEvent.EVENT_PARAM_PROCESS_TIME, "TEXT", true, 0, (String) null, 1));
                linkedHashMap.put("sdk_install_id", new TableInfo.Column("sdk_install_id", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION, new TableInfo.Column(OneIDTrackerEvent.EVENT_PARAM_SDK_VERSION, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("swid", new TableInfo.Column("swid", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL, new TableInfo.Column(OneIDTrackerEvent.EVENT_PARAM_THROTTLE_LEVEL, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("timestamp", new TableInfo.Column("timestamp", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID, new TableInfo.Column(OneIDTrackerEvent.EVENT_PARAM_TRANSACTION_ID, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("eventCompleted", new TableInfo.Column("eventCompleted", "INTEGER", true, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_REPORTING, new TableInfo.Column(OneIDTrackerEvent.EVENT_PARAM_REPORTING, "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put("context", new TableInfo.Column("context", "TEXT", false, 0, (String) null, 1));
                linkedHashMap.put(OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, new TableInfo.Column(OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo = new TableInfo("TelemetryEvent", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfo2 = TableInfo.Companion.read(connection, "TelemetryEvent");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenDelegate.ValidationResult(false, "TelemetryEvent(com.disney.id.android.telemetry.TelemetryEvent).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                return new RoomOpenDelegate.ValidationResult(true, (String) null);
            }
        };
    }

    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new LinkedHashMap(), new LinkedHashMap(), new String[]{"TelemetryEvent"});
    }

    public void clearAllTables() {
        super.performClear(false, new String[]{"TelemetryEvent"});
    }

    protected Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(TelemetryEventDAO.class), TelemetryEventDAO_Impl.INSTANCE.getRequiredConverters());
        return linkedHashMap;
    }

    public Set<KClass<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    public List<Migration> createAutoMigrations(Map<KClass<? extends AutoMigrationSpec>, ? extends AutoMigrationSpec> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @Override // com.disney.id.android.telemetry.persistence.TelemetryDatabase
    public TelemetryEventDAO telemetryDao() {
        return (TelemetryEventDAO) this._telemetryEventDAO.getValue();
    }
}
