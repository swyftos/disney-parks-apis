package com.disney.wdpro.locationservices.location_regions.data.storage.common;

import android.database.sqlite.SQLiteDatabase;
import b9.b;
import com.couchbase.lite.internal.core.C4Constants;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import k9.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\n\" \u0010\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0001\u0010\u0002\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004\" \u0010\u0007\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0002\u0012\u0004\b\t\u0010\u0006\u001a\u0004\b\b\u0010\u0004¨\u0006\n"}, d2 = {"Lb9/b;", "MIGRATION_1_2", "Lb9/b;", "getMIGRATION_1_2", "()Lb9/b;", "getMIGRATION_1_2$annotations", "()V", "MIGRATION_2_3", "getMIGRATION_2_3", "getMIGRATION_2_3$annotations", "location-regions_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LocationRegionsDatabaseKt {
    private static final b MIGRATION_1_2 = new b() { // from class: com.disney.wdpro.locationservices.location_regions.data.storage.common.LocationRegionsDatabaseKt$MIGRATION_1_2$1
        public void migrate(c database) {
            Intrinsics.checkNotNullParameter(database, "database");
            if (database instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE region_table ADD COLUMN third_party_identifiers TEXT");
            } else {
                database.G0("ALTER TABLE region_table ADD COLUMN third_party_identifiers TEXT");
            }
        }
    };
    private static final b MIGRATION_2_3 = new b() { // from class: com.disney.wdpro.locationservices.location_regions.data.storage.common.LocationRegionsDatabaseKt$MIGRATION_2_3$1
        public void migrate(c database) {
            Intrinsics.checkNotNullParameter(database, "database");
            boolean z = database instanceof SQLiteDatabase;
            if (z) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE region_table ADD COLUMN monitoring_policy_precision TEXT");
            } else {
                database.G0("ALTER TABLE region_table ADD COLUMN monitoring_policy_precision TEXT");
            }
            if (z) {
                SQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE region_table ADD COLUMN custom_monitoring_policy TEXT");
            } else {
                database.G0("ALTER TABLE region_table ADD COLUMN custom_monitoring_policy TEXT");
            }
        }
    };

    public static final b getMIGRATION_1_2() {
        return MIGRATION_1_2;
    }

    public static /* synthetic */ void getMIGRATION_1_2$annotations() {
    }

    public static final b getMIGRATION_2_3() {
        return MIGRATION_2_3;
    }

    public static /* synthetic */ void getMIGRATION_2_3$annotations() {
    }
}
