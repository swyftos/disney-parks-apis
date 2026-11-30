package com.disney.id.android.telemetry.persistence;

import android.database.sqlite.SQLiteDatabase;
import androidx.room.f0;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b!\u0018\u0000 \u00072\u00020\u0001:\u0002\b\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase;", "Landroidx/room/f0;", "<init>", "()V", "Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO;", "telemetryDao", "()Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO;", "Companion", "Migration4To5DropAnon", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class TelemetryDatabase extends f0 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final b9.b MIGRATION_1_2 = new b9.b() { // from class: com.disney.id.android.telemetry.persistence.TelemetryDatabase$Companion$MIGRATION_1_2$1
        public void migrate(k9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            if (db instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "ALTER TABLE TelemetryEvent ADD COLUMN scope TEXT");
            } else {
                db.G0("ALTER TABLE TelemetryEvent ADD COLUMN scope TEXT");
            }
        }
    };
    private static final b9.b MIGRATION_2_3 = new b9.b() { // from class: com.disney.id.android.telemetry.persistence.TelemetryDatabase$Companion$MIGRATION_2_3$1
        public void migrate(k9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            if (db instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "ALTER TABLE TelemetryEvent ADD COLUMN tags TEXT");
            } else {
                db.G0("ALTER TABLE TelemetryEvent ADD COLUMN tags TEXT");
            }
        }
    };
    private static final b9.b MIGRATION_3_4 = new b9.b() { // from class: com.disney.id.android.telemetry.persistence.TelemetryDatabase$Companion$MIGRATION_3_4$1
        public void migrate(k9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            if (db instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "ALTER TABLE TelemetryEvent ADD COLUMN language TEXT");
            } else {
                db.G0("ALTER TABLE TelemetryEvent ADD COLUMN language TEXT");
            }
        }
    };

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase$Companion;", "", "<init>", "()V", "Lb9/b;", "MIGRATION_1_2", "Lb9/b;", "getMIGRATION_1_2", "()Lb9/b;", "MIGRATION_2_3", "getMIGRATION_2_3", "MIGRATION_3_4", "getMIGRATION_3_4", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b9.b getMIGRATION_1_2() {
            return TelemetryDatabase.MIGRATION_1_2;
        }

        public final b9.b getMIGRATION_2_3() {
            return TelemetryDatabase.MIGRATION_2_3;
        }

        public final b9.b getMIGRATION_3_4() {
            return TelemetryDatabase.MIGRATION_3_4;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase$Migration4To5DropAnon;", "Lb9/a;", "<init>", "()V", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Migration4To5DropAnon implements b9.a {
        public static final int $stable = 0;

        public void onPostMigrate(j9.b bVar) {
            super.onPostMigrate(bVar);
        }

        public void onPostMigrate(k9.c cVar) {
            super.onPostMigrate(cVar);
        }
    }

    public abstract TelemetryEventDAO telemetryDao();
}
