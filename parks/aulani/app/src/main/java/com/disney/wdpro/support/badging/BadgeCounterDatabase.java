package com.disney.wdpro.support.badging;

import android.database.sqlite.SQLiteDatabase;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BadgeCounterDatabase.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/support/badging/BadgeCounterDatabase;", "Landroidx/room/RoomDatabase;", "()V", "badgeCounterDao", "Lcom/disney/wdpro/support/badging/BadgeCounterDao;", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class BadgeCounterDatabase extends RoomDatabase {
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
    public static final String NEW_MESSAGES = "NEW_MESSAGES";

    public abstract BadgeCounterDao badgeCounterDao();
}
