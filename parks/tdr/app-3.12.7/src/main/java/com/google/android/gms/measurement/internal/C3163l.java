package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.disney.id.android.Guest;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.B5;
import com.google.android.gms.internal.measurement.C2791t1;
import com.google.android.gms.internal.measurement.C2798u1;
import com.google.android.gms.internal.measurement.C2826y1;
import com.google.android.gms.internal.measurement.n6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3163l extends AbstractC3113b4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f30114f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f30115g = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String[] f30116h = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String[] f30117i = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String[] f30118j = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String[] f30119k = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String[] f30120l = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String[] f30121m = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C3158k f30122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final X3 f30123e;

    C3163l(m4 m4Var) {
        super(m4Var);
        this.f30123e = new X3(this.f30193a.c());
        this.f30193a.z();
        this.f30122d = new C3158k(this, this.f30193a.f(), "google_app_measurement.db");
    }

    static final void H(ContentValues contentValues, String str, Object obj) {
        C2608m.f("value");
        C2608m.l(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put("value", (Double) obj);
        }
    }

    private final long I(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = P().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j10 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j10;
            } catch (SQLiteException e10) {
                this.f30193a.b().r().c("Database error", str, e10);
                throw e10;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    private final long K(String str, String[] strArr, long j10) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = P().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return j10;
                }
                long j11 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j11;
            } catch (SQLiteException e10) {
                this.f30193a.b().r().c("Database error", str, e10);
                throw e10;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v41, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v34, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v37, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void G(String str, long j10, long j11, k4 k4Var) throws Throwable {
        String str2;
        String string;
        String str3;
        String[] strArr;
        C2608m.l(k4Var);
        h();
        i();
        ?? r10 = 0;
        string = null;
        string = null;
        String string2 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseP = P();
                str2 = "";
                try {
                    if (TextUtils.isEmpty(null)) {
                        Cursor cursorRawQuery = sQLiteDatabaseP.rawQuery("select app_id, metadata_fingerprint from raw_events where " + (j11 != -1 ? "rowid <= ? and " : "") + "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;", j11 != -1 ? new String[]{String.valueOf(j11), String.valueOf(j10)} : new String[]{String.valueOf(j10)});
                        if (!cursorRawQuery.moveToFirst()) {
                            cursorRawQuery.close();
                            return;
                        }
                        string2 = cursorRawQuery.getString(0);
                        string = cursorRawQuery.getString(1);
                        cursorRawQuery.close();
                        str2 = cursorRawQuery;
                    } else {
                        Cursor cursorRawQuery2 = sQLiteDatabaseP.rawQuery("select metadata_fingerprint from raw_events where app_id = ?" + (j11 != -1 ? " and rowid <= ?" : "") + " order by rowid limit 1;", j11 != -1 ? new String[]{null, String.valueOf(j11)} : new String[]{null});
                        if (!cursorRawQuery2.moveToFirst()) {
                            cursorRawQuery2.close();
                            return;
                        } else {
                            string = cursorRawQuery2.getString(0);
                            cursorRawQuery2.close();
                            str2 = cursorRawQuery2;
                        }
                    }
                    ?? r16 = str2;
                    try {
                        Cursor cursorQuery = sQLiteDatabaseP.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{string2, string}, null, null, "rowid", "2");
                        try {
                            if (!cursorQuery.moveToFirst()) {
                                this.f30193a.b().r().b("Raw event metadata record is missing. appId", C3199s1.z(string2));
                                cursorQuery.close();
                                return;
                            }
                            try {
                                com.google.android.gms.internal.measurement.F1 f10 = (com.google.android.gms.internal.measurement.F1) ((com.google.android.gms.internal.measurement.E1) o4.C(com.google.android.gms.internal.measurement.F1.L1(), cursorQuery.getBlob(0))).s();
                                if (cursorQuery.moveToNext()) {
                                    this.f30193a.b().w().b("Get multiple raw event metadata records, expected one. appId", C3199s1.z(string2));
                                }
                                cursorQuery.close();
                                C2608m.l(f10);
                                k4Var.f30109a = f10;
                                if (j11 != -1) {
                                    str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                    strArr = new String[]{string2, string, String.valueOf(j11)};
                                } else {
                                    str3 = "app_id = ? and metadata_fingerprint = ?";
                                    strArr = new String[]{string2, string};
                                }
                                Cursor cursorQuery2 = sQLiteDatabaseP.query("raw_events", new String[]{"rowid", "name", "timestamp", Guest.DATA}, str3, strArr, null, null, "rowid", null);
                                try {
                                    if (!cursorQuery2.moveToFirst()) {
                                        this.f30193a.b().w().b("Raw event data disappeared while in transaction. appId", C3199s1.z(string2));
                                        cursorQuery2.close();
                                        return;
                                    }
                                    do {
                                        long j12 = cursorQuery2.getLong(0);
                                        try {
                                            C2791t1 c2791t1 = (C2791t1) o4.C(C2798u1.A(), cursorQuery2.getBlob(3));
                                            c2791t1.E(cursorQuery2.getString(1));
                                            c2791t1.L(cursorQuery2.getLong(2));
                                            if (!k4Var.a(j12, (C2798u1) c2791t1.s())) {
                                                cursorQuery2.close();
                                                return;
                                            }
                                        } catch (IOException e10) {
                                            this.f30193a.b().r().c("Data loss. Failed to merge raw event. appId", C3199s1.z(string2), e10);
                                        }
                                    } while (cursorQuery2.moveToNext());
                                    cursorQuery2.close();
                                    return;
                                } catch (SQLiteException e11) {
                                    e = e11;
                                    str2 = cursorQuery2;
                                } catch (Throwable th) {
                                    th = th;
                                    r10 = cursorQuery2;
                                    if (r10 != 0) {
                                        r10.close();
                                    }
                                    throw th;
                                }
                            } catch (IOException e12) {
                                this.f30193a.b().r().c("Data loss. Failed to merge raw event metadata. appId", C3199s1.z(string2), e12);
                                cursorQuery.close();
                                return;
                            }
                        } catch (SQLiteException e13) {
                            e = e13;
                            str2 = cursorQuery;
                        } catch (Throwable th2) {
                            th = th2;
                            r10 = cursorQuery;
                        }
                    } catch (SQLiteException e14) {
                        e = e14;
                        str2 = r16;
                    } catch (Throwable th3) {
                        th = th3;
                        r10 = r16;
                    }
                } catch (SQLiteException e15) {
                    e = e15;
                }
            } catch (Throwable th4) {
                th = th4;
                r10 = str2;
            }
        } catch (SQLiteException e16) {
            e = e16;
            str2 = 0;
        } catch (Throwable th5) {
            th = th5;
        }
        this.f30193a.b().r().c("Data loss. Error selecting raw event. appId", C3199s1.z(string2), e);
        if (str2 != 0) {
            str2.close();
        }
    }

    public final int J(String str, String str2) {
        C2608m.f(str);
        C2608m.f(str2);
        h();
        i();
        try {
            return P().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            this.f30193a.b().r().d("Error deleting conditional property", C3199s1.z(str), this.f30193a.D().f(str2), e10);
            return 0;
        }
    }

    @VisibleForTesting
    protected final long L(String str, String str2) {
        SQLiteException e10;
        long jK;
        C2608m.f(str);
        C2608m.f("first_open_count");
        h();
        i();
        SQLiteDatabase sQLiteDatabaseP = P();
        sQLiteDatabaseP.beginTransaction();
        try {
            try {
                jK = K("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
                if (jK == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseP.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        this.f30193a.b().r().c("Failed to insert column (got -1). appId", C3199s1.z(str), "first_open_count");
                        return -1L;
                    }
                    jK = 0;
                    this.f30193a.b().r().d("Error inserting column. appId", C3199s1.z(str), "first_open_count", e10);
                    return jK;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", Long.valueOf(1 + jK));
                    if (sQLiteDatabaseP.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                        this.f30193a.b().r().c("Failed to update column (got 0). appId", C3199s1.z(str), "first_open_count");
                        return -1L;
                    }
                    sQLiteDatabaseP.setTransactionSuccessful();
                    return jK;
                } catch (SQLiteException e11) {
                    e10 = e11;
                }
            } catch (SQLiteException e12) {
                e10 = e12;
                jK = 0;
            }
        } finally {
            sQLiteDatabaseP.endTransaction();
        }
    }

    public final long M() {
        return K("select max(bundle_end_timestamp) from queue", null, 0L);
    }

    public final long N() {
        return K("select max(timestamp) from raw_events", null, 0L);
    }

    public final long O(String str) {
        C2608m.f(str);
        return K("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    @VisibleForTesting
    final SQLiteDatabase P() {
        h();
        try {
            return this.f30122d.getWritableDatabase();
        } catch (SQLiteException e10) {
            this.f30193a.b().w().b("Error opening database", e10);
            throw e10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00dc  */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x00bf: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:192), block:B:38:0x00bf */
    public final Bundle Q(String str) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        h();
        i();
        Cursor cursor2 = null;
        try {
            try {
                cursorRawQuery = P().rawQuery("select parameters from default_event_params where app_id=?", new String[]{str});
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        this.f30193a.b().v().a("Default event parameters not found");
                        cursorRawQuery.close();
                        return null;
                    }
                    try {
                        C2798u1 c2798u1 = (C2798u1) ((C2791t1) o4.C(C2798u1.A(), cursorRawQuery.getBlob(0))).s();
                        this.f29868b.g0();
                        List<C2826y1> listE = c2798u1.E();
                        Bundle bundle = new Bundle();
                        for (C2826y1 c2826y1 : listE) {
                            String strC = c2826y1.C();
                            if (c2826y1.Q()) {
                                bundle.putDouble(strC, c2826y1.w());
                            } else if (c2826y1.U()) {
                                bundle.putFloat(strC, c2826y1.x());
                            } else if (c2826y1.X()) {
                                bundle.putString(strC, c2826y1.D());
                            } else if (c2826y1.V()) {
                                bundle.putLong(strC, c2826y1.z());
                            }
                        }
                        cursorRawQuery.close();
                        return bundle;
                    } catch (IOException e10) {
                        this.f30193a.b().r().c("Failed to retrieve default event parameters. appId", C3199s1.z(str), e10);
                        cursorRawQuery.close();
                        return null;
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                    this.f30193a.b().r().b("Error selecting default event parameters", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            e = e12;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    public final C3195r2 R(String str) {
        String str2;
        Cursor cursorQuery;
        C2608m.f(str);
        h();
        i();
        Cursor cursor = null;
        try {
            cursorQuery = P().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    str2 = str;
                    try {
                        C3195r2 c3195r2 = new C3195r2(this.f29868b.c0(), str2);
                        c3195r2.h(cursorQuery.getString(0));
                        c3195r2.w(cursorQuery.getString(1));
                        c3195r2.F(cursorQuery.getString(2));
                        c3195r2.B(cursorQuery.getLong(3));
                        c3195r2.C(cursorQuery.getLong(4));
                        c3195r2.z(cursorQuery.getLong(5));
                        c3195r2.j(cursorQuery.getString(6));
                        c3195r2.i(cursorQuery.getString(7));
                        c3195r2.x(cursorQuery.getLong(8));
                        c3195r2.s(cursorQuery.getLong(9));
                        c3195r2.D(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                        c3195r2.r(cursorQuery.getLong(11));
                        c3195r2.p(cursorQuery.getLong(12));
                        c3195r2.o(cursorQuery.getLong(13));
                        c3195r2.m(cursorQuery.getLong(14));
                        c3195r2.l(cursorQuery.getLong(15));
                        c3195r2.u(cursorQuery.getLong(16));
                        c3195r2.k(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                        c3195r2.v(cursorQuery.getString(18));
                        c3195r2.n(cursorQuery.getLong(19));
                        c3195r2.q(cursorQuery.getLong(20));
                        c3195r2.y(cursorQuery.getString(21));
                        c3195r2.g(cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0);
                        c3195r2.f(cursorQuery.getString(24));
                        c3195r2.t(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                        if (!cursorQuery.isNull(26)) {
                            c3195r2.G(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                        }
                        n6.b();
                        if (this.f30193a.z().B(null, C3155j1.f29992A0)) {
                            c3195r2.H(cursorQuery.getString(28));
                        }
                        c3195r2.d();
                        if (cursorQuery.moveToNext()) {
                            this.f30193a.b().r().b("Got multiple records for app, expected one. appId", C3199s1.z(str2));
                        }
                        cursorQuery.close();
                        return c3195r2;
                    } catch (SQLiteException e10) {
                        e = e10;
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                    str2 = str;
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            e = e12;
            str2 = str;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
        }
        this.f30193a.b().r().c("Error querying app. appId", C3199s1.z(str2), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x012a  */
    public final C3120d S(String str, String str2) throws Throwable {
        String str3;
        Cursor cursorQuery;
        C2608m.f(str);
        C2608m.f(str2);
        h();
        i();
        Cursor cursor = null;
        try {
            cursorQuery = P().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str4 = string;
                    Object objY = Y(cursorQuery, 1);
                    boolean z10 = cursorQuery.getInt(2) != 0;
                    String string2 = cursorQuery.getString(3);
                    long j10 = cursorQuery.getLong(4);
                    o4 o4VarG0 = this.f29868b.g0();
                    byte[] blob = cursorQuery.getBlob(5);
                    Parcelable.Creator<C3212v> creator = C3212v.CREATOR;
                    C3212v c3212v = (C3212v) o4VarG0.z(blob, creator);
                    long j11 = cursorQuery.getLong(6);
                    C3212v c3212v2 = (C3212v) this.f29868b.g0().z(cursorQuery.getBlob(7), creator);
                    long j12 = cursorQuery.getLong(8);
                    long j13 = cursorQuery.getLong(9);
                    C3212v c3212v3 = (C3212v) this.f29868b.g0().z(cursorQuery.getBlob(10), creator);
                    str3 = str2;
                    try {
                        C3120d c3120d = new C3120d(str, str4, new p4(str3, j12, objY, str4), j11, z10, string2, c3212v, j10, c3212v2, j13, c3212v3);
                        if (cursorQuery.moveToNext()) {
                            this.f30193a.b().r().c("Got multiple records for conditional property, expected one", C3199s1.z(str), this.f30193a.D().f(str3));
                        }
                        cursorQuery.close();
                        return c3120d;
                    } catch (SQLiteException e10) {
                        e = e10;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e11) {
                e = e11;
                str3 = str2;
            }
        } catch (SQLiteException e12) {
            e = e12;
            str3 = str2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        this.f30193a.b().r().d("Error querying conditional property", C3199s1.z(str), this.f30193a.D().f(str3), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final C3153j T(long j10, String str, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        return U(j10, str, 1L, false, false, z12, false, z14);
    }

    public final C3153j U(long j10, String str, long j11, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        C2608m.f(str);
        h();
        i();
        String[] strArr = {str};
        C3153j c3153j = new C3153j();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseP = P();
                Cursor cursorQuery = sQLiteDatabaseP.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    this.f30193a.b().w().b("Not updating daily counts, app is not known. appId", C3199s1.z(str));
                    cursorQuery.close();
                    return c3153j;
                }
                if (cursorQuery.getLong(0) == j10) {
                    c3153j.f29986b = cursorQuery.getLong(1);
                    c3153j.f29985a = cursorQuery.getLong(2);
                    c3153j.f29987c = cursorQuery.getLong(3);
                    c3153j.f29988d = cursorQuery.getLong(4);
                    c3153j.f29989e = cursorQuery.getLong(5);
                }
                if (z10) {
                    c3153j.f29986b += j11;
                }
                if (z11) {
                    c3153j.f29985a += j11;
                }
                if (z12) {
                    c3153j.f29987c += j11;
                }
                if (z13) {
                    c3153j.f29988d += j11;
                }
                if (z14) {
                    c3153j.f29989e += j11;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j10));
                contentValues.put("daily_public_events_count", Long.valueOf(c3153j.f29985a));
                contentValues.put("daily_events_count", Long.valueOf(c3153j.f29986b));
                contentValues.put("daily_conversions_count", Long.valueOf(c3153j.f29987c));
                contentValues.put("daily_error_events_count", Long.valueOf(c3153j.f29988d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(c3153j.f29989e));
                sQLiteDatabaseP.update("apps", contentValues, "app_id=?", strArr);
                cursorQuery.close();
                return c3153j;
            } catch (SQLiteException e10) {
                this.f30193a.b().r().c("Error updating daily counts. appId", C3199s1.z(str), e10);
                if (0 != 0) {
                    cursor.close();
                }
                return c3153j;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            cursor.close();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0133  */
    /* JADX WARN: Multi-variable type inference failed */
    public final r V(String str, String str2) {
        Cursor cursorQuery;
        Boolean boolValueOf;
        C2608m.f(str);
        C2608m.f(str2);
        h();
        i();
        SQLiteCursor sQLiteCursor = 0;
        try {
            try {
                cursorQuery = P().query("events", (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j10 = cursorQuery.getLong(0);
                    long j11 = cursorQuery.getLong(1);
                    long j12 = cursorQuery.getLong(2);
                    long j13 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                    Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                    Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                    Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                    if (cursorQuery.isNull(7)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                    }
                    r rVar = new r(str, str2, j10, j11, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j12, j13, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                    if (cursorQuery.moveToNext()) {
                        this.f30193a.b().r().b("Got multiple records for event aggregates, expected one. appId", C3199s1.z(str));
                    }
                    cursorQuery.close();
                    return rVar;
                } catch (SQLiteException e10) {
                    e = e10;
                    this.f30193a.b().r().d("Error querying events. appId", C3199s1.z(str), this.f30193a.D().d(str2), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                sQLiteCursor = "current_bundle_count";
                if (sQLiteCursor != 0) {
                    sQLiteCursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (sQLiteCursor != 0) {
                sQLiteCursor.close();
            }
            throw th;
        }
    }

    public final r4 X(String str, String str2) {
        Throwable th;
        String str3;
        String str4;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        C2608m.f(str);
        C2608m.f(str2);
        h();
        i();
        Cursor cursor = null;
        try {
            cursorQuery = P().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j10 = cursorQuery.getLong(0);
                    Object objY = Y(cursorQuery, 1);
                    if (objY == null) {
                        cursorQuery.close();
                        return null;
                    }
                    str3 = str;
                    str4 = str2;
                    try {
                        r4 r4Var = new r4(str3, cursorQuery.getString(2), str4, j10, objY);
                        if (cursorQuery.moveToNext()) {
                            this.f30193a.b().r().b("Got multiple records for user property, expected one. appId", C3199s1.z(str3));
                        }
                        cursorQuery.close();
                        return r4Var;
                    } catch (SQLiteException e10) {
                        e = e10;
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                    str3 = str;
                    str4 = str2;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor == null) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
            sQLiteException = e;
        } catch (SQLiteException e12) {
            str3 = str;
            str4 = str2;
            sQLiteException = e12;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
        }
        this.f30193a.b().r().d("Error querying user property. appId", C3199s1.z(str3), this.f30193a.D().f(str4), sQLiteException);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    @VisibleForTesting
    final Object Y(Cursor cursor, int i10) {
        int type = cursor.getType(i10);
        if (type == 0) {
            this.f30193a.b().r().a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i10));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i10));
        }
        if (type == 3) {
            return cursor.getString(i10);
        }
        if (type != 4) {
            this.f30193a.b().r().b("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        this.f30193a.b().r().a("Loaded invalid blob type value, ignoring it");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public final String Z() throws Throwable {
        SQLiteException e10;
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseP = P();
        ?? r10 = 0;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseP.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        return null;
                    }
                    String string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                    return string;
                } catch (SQLiteException e11) {
                    e10 = e11;
                    this.f30193a.b().r().b("Database error getting next bundle app id", e10);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r10 = sQLiteDatabaseP;
                if (r10 != 0) {
                    r10.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            e10 = e12;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r10 != 0) {
                r10.close();
            }
            throw th;
        }
    }

    public final List a0(String str, String str2, String str3) {
        C2608m.f(str);
        h();
        i();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb2 = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb2.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb2.append(" and name glob ?");
        }
        return b0(sb2.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final List b0(String str, String[] strArr) {
        h();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                this.f30193a.z();
                cursorQuery = P().query("conditional_properties", new String[]{"app_id", "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                do {
                    int size = arrayList.size();
                    this.f30193a.z();
                    if (size >= 1000) {
                        C3190q1 c3190q1R = this.f30193a.b().r();
                        this.f30193a.z();
                        c3190q1R.b("Read more than the max allowed conditional properties, ignoring extra", 1000);
                        break;
                    }
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    Object objY = Y(cursorQuery, 3);
                    boolean z10 = cursorQuery.getInt(4) != 0;
                    String string4 = cursorQuery.getString(5);
                    long j10 = cursorQuery.getLong(6);
                    o4 o4VarG0 = this.f29868b.g0();
                    byte[] blob = cursorQuery.getBlob(7);
                    Parcelable.Creator<C3212v> creator = C3212v.CREATOR;
                    C3212v c3212v = (C3212v) o4VarG0.z(blob, creator);
                    arrayList.add(new C3120d(string, string2, new p4(string3, cursorQuery.getLong(10), objY, string2), cursorQuery.getLong(8), z10, string4, c3212v, j10, (C3212v) this.f29868b.g0().z(cursorQuery.getBlob(9), creator), cursorQuery.getLong(11), (C3212v) this.f29868b.g0().z(cursorQuery.getBlob(12), creator)));
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e10) {
                this.f30193a.b().r().b("Error querying conditional user property value", e10);
                List list = Collections.EMPTY_LIST;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return list;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public final List c0(String str) {
        String str2;
        C2608m.f(str);
        h();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                this.f30193a.z();
                cursorQuery = P().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                    while (true) {
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        if (string2 == null) {
                            string2 = "";
                        }
                        String str3 = string2;
                        long j10 = cursorQuery.getLong(2);
                        Object objY = Y(cursorQuery, 3);
                        if (objY == null) {
                            this.f30193a.b().r().b("Read invalid user property value, ignoring it. appId", C3199s1.z(str));
                            str2 = str;
                        } else {
                            str2 = str;
                            arrayList.add(new r4(str2, str3, string, j10, objY));
                        }
                        try {
                            if (!cursorQuery.moveToNext()) {
                                cursorQuery.close();
                                return arrayList;
                            }
                            str = str2;
                        } catch (SQLiteException e10) {
                            e = e10;
                        }
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                    str2 = str;
                }
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                cursorQuery.close();
                throw th;
            }
        } catch (SQLiteException e12) {
            e = e12;
            str2 = str;
        }
        this.f30193a.b().r().c("Error querying user properties. appId", C3199s1.z(str2), e);
        List list = Collections.EMPTY_LIST;
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0121  */
    public final List d0(String str, String str2, String str3) {
        String str4;
        C2608m.f(str);
        h();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                ArrayList arrayList2 = new ArrayList(3);
                String str5 = str;
                arrayList2.add(str5);
                StringBuilder sb2 = new StringBuilder("app_id=?");
                if (TextUtils.isEmpty(str2)) {
                    str4 = str2;
                } else {
                    str4 = str2;
                    try {
                        arrayList2.add(str4);
                        sb2.append(" and origin=?");
                    } catch (SQLiteException e10) {
                        e = e10;
                        this.f30193a.b().r().d("(2)Error querying user properties", C3199s1.z(str), str4, e);
                        List list = Collections.EMPTY_LIST;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return list;
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    arrayList2.add(str3 + "*");
                    sb2.append(" and name glob ?");
                }
                String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                String string = sb2.toString();
                this.f30193a.z();
                cursorQuery = P().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, string, strArr, null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (true) {
                    int size = arrayList.size();
                    this.f30193a.z();
                    if (size < 1000) {
                        String string2 = cursorQuery.getString(0);
                        long j10 = cursorQuery.getLong(1);
                        Object objY = Y(cursorQuery, 2);
                        String string3 = cursorQuery.getString(3);
                        if (objY == null) {
                            try {
                                this.f30193a.b().r().d("(2)Read invalid user property value, ignoring it", C3199s1.z(str5), string3, str3);
                            } catch (SQLiteException e11) {
                                e = e11;
                                str4 = string3;
                                this.f30193a.b().r().d("(2)Error querying user properties", C3199s1.z(str), str4, e);
                                List list2 = Collections.EMPTY_LIST;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                return list2;
                            }
                        } else {
                            arrayList.add(new r4(str5, string3, string2, j10, objY));
                        }
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        str5 = str;
                        str4 = string3;
                    } else {
                        C3190q1 c3190q1R = this.f30193a.b().r();
                        this.f30193a.z();
                        c3190q1R.b("Read more than the max allowed user properties, ignoring excess", 1000);
                        break;
                    }
                }
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e12) {
                e = e12;
                str4 = str2;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public final void e0() {
        i();
        P().beginTransaction();
    }

    public final void f0() {
        i();
        P().endTransaction();
    }

    @VisibleForTesting
    final void g0(List list) {
        h();
        i();
        C2608m.l(list);
        C2608m.n(list.size());
        if (u()) {
            String str = "(" + TextUtils.join(",", list) + ")";
            if (I("SELECT COUNT(1) FROM queue WHERE rowid IN " + str + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                this.f30193a.b().w().a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                P().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + str + " AND (retry_count IS NULL OR retry_count < 2147483647)");
            } catch (SQLiteException e10) {
                this.f30193a.b().r().b("Error incrementing retry count. error", e10);
            }
        }
    }

    final void h0() {
        h();
        i();
        if (u()) {
            long jA = this.f29868b.e0().f29637e.a();
            long jC = this.f30193a.c().c();
            long jAbs = Math.abs(jC - jA);
            this.f30193a.z();
            if (jAbs > ((Long) C3155j1.f30077z.a(null)).longValue()) {
                this.f29868b.e0().f29637e.b(jC);
                h();
                i();
                if (u()) {
                    SQLiteDatabase sQLiteDatabaseP = P();
                    String strValueOf = String.valueOf(this.f30193a.c().a());
                    this.f30193a.z();
                    int iDelete = sQLiteDatabaseP.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{strValueOf, String.valueOf(C3143h.i())});
                    if (iDelete > 0) {
                        this.f30193a.b().v().b("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3113b4
    protected final boolean l() {
        return false;
    }

    public final void m(String str, String str2) {
        C2608m.f(str);
        C2608m.f(str2);
        h();
        i();
        try {
            P().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            this.f30193a.b().r().d("Error deleting user property. appId", C3199s1.z(str), this.f30193a.D().f(str2), e10);
        }
    }

    final void n(String str, List list) throws Throwable {
        SQLiteDatabase sQLiteDatabase;
        boolean z10;
        C2608m.l(list);
        for (int i10 = 0; i10 < list.size(); i10++) {
            com.google.android.gms.internal.measurement.H0 h10 = (com.google.android.gms.internal.measurement.H0) ((com.google.android.gms.internal.measurement.I0) list.get(i10)).t();
            if (h10.v() != 0) {
                for (int i11 = 0; i11 < h10.v(); i11++) {
                    com.google.android.gms.internal.measurement.J0 j10 = (com.google.android.gms.internal.measurement.J0) h10.z(i11).t();
                    com.google.android.gms.internal.measurement.J0 j11 = (com.google.android.gms.internal.measurement.J0) j10.clone();
                    String strB = S4.o.b(j10.z());
                    if (strB != null) {
                        j11.w(strB);
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    int i12 = 0;
                    while (i12 < j10.v()) {
                        com.google.android.gms.internal.measurement.M0 m0Y = j10.y(i12);
                        com.google.android.gms.internal.measurement.J0 j12 = j10;
                        boolean z11 = z10;
                        String strA = S4.v.a(m0Y.A(), S4.p.f11120a, S4.p.f11121b);
                        if (strA != null) {
                            com.google.android.gms.internal.measurement.L0 l10 = (com.google.android.gms.internal.measurement.L0) m0Y.t();
                            l10.v(strA);
                            j11.x(i12, (com.google.android.gms.internal.measurement.M0) l10.s());
                            z10 = true;
                        } else {
                            z10 = z11;
                        }
                        i12++;
                        j10 = j12;
                    }
                    if (z10) {
                        h10.x(i11, j11);
                        list.set(i10, (com.google.android.gms.internal.measurement.I0) h10.s());
                    }
                }
            }
            if (h10.w() != 0) {
                for (int i13 = 0; i13 < h10.w(); i13++) {
                    com.google.android.gms.internal.measurement.T0 t0A = h10.A(i13);
                    String strA2 = S4.v.a(t0A.A(), S4.q.f11124a, S4.q.f11125b);
                    if (strA2 != null) {
                        com.google.android.gms.internal.measurement.S0 s10 = (com.google.android.gms.internal.measurement.S0) t0A.t();
                        s10.v(strA2);
                        h10.y(i13, s10);
                        list.set(i10, (com.google.android.gms.internal.measurement.I0) h10.s());
                    }
                }
            }
        }
        i();
        h();
        C2608m.f(str);
        C2608m.l(list);
        SQLiteDatabase sQLiteDatabaseP = P();
        sQLiteDatabaseP.beginTransaction();
        try {
            i();
            h();
            C2608m.f(str);
            SQLiteDatabase sQLiteDatabaseP2 = P();
            sQLiteDatabaseP2.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseP2.delete("event_filters", "app_id=?", new String[]{str});
            Iterator it = list.iterator();
            while (it.hasNext()) {
                com.google.android.gms.internal.measurement.I0 i14 = (com.google.android.gms.internal.measurement.I0) it.next();
                i();
                h();
                C2608m.f(str);
                C2608m.l(i14);
                if (i14.G()) {
                    int iW = i14.w();
                    Iterator it2 = i14.C().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!((com.google.android.gms.internal.measurement.K0) it2.next()).L()) {
                                this.f30193a.b().w().c("Event filter with no ID. Audience definition ignored. appId, audienceId", C3199s1.z(str), Integer.valueOf(iW));
                                break;
                            }
                        } else {
                            Iterator it3 = i14.D().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    Iterator it4 = i14.C().iterator();
                                    while (true) {
                                        com.google.android.gms.internal.measurement.I0 i15 = i14;
                                        String str2 = "app_id";
                                        try {
                                            if (!it4.hasNext()) {
                                                sQLiteDatabase = sQLiteDatabaseP;
                                                Iterator it5 = i15.D().iterator();
                                                while (true) {
                                                    if (it5.hasNext()) {
                                                        com.google.android.gms.internal.measurement.T0 t10 = (com.google.android.gms.internal.measurement.T0) it5.next();
                                                        i();
                                                        h();
                                                        C2608m.f(str);
                                                        C2608m.l(t10);
                                                        if (t10.A().isEmpty()) {
                                                            this.f30193a.b().w().d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", C3199s1.z(str), Integer.valueOf(iW), String.valueOf(t10.F() ? Integer.valueOf(t10.w()) : null));
                                                        } else {
                                                            byte[] bArrI = t10.i();
                                                            ContentValues contentValues = new ContentValues();
                                                            contentValues.put(str2, str);
                                                            String str3 = str2;
                                                            contentValues.put("audience_id", Integer.valueOf(iW));
                                                            contentValues.put("filter_id", t10.F() ? Integer.valueOf(t10.w()) : null);
                                                            Iterator it6 = it5;
                                                            contentValues.put("property_name", t10.A());
                                                            contentValues.put("session_scoped", t10.G() ? Boolean.valueOf(t10.E()) : null);
                                                            contentValues.put(Guest.DATA, bArrI);
                                                            try {
                                                                if (P().insertWithOnConflict("property_filters", null, contentValues, 5) == -1) {
                                                                    this.f30193a.b().r().b("Failed to insert property filter (got -1). appId", C3199s1.z(str));
                                                                } else {
                                                                    str2 = str3;
                                                                    it5 = it6;
                                                                }
                                                            } catch (SQLiteException e10) {
                                                                this.f30193a.b().r().c("Error storing property filter. appId", C3199s1.z(str), e10);
                                                            }
                                                        }
                                                    }
                                                    sQLiteDatabaseP = sQLiteDatabase;
                                                    break;
                                                }
                                            }
                                            com.google.android.gms.internal.measurement.K0 k10 = (com.google.android.gms.internal.measurement.K0) it4.next();
                                            i();
                                            h();
                                            C2608m.f(str);
                                            C2608m.l(k10);
                                            if (!k10.C().isEmpty()) {
                                                byte[] bArrI2 = k10.i();
                                                sQLiteDatabase = sQLiteDatabaseP;
                                                ContentValues contentValues2 = new ContentValues();
                                                contentValues2.put("app_id", str);
                                                contentValues2.put("audience_id", Integer.valueOf(iW));
                                                contentValues2.put("filter_id", k10.L() ? Integer.valueOf(k10.x()) : null);
                                                contentValues2.put("event_name", k10.C());
                                                contentValues2.put("session_scoped", k10.M() ? Boolean.valueOf(k10.I()) : null);
                                                contentValues2.put(Guest.DATA, bArrI2);
                                                try {
                                                    if (P().insertWithOnConflict("event_filters", null, contentValues2, 5) == -1) {
                                                        this.f30193a.b().r().b("Failed to insert event filter (got -1). appId", C3199s1.z(str));
                                                    }
                                                    i14 = i15;
                                                    sQLiteDatabaseP = sQLiteDatabase;
                                                } catch (SQLiteException e11) {
                                                    this.f30193a.b().r().c("Error storing event filter. appId", C3199s1.z(str), e11);
                                                    i();
                                                    h();
                                                    C2608m.f(str);
                                                    SQLiteDatabase sQLiteDatabaseP3 = P();
                                                    sQLiteDatabaseP3.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iW)});
                                                    sQLiteDatabaseP3.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iW)});
                                                    sQLiteDatabaseP = sQLiteDatabase;
                                                    break;
                                                }
                                            } else {
                                                this.f30193a.b().w().d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", C3199s1.z(str), Integer.valueOf(iW), String.valueOf(k10.L() ? Integer.valueOf(k10.x()) : null));
                                                sQLiteDatabase = sQLiteDatabaseP;
                                            }
                                            i();
                                            h();
                                            C2608m.f(str);
                                            SQLiteDatabase sQLiteDatabaseP4 = P();
                                            sQLiteDatabaseP4.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iW)});
                                            sQLiteDatabaseP4.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iW)});
                                            sQLiteDatabaseP = sQLiteDatabase;
                                            break;
                                            break;
                                        } catch (Throwable th) {
                                            th = th;
                                            sQLiteDatabase.endTransaction();
                                            throw th;
                                        }
                                    }
                                }
                                if (!((com.google.android.gms.internal.measurement.T0) it3.next()).F()) {
                                    this.f30193a.b().w().c("Property filter with no ID. Audience definition ignored. appId, audienceId", C3199s1.z(str), Integer.valueOf(iW));
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    this.f30193a.b().w().b("Audience with no ID. appId", C3199s1.z(str));
                }
            }
            sQLiteDatabase = sQLiteDatabaseP;
            ArrayList arrayList = new ArrayList();
            Iterator it7 = list.iterator();
            while (it7.hasNext()) {
                com.google.android.gms.internal.measurement.I0 i16 = (com.google.android.gms.internal.measurement.I0) it7.next();
                arrayList.add(i16.G() ? Integer.valueOf(i16.w()) : null);
            }
            C2608m.f(str);
            i();
            h();
            SQLiteDatabase sQLiteDatabaseP5 = P();
            try {
                long jI = I("select count(1) from audience_filter_values where app_id=?", new String[]{str});
                int iMax = Math.max(0, Math.min(2000, this.f30193a.z().o(str, C3155j1.f30003G)));
                if (jI > iMax) {
                    ArrayList arrayList2 = new ArrayList();
                    int i17 = 0;
                    while (true) {
                        if (i17 >= arrayList.size()) {
                            String strJoin = TextUtils.join(",", arrayList2);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
                            sb2.append("(" + strJoin + ")");
                            sb2.append(" order by rowid desc limit -1 offset ?)");
                            sQLiteDatabaseP5.delete("audience_filter_values", sb2.toString(), new String[]{str, Integer.toString(iMax)});
                            break;
                        }
                        Integer num = (Integer) arrayList.get(i17);
                        if (num == null) {
                            break;
                        }
                        arrayList2.add(Integer.toString(num.intValue()));
                        i17++;
                    }
                }
            } catch (SQLiteException e12) {
                this.f30193a.b().r().c("Database error querying filters. appId", C3199s1.z(str), e12);
            }
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabase = sQLiteDatabaseP;
        }
    }

    public final void o() {
        i();
        P().setTransactionSuccessful();
    }

    public final void p(C3195r2 c3195r2) {
        C2608m.l(c3195r2);
        h();
        i();
        String strD0 = c3195r2.d0();
        C2608m.l(strD0);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strD0);
        contentValues.put("app_instance_id", c3195r2.e0());
        contentValues.put("gmp_app_id", c3195r2.i0());
        contentValues.put("resettable_device_id_hash", c3195r2.a());
        contentValues.put("last_bundle_index", Long.valueOf(c3195r2.Y()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(c3195r2.Z()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(c3195r2.X()));
        contentValues.put("app_version", c3195r2.g0());
        contentValues.put("app_store", c3195r2.f0());
        contentValues.put("gmp_version", Long.valueOf(c3195r2.W()));
        contentValues.put("dev_cert_hash", Long.valueOf(c3195r2.T()));
        contentValues.put("measurement_enabled", Boolean.valueOf(c3195r2.J()));
        contentValues.put("day", Long.valueOf(c3195r2.S()));
        contentValues.put("daily_public_events_count", Long.valueOf(c3195r2.Q()));
        contentValues.put("daily_events_count", Long.valueOf(c3195r2.P()));
        contentValues.put("daily_conversions_count", Long.valueOf(c3195r2.N()));
        contentValues.put("config_fetched_time", Long.valueOf(c3195r2.M()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(c3195r2.V()));
        contentValues.put("app_version_int", Long.valueOf(c3195r2.L()));
        contentValues.put("firebase_instance_id", c3195r2.h0());
        contentValues.put("daily_error_events_count", Long.valueOf(c3195r2.O()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(c3195r2.R()));
        contentValues.put("health_monitor_sample", c3195r2.j0());
        c3195r2.A();
        contentValues.put("android_id", (Long) 0L);
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(c3195r2.I()));
        contentValues.put("admob_app_id", c3195r2.b0());
        contentValues.put("dynamite_version", Long.valueOf(c3195r2.U()));
        contentValues.put("session_stitching_token", c3195r2.b());
        List listC = c3195r2.c();
        if (listC != null) {
            if (listC.isEmpty()) {
                this.f30193a.b().w().b("Safelisted events should not be an empty list. appId", strD0);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", listC));
            }
        }
        B5.b();
        if (this.f30193a.z().B(null, C3155j1.f30062r0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        try {
            SQLiteDatabase sQLiteDatabaseP = P();
            if (sQLiteDatabaseP.update("apps", contentValues, "app_id = ?", new String[]{strD0}) == 0 && sQLiteDatabaseP.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                this.f30193a.b().r().b("Failed to insert/update app (got -1). appId", C3199s1.z(strD0));
            }
        } catch (SQLiteException e10) {
            this.f30193a.b().r().c("Error storing app. appId", C3199s1.z(strD0), e10);
        }
    }

    public final void q(r rVar) {
        C2608m.l(rVar);
        h();
        i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", rVar.f30231a);
        contentValues.put("name", rVar.f30232b);
        contentValues.put("lifetime_count", Long.valueOf(rVar.f30233c));
        contentValues.put("current_bundle_count", Long.valueOf(rVar.f30234d));
        contentValues.put("last_fire_timestamp", Long.valueOf(rVar.f30236f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(rVar.f30237g));
        contentValues.put("last_bundled_day", rVar.f30238h);
        contentValues.put("last_sampled_complex_event_id", rVar.f30239i);
        contentValues.put("last_sampling_rate", rVar.f30240j);
        contentValues.put("current_session_count", Long.valueOf(rVar.f30235e));
        Boolean bool = rVar.f30241k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (P().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                this.f30193a.b().r().b("Failed to insert/update event aggregates (got -1). appId", C3199s1.z(rVar.f30231a));
            }
        } catch (SQLiteException e10) {
            this.f30193a.b().r().c("Error storing event aggregates. appId", C3199s1.z(rVar.f30231a), e10);
        }
    }

    public final boolean r() {
        return I("select count(1) > 0 from raw_events", null) != 0;
    }

    public final boolean s() {
        return I("select count(1) > 0 from queue where has_realtime = 1", null) != 0;
    }

    public final boolean t() {
        return I("select count(1) > 0 from raw_events where realtime = 1", null) != 0;
    }

    @VisibleForTesting
    protected final boolean u() {
        Context contextF = this.f30193a.f();
        this.f30193a.z();
        return contextF.getDatabasePath("google_app_measurement.db").exists();
    }

    public final boolean v(String str, Long l10, long j10, C2798u1 c2798u1) {
        h();
        i();
        C2608m.l(c2798u1);
        C2608m.f(str);
        C2608m.l(l10);
        byte[] bArrI = c2798u1.i();
        this.f30193a.b().v().c("Saving complex main event, appId, data size", this.f30193a.D().d(str), Integer.valueOf(bArrI.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l10);
        contentValues.put("children_to_process", Long.valueOf(j10));
        contentValues.put("main_event", bArrI);
        try {
            if (P().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            this.f30193a.b().r().b("Failed to insert complex main event (got -1). appId", C3199s1.z(str));
            return false;
        } catch (SQLiteException e10) {
            this.f30193a.b().r().c("Error storing complex main event. appId", C3199s1.z(str), e10);
            return false;
        }
    }

    public final boolean w(C3120d c3120d) {
        C2608m.l(c3120d);
        h();
        i();
        String str = c3120d.f29892a;
        C2608m.l(str);
        if (X(str, c3120d.f29894c.f30213b) == null) {
            long jI = I("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            this.f30193a.z();
            if (jI >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", c3120d.f29893b);
        contentValues.put("name", c3120d.f29894c.f30213b);
        H(contentValues, "value", C2608m.l(c3120d.f29894c.zza()));
        contentValues.put("active", Boolean.valueOf(c3120d.f29896e));
        contentValues.put("trigger_event_name", c3120d.f29897f);
        contentValues.put("trigger_timeout", Long.valueOf(c3120d.f29899h));
        contentValues.put("timed_out_event", this.f30193a.N().c0(c3120d.f29898g));
        contentValues.put("creation_timestamp", Long.valueOf(c3120d.f29895d));
        contentValues.put("triggered_event", this.f30193a.N().c0(c3120d.f29900i));
        contentValues.put("triggered_timestamp", Long.valueOf(c3120d.f29894c.f30214c));
        contentValues.put("time_to_live", Long.valueOf(c3120d.f29901j));
        contentValues.put("expired_event", this.f30193a.N().c0(c3120d.f29902k));
        try {
            if (P().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            this.f30193a.b().r().b("Failed to insert/update conditional user property (got -1)", C3199s1.z(str));
            return true;
        } catch (SQLiteException e10) {
            this.f30193a.b().r().c("Error storing conditional user property", C3199s1.z(str), e10);
            return true;
        }
    }

    public final boolean x(r4 r4Var) {
        C2608m.l(r4Var);
        h();
        i();
        if (X(r4Var.f30279a, r4Var.f30281c) == null) {
            if (t4.X(r4Var.f30281c)) {
                if (I("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{r4Var.f30279a}) >= this.f30193a.z().p(r4Var.f30279a, C3155j1.f30005H, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(r4Var.f30281c)) {
                long jI = I("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{r4Var.f30279a, r4Var.f30280b});
                this.f30193a.z();
                if (jI >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", r4Var.f30279a);
        contentValues.put("origin", r4Var.f30280b);
        contentValues.put("name", r4Var.f30281c);
        contentValues.put("set_timestamp", Long.valueOf(r4Var.f30282d));
        H(contentValues, "value", r4Var.f30283e);
        try {
            if (P().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            this.f30193a.b().r().b("Failed to insert/update user property (got -1). appId", C3199s1.z(r4Var.f30279a));
            return true;
        } catch (SQLiteException e10) {
            this.f30193a.b().r().c("Error storing user property. appId", C3199s1.z(r4Var.f30279a), e10);
            return true;
        }
    }
}
