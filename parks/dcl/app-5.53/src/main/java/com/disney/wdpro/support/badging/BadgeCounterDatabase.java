package com.disney.wdpro.support.badging;

import android.database.sqlite.SQLiteDatabase;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.couchbase.lite.internal.core.C4Constants;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BadgeCounterDatabase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/support/badging/BadgeCounterDatabase;", "Landroidx/room/RoomDatabase;", "()V", "badgeCounterDao", "Lcom/disney/wdpro/support/badging/BadgeCounterDao;", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class BadgeCounterDatabase extends RoomDatabase {

    @JvmField
    public static final Migration MIGRATION_1_2 = new Migration() { // from class: com.disney.wdpro.support.badging.BadgeCounterDatabase$Companion$MIGRATION_1_2$1
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            if (database instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE badge_counter ADD COLUMN badgeMessageString TEXT");
            } else {
                database.execSQL("ALTER TABLE badge_counter ADD COLUMN badgeMessageString TEXT");
            }
        }
    };

    public abstract BadgeCounterDao badgeCounterDao();
}
