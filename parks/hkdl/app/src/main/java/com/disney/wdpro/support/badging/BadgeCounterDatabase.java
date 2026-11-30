package com.disney.wdpro.support.badging;

import android.database.sqlite.SQLiteDatabase;
import androidx.room.f0;
import b9.b;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import k9.c;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/support/badging/BadgeCounterDatabase;", "Landroidx/room/f0;", "<init>", "()V", "Lq70/b;", "e", "()Lq70/b;", "Companion", "b", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BadgeCounterDatabase extends f0 {
    public static final int $stable = 8;

    @JvmField
    public static final b MIGRATION_1_2 = new a();

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/support/badging/BadgeCounterDatabase$a", "Lb9/b;", "Lk9/c;", "database", "", "migrate", "(Lk9/c;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Instrumented
    public static final class a extends b {
        a() {
            super(1, 2);
        }

        public void migrate(c database) {
            Intrinsics.checkNotNullParameter(database, "database");
            if (database instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE badge_counter ADD COLUMN badgeMessageString TEXT");
            } else {
                database.G0("ALTER TABLE badge_counter ADD COLUMN badgeMessageString TEXT");
            }
        }
    }

    public abstract q70.b e();
}
