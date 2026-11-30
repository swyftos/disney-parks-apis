package com.disney.commerce.hkdlcommercelib.repos.database;

import android.database.sqlite.SQLiteDatabase;
import androidx.room.f0;
import com.couchbase.lite.internal.core.C4Constants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000 \u00072\u00020\u0001:\u0004\u0007\b\t\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/repos/database/HKDLCommerceDatabase;", "Landroidx/room/f0;", "<init>", "()V", "Lcom/disney/commerce/hkdlcommercelib/repos/database/BasketDao;", "basketDao", "()Lcom/disney/commerce/hkdlcommercelib/repos/database/BasketDao;", "Companion", "HKDLAutoMigration", "QuantityMigration", "QuantityMigrationV2", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class HKDLCommerceDatabase extends f0 {
    public static final String DATABASE_NAME = "HKDLCommerceDatabase";
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/repos/database/HKDLCommerceDatabase$HKDLAutoMigration;", "Lb9/a;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class HKDLAutoMigration implements b9.a {
        public static final int $stable = 0;

        public /* bridge */ void onPostMigrate(j9.b bVar) {
            super.onPostMigrate(bVar);
        }

        public /* bridge */ void onPostMigrate(k9.c cVar) {
            super.onPostMigrate(cVar);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/repos/database/HKDLCommerceDatabase$QuantityMigration;", "Lb9/a;", "<init>", "()V", "Lk9/c;", "db", C4Constants.LogDomain.DEFAULT, "onPostMigrate", "(Lk9/c;)V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @Instrumented
    public static final class QuantityMigration implements b9.a {
        public static final int $stable = 0;

        public /* bridge */ void onPostMigrate(j9.b bVar) {
            super.onPostMigrate(bVar);
        }

        public void onPostMigrate(k9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            super.onPostMigrate(db);
            try {
                if (db instanceof SQLiteDatabase) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DELETE FROM BasketItemEntity");
                } else {
                    db.G0("DELETE FROM BasketItemEntity");
                }
            } catch (Exception e) {
                e.toString();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/repos/database/HKDLCommerceDatabase$QuantityMigrationV2;", "Lb9/a;", "<init>", "()V", "Lk9/c;", "db", C4Constants.LogDomain.DEFAULT, "onPostMigrate", "(Lk9/c;)V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @Instrumented
    public static final class QuantityMigrationV2 implements b9.a {
        public static final int $stable = 0;

        public /* bridge */ void onPostMigrate(j9.b bVar) {
            super.onPostMigrate(bVar);
        }

        public void onPostMigrate(k9.c db) {
            Intrinsics.checkNotNullParameter(db, "db");
            super.onPostMigrate(db);
            try {
                if (db instanceof SQLiteDatabase) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DELETE FROM BasketItemEntity");
                } else {
                    db.G0("DELETE FROM BasketItemEntity");
                }
                if (db instanceof SQLiteDatabase) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DELETE FROM item_option_entity");
                } else {
                    db.G0("DELETE FROM item_option_entity");
                }
                if (db instanceof SQLiteDatabase) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DELETE FROM item_option_group_entity");
                } else {
                    db.G0("DELETE FROM item_option_group_entity");
                }
            } catch (Exception e) {
                e.toString();
            }
        }
    }

    public abstract BasketDao basketDao();
}
