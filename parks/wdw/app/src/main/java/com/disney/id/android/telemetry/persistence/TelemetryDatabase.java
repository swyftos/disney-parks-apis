package com.disney.id.android.telemetry.persistence;

import android.database.sqlite.SQLiteDatabase;
import androidx.room.f0;
import com.couchbase.lite.internal.core.C4Constants;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b!\u0018\u0000 \u00072\u00020\u0001:\u0002\b\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase;", "Landroidx/room/f0;", "<init>", "()V", "Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO;", "telemetryDao", "()Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO;", "Companion", "Migration4To5DropAnon", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class TelemetryDatabase extends f0 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final i9.b MIGRATION_1_2 = new i9.b() { // from class: com.disney.id.android.telemetry.persistence.TelemetryDatabase$Companion$MIGRATION_1_2$1
        public void migrate(r9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            if (db instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "ALTER TABLE TelemetryEvent ADD COLUMN scope TEXT");
            } else {
                db.F0("ALTER TABLE TelemetryEvent ADD COLUMN scope TEXT");
            }
        }
    };

    @NotNull
    private static final i9.b MIGRATION_2_3 = new i9.b() { // from class: com.disney.id.android.telemetry.persistence.TelemetryDatabase$Companion$MIGRATION_2_3$1
        public void migrate(r9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            if (db instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "ALTER TABLE TelemetryEvent ADD COLUMN tags TEXT");
            } else {
                db.F0("ALTER TABLE TelemetryEvent ADD COLUMN tags TEXT");
            }
        }
    };

    @NotNull
    private static final i9.b MIGRATION_3_4 = new i9.b() { // from class: com.disney.id.android.telemetry.persistence.TelemetryDatabase$Companion$MIGRATION_3_4$1
        public void migrate(r9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            if (db instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "ALTER TABLE TelemetryEvent ADD COLUMN language TEXT");
            } else {
                db.F0("ALTER TABLE TelemetryEvent ADD COLUMN language TEXT");
            }
        }
    };

    @NotNull
    private static final i9.b MIGRATION_5_6 = new i9.b() { // from class: com.disney.id.android.telemetry.persistence.TelemetryDatabase$Companion$MIGRATION_5_6$1
        public void migrate(r9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            if (db instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "ALTER TABLE TelemetryEvent ADD COLUMN http_status TEXT");
            } else {
                db.F0("ALTER TABLE TelemetryEvent ADD COLUMN http_status TEXT");
            }
        }
    };

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Li9/b;", "MIGRATION_1_2", "Li9/b;", "getMIGRATION_1_2", "()Li9/b;", "MIGRATION_2_3", "getMIGRATION_2_3", "MIGRATION_3_4", "getMIGRATION_3_4", "MIGRATION_5_6", "getMIGRATION_5_6", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final i9.b getMIGRATION_1_2() {
            return TelemetryDatabase.MIGRATION_1_2;
        }

        @NotNull
        public final i9.b getMIGRATION_2_3() {
            return TelemetryDatabase.MIGRATION_2_3;
        }

        @NotNull
        public final i9.b getMIGRATION_3_4() {
            return TelemetryDatabase.MIGRATION_3_4;
        }

        @NotNull
        public final i9.b getMIGRATION_5_6() {
            return TelemetryDatabase.MIGRATION_5_6;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase$Migration4To5DropAnon;", "Li9/a;", "<init>", "()V", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Migration4To5DropAnon implements i9.a {
        public static final int $stable = 0;

        public void onPostMigrate(@NotNull q9.b bVar) {
            super.onPostMigrate(bVar);
        }

        public void onPostMigrate(@NotNull r9.c cVar) {
            super.onPostMigrate(cVar);
        }
    }

    @NotNull
    public abstract TelemetryEventDAO telemetryDao();
}
