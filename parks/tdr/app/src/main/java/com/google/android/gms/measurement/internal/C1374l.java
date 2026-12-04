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
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.B5;
import com.google.android.gms.internal.measurement.C1002t1;
import com.google.android.gms.internal.measurement.C1009u1;
import com.google.android.gms.internal.measurement.C1037y1;
import com.google.android.gms.internal.measurement.n6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1374l extends AbstractC1324b4 {
    private static final String[] f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    private static final String[] g = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    private static final String[] h = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;"};
    private static final String[] i = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    private static final String[] j = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    private static final String[] k = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] l = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] m = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    private final C1369k d;
    private final X3 e;

    C1374l(m4 m4Var) {
        super(m4Var);
        this.e = new X3(this.a.c());
        this.a.z();
        this.d = new C1369k(this, this.a.f(), "google_app_measurement.db");
    }

    static final void H(ContentValues contentValues, String str, Object obj) {
        C0819m.f("value");
        C0819m.l(obj);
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
                long j2 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j2;
            } catch (SQLiteException e) {
                this.a.b().r().c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    private final long K(String str, String[] strArr, long j2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = P().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return j2;
                }
                long j3 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j3;
            } catch (SQLiteException e) {
                this.a.b().r().c("Database error", str, e);
                throw e;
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
    public final void G(String str, long j2, long j3, k4 k4Var) throws Throwable {
        String str2;
        String string;
        String str3;
        String[] strArr;
        C0819m.l(k4Var);
        h();
        i();
        ?? r3 = 0;
        string = null;
        string = null;
        String string2 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseP = P();
                str2 = "";
                try {
                    if (TextUtils.isEmpty(null)) {
                        Cursor cursorRawQuery = sQLiteDatabaseP.rawQuery("select app_id, metadata_fingerprint from raw_events where " + (j3 != -1 ? "rowid <= ? and " : "") + "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;", j3 != -1 ? new String[]{String.valueOf(j3), String.valueOf(j2)} : new String[]{String.valueOf(j2)});
                        if (!cursorRawQuery.moveToFirst()) {
                            cursorRawQuery.close();
                            return;
                        }
                        string2 = cursorRawQuery.getString(0);
                        string = cursorRawQuery.getString(1);
                        cursorRawQuery.close();
                        str2 = cursorRawQuery;
                    } else {
                        Cursor cursorRawQuery2 = sQLiteDatabaseP.rawQuery("select metadata_fingerprint from raw_events where app_id = ?" + (j3 != -1 ? " and rowid <= ?" : "") + " order by rowid limit 1;", j3 != -1 ? new String[]{null, String.valueOf(j3)} : new String[]{null});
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
                                this.a.b().r().b("Raw event metadata record is missing. appId", C1410s1.z(string2));
                                cursorQuery.close();
                                return;
                            }
                            try {
                                com.google.android.gms.internal.measurement.F1 f1 = (com.google.android.gms.internal.measurement.F1) ((com.google.android.gms.internal.measurement.E1) o4.C(com.google.android.gms.internal.measurement.F1.L1(), cursorQuery.getBlob(0))).s();
                                if (cursorQuery.moveToNext()) {
                                    this.a.b().w().b("Get multiple raw event metadata records, expected one. appId", C1410s1.z(string2));
                                }
                                cursorQuery.close();
                                C0819m.l(f1);
                                k4Var.a = f1;
                                if (j3 != -1) {
                                    str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                    strArr = new String[]{string2, string, String.valueOf(j3)};
                                } else {
                                    str3 = "app_id = ? and metadata_fingerprint = ?";
                                    strArr = new String[]{string2, string};
                                }
                                Cursor cursorQuery2 = sQLiteDatabaseP.query("raw_events", new String[]{"rowid", "name", "timestamp", "data"}, str3, strArr, null, null, "rowid", null);
                                try {
                                    if (!cursorQuery2.moveToFirst()) {
                                        this.a.b().w().b("Raw event data disappeared while in transaction. appId", C1410s1.z(string2));
                                        cursorQuery2.close();
                                        return;
                                    }
                                    do {
                                        long j4 = cursorQuery2.getLong(0);
                                        try {
                                            C1002t1 c1002t1 = (C1002t1) o4.C(C1009u1.A(), cursorQuery2.getBlob(3));
                                            c1002t1.D(cursorQuery2.getString(1));
                                            c1002t1.J(cursorQuery2.getLong(2));
                                            if (!k4Var.a(j4, (C1009u1) c1002t1.s())) {
                                                cursorQuery2.close();
                                                return;
                                            }
                                        } catch (IOException e) {
                                            this.a.b().r().c("Data loss. Failed to merge raw event. appId", C1410s1.z(string2), e);
                                        }
                                    } while (cursorQuery2.moveToNext());
                                    cursorQuery2.close();
                                    return;
                                } catch (SQLiteException e2) {
                                    e = e2;
                                    str2 = cursorQuery2;
                                } catch (Throwable th) {
                                    th = th;
                                    r3 = cursorQuery2;
                                    if (r3 != 0) {
                                        r3.close();
                                    }
                                    throw th;
                                }
                            } catch (IOException e3) {
                                this.a.b().r().c("Data loss. Failed to merge raw event metadata. appId", C1410s1.z(string2), e3);
                                cursorQuery.close();
                                return;
                            }
                        } catch (SQLiteException e4) {
                            e = e4;
                            str2 = cursorQuery;
                        } catch (Throwable th2) {
                            th = th2;
                            r3 = cursorQuery;
                        }
                    } catch (SQLiteException e9) {
                        e = e9;
                        str2 = r16;
                    } catch (Throwable th3) {
                        th = th3;
                        r3 = r16;
                    }
                } catch (SQLiteException e10) {
                    e = e10;
                }
            } catch (Throwable th4) {
                th = th4;
                r3 = str2;
            }
        } catch (SQLiteException e11) {
            e = e11;
            str2 = 0;
        } catch (Throwable th5) {
            th = th5;
        }
        this.a.b().r().c("Data loss. Error selecting raw event. appId", C1410s1.z(string2), e);
        if (str2 != 0) {
            str2.close();
        }
    }

    public final int J(String str, String str2) {
        C0819m.f(str);
        C0819m.f(str2);
        h();
        i();
        try {
            return P().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            this.a.b().r().d("Error deleting conditional property", C1410s1.z(str), this.a.D().f(str2), e);
            return 0;
        }
    }

    @VisibleForTesting
    protected final long L(String str, String str2) {
        SQLiteException e;
        long jK;
        C0819m.f(str);
        C0819m.f("first_open_count");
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
                        this.a.b().r().c("Failed to insert column (got -1). appId", C1410s1.z(str), "first_open_count");
                        return -1L;
                    }
                    jK = 0;
                    this.a.b().r().d("Error inserting column. appId", C1410s1.z(str), "first_open_count", e);
                    return jK;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", Long.valueOf(1 + jK));
                    if (sQLiteDatabaseP.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                        this.a.b().r().c("Failed to update column (got 0). appId", C1410s1.z(str), "first_open_count");
                        return -1L;
                    }
                    sQLiteDatabaseP.setTransactionSuccessful();
                    return jK;
                } catch (SQLiteException e2) {
                    e = e2;
                }
            } catch (SQLiteException e3) {
                e = e3;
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
        C0819m.f(str);
        return K("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    @VisibleForTesting
    final SQLiteDatabase P() {
        h();
        try {
            return this.d.getWritableDatabase();
        } catch (SQLiteException e) {
            this.a.b().w().b("Error opening database", e);
            throw e;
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
                        this.a.b().v().a("Default event parameters not found");
                        cursorRawQuery.close();
                        return null;
                    }
                    try {
                        C1009u1 c1009u1 = (C1009u1) ((C1002t1) o4.C(C1009u1.A(), cursorRawQuery.getBlob(0))).s();
                        this.b.g0();
                        List<C1037y1> listE = c1009u1.E();
                        Bundle bundle = new Bundle();
                        for (C1037y1 c1037y1 : listE) {
                            String strC = c1037y1.C();
                            if (c1037y1.S()) {
                                bundle.putDouble(strC, c1037y1.w());
                            } else if (c1037y1.U()) {
                                bundle.putFloat(strC, c1037y1.x());
                            } else if (c1037y1.X()) {
                                bundle.putString(strC, c1037y1.D());
                            } else if (c1037y1.V()) {
                                bundle.putLong(strC, c1037y1.z());
                            }
                        }
                        cursorRawQuery.close();
                        return bundle;
                    } catch (IOException e) {
                        this.a.b().r().c("Failed to retrieve default event parameters. appId", C1410s1.z(str), e);
                        cursorRawQuery.close();
                        return null;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    this.a.b().r().b("Error selecting default event parameters", e);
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
        } catch (SQLiteException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    public final C1406r2 R(String str) {
        String str2;
        Cursor cursorQuery;
        C0819m.f(str);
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
                        C1406r2 c1406r2 = new C1406r2(this.b.c0(), str2);
                        c1406r2.h(cursorQuery.getString(0));
                        c1406r2.w(cursorQuery.getString(1));
                        c1406r2.F(cursorQuery.getString(2));
                        c1406r2.B(cursorQuery.getLong(3));
                        c1406r2.C(cursorQuery.getLong(4));
                        c1406r2.z(cursorQuery.getLong(5));
                        c1406r2.j(cursorQuery.getString(6));
                        c1406r2.i(cursorQuery.getString(7));
                        c1406r2.x(cursorQuery.getLong(8));
                        c1406r2.s(cursorQuery.getLong(9));
                        c1406r2.D(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                        c1406r2.r(cursorQuery.getLong(11));
                        c1406r2.p(cursorQuery.getLong(12));
                        c1406r2.o(cursorQuery.getLong(13));
                        c1406r2.m(cursorQuery.getLong(14));
                        c1406r2.l(cursorQuery.getLong(15));
                        c1406r2.u(cursorQuery.getLong(16));
                        c1406r2.k(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                        c1406r2.v(cursorQuery.getString(18));
                        c1406r2.n(cursorQuery.getLong(19));
                        c1406r2.q(cursorQuery.getLong(20));
                        c1406r2.y(cursorQuery.getString(21));
                        c1406r2.g(cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0);
                        c1406r2.f(cursorQuery.getString(24));
                        c1406r2.t(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                        if (!cursorQuery.isNull(26)) {
                            c1406r2.G(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                        }
                        n6.b();
                        if (this.a.z().B(null, C1366j1.A0)) {
                            c1406r2.H(cursorQuery.getString(28));
                        }
                        c1406r2.d();
                        if (cursorQuery.moveToNext()) {
                            this.a.b().r().b("Got multiple records for app, expected one. appId", C1410s1.z(str2));
                        }
                        cursorQuery.close();
                        return c1406r2;
                    } catch (SQLiteException e) {
                        e = e;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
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
        } catch (SQLiteException e3) {
            e = e3;
            str2 = str;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
        }
        this.a.b().r().c("Error querying app. appId", C1410s1.z(str2), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x012a  */
    public final C1331d S(String str, String str2) throws Throwable {
        String str3;
        Cursor cursorQuery;
        C0819m.f(str);
        C0819m.f(str2);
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
                    boolean z = cursorQuery.getInt(2) != 0;
                    String string2 = cursorQuery.getString(3);
                    long j2 = cursorQuery.getLong(4);
                    o4 o4VarG0 = this.b.g0();
                    byte[] blob = cursorQuery.getBlob(5);
                    Parcelable.Creator<C1423v> creator = C1423v.CREATOR;
                    C1423v c1423v = (C1423v) o4VarG0.z(blob, creator);
                    long j3 = cursorQuery.getLong(6);
                    C1423v c1423v2 = (C1423v) this.b.g0().z(cursorQuery.getBlob(7), creator);
                    long j4 = cursorQuery.getLong(8);
                    long j9 = cursorQuery.getLong(9);
                    C1423v c1423v3 = (C1423v) this.b.g0().z(cursorQuery.getBlob(10), creator);
                    str3 = str2;
                    try {
                        C1331d c1331d = new C1331d(str, str4, new p4(str3, j4, objY, str4), j3, z, string2, c1423v, j2, c1423v2, j9, c1423v3);
                        if (cursorQuery.moveToNext()) {
                            this.a.b().r().c("Got multiple records for conditional property, expected one", C1410s1.z(str), this.a.D().f(str3));
                        }
                        cursorQuery.close();
                        return c1331d;
                    } catch (SQLiteException e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e2) {
                e = e2;
                str3 = str2;
            }
        } catch (SQLiteException e3) {
            e = e3;
            str3 = str2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        this.a.b().r().d("Error querying conditional property", C1410s1.z(str), this.a.D().f(str3), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final C1364j T(long j2, String str, boolean z, boolean z2, boolean z3, boolean z8, boolean z9) {
        return U(j2, str, 1L, false, false, z3, false, z9);
    }

    public final C1364j U(long j2, String str, long j3, boolean z, boolean z2, boolean z3, boolean z8, boolean z9) {
        C0819m.f(str);
        h();
        i();
        String[] strArr = {str};
        C1364j c1364j = new C1364j();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseP = P();
                Cursor cursorQuery = sQLiteDatabaseP.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    this.a.b().w().b("Not updating daily counts, app is not known. appId", C1410s1.z(str));
                    cursorQuery.close();
                    return c1364j;
                }
                if (cursorQuery.getLong(0) == j2) {
                    c1364j.b = cursorQuery.getLong(1);
                    c1364j.a = cursorQuery.getLong(2);
                    c1364j.c = cursorQuery.getLong(3);
                    c1364j.d = cursorQuery.getLong(4);
                    c1364j.e = cursorQuery.getLong(5);
                }
                if (z) {
                    c1364j.b += j3;
                }
                if (z2) {
                    c1364j.a += j3;
                }
                if (z3) {
                    c1364j.c += j3;
                }
                if (z8) {
                    c1364j.d += j3;
                }
                if (z9) {
                    c1364j.e += j3;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j2));
                contentValues.put("daily_public_events_count", Long.valueOf(c1364j.a));
                contentValues.put("daily_events_count", Long.valueOf(c1364j.b));
                contentValues.put("daily_conversions_count", Long.valueOf(c1364j.c));
                contentValues.put("daily_error_events_count", Long.valueOf(c1364j.d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(c1364j.e));
                sQLiteDatabaseP.update("apps", contentValues, "app_id=?", strArr);
                cursorQuery.close();
                return c1364j;
            } catch (SQLiteException e) {
                this.a.b().r().c("Error updating daily counts. appId", C1410s1.z(str), e);
                if (0 != 0) {
                    cursor.close();
                }
                return c1364j;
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
        C0819m.f(str);
        C0819m.f(str2);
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
                    long j2 = cursorQuery.getLong(0);
                    long j3 = cursorQuery.getLong(1);
                    long j4 = cursorQuery.getLong(2);
                    long j9 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                    Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                    Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                    Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                    if (cursorQuery.isNull(7)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                    }
                    r rVar = new r(str, str2, j2, j3, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j4, j9, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                    if (cursorQuery.moveToNext()) {
                        this.a.b().r().b("Got multiple records for event aggregates, expected one. appId", C1410s1.z(str));
                    }
                    cursorQuery.close();
                    return rVar;
                } catch (SQLiteException e) {
                    e = e;
                    this.a.b().r().d("Error querying events. appId", C1410s1.z(str), this.a.D().d(str2), e);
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
        } catch (SQLiteException e2) {
            e = e2;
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
        C0819m.f(str);
        C0819m.f(str2);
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
                    long j2 = cursorQuery.getLong(0);
                    Object objY = Y(cursorQuery, 1);
                    if (objY == null) {
                        cursorQuery.close();
                        return null;
                    }
                    str3 = str;
                    str4 = str2;
                    try {
                        r4 r4Var = new r4(str3, cursorQuery.getString(2), str4, j2, objY);
                        if (cursorQuery.moveToNext()) {
                            this.a.b().r().b("Got multiple records for user property, expected one. appId", C1410s1.z(str3));
                        }
                        cursorQuery.close();
                        return r4Var;
                    } catch (SQLiteException e) {
                        e = e;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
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
        } catch (SQLiteException e3) {
            str3 = str;
            str4 = str2;
            sQLiteException = e3;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
        }
        this.a.b().r().d("Error querying user property. appId", C1410s1.z(str3), this.a.D().f(str4), sQLiteException);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    @VisibleForTesting
    final Object Y(Cursor cursor, int i2) {
        int type = cursor.getType(i2);
        if (type == 0) {
            this.a.b().r().a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i2));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i2));
        }
        if (type == 3) {
            return cursor.getString(i2);
        }
        if (type != 4) {
            this.a.b().r().b("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        this.a.b().r().a("Loaded invalid blob type value, ignoring it");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public final String Z() throws Throwable {
        SQLiteException e;
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseP = P();
        ?? r1 = 0;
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
                } catch (SQLiteException e2) {
                    e = e2;
                    this.a.b().r().b("Database error getting next bundle app id", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r1 = sQLiteDatabaseP;
                if (r1 != 0) {
                    r1.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r1 != 0) {
                r1.close();
            }
            throw th;
        }
    }

    public final List a0(String str, String str2, String str3) {
        C0819m.f(str);
        h();
        i();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return b0(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final List b0(String str, String[] strArr) {
        h();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                this.a.z();
                cursorQuery = P().query("conditional_properties", new String[]{"app_id", "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                do {
                    int size = arrayList.size();
                    this.a.z();
                    if (size >= 1000) {
                        C1401q1 c1401q1R = this.a.b().r();
                        this.a.z();
                        c1401q1R.b("Read more than the max allowed conditional properties, ignoring extra", 1000);
                        break;
                    }
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    Object objY = Y(cursorQuery, 3);
                    boolean z = cursorQuery.getInt(4) != 0;
                    String string4 = cursorQuery.getString(5);
                    long j2 = cursorQuery.getLong(6);
                    o4 o4VarG0 = this.b.g0();
                    byte[] blob = cursorQuery.getBlob(7);
                    Parcelable.Creator<C1423v> creator = C1423v.CREATOR;
                    C1423v c1423v = (C1423v) o4VarG0.z(blob, creator);
                    arrayList.add(new C1331d(string, string2, new p4(string3, cursorQuery.getLong(10), objY, string2), cursorQuery.getLong(8), z, string4, c1423v, j2, (C1423v) this.b.g0().z(cursorQuery.getBlob(9), creator), cursorQuery.getLong(11), (C1423v) this.b.g0().z(cursorQuery.getBlob(12), creator)));
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e) {
                this.a.b().r().b("Error querying conditional user property value", e);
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
        C0819m.f(str);
        h();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                this.a.z();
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
                        long j2 = cursorQuery.getLong(2);
                        Object objY = Y(cursorQuery, 3);
                        if (objY == null) {
                            this.a.b().r().b("Read invalid user property value, ignoring it. appId", C1410s1.z(str));
                            str2 = str;
                        } else {
                            str2 = str;
                            arrayList.add(new r4(str2, str3, string, j2, objY));
                        }
                        try {
                            if (!cursorQuery.moveToNext()) {
                                cursorQuery.close();
                                return arrayList;
                            }
                            str = str2;
                        } catch (SQLiteException e) {
                            e = e;
                        }
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    str2 = str;
                }
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                cursorQuery.close();
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            str2 = str;
        }
        this.a.b().r().c("Error querying user properties. appId", C1410s1.z(str2), e);
        List list = Collections.EMPTY_LIST;
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0121  */
    public final List d0(String str, String str2, String str3) {
        String str4;
        C0819m.f(str);
        h();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                ArrayList arrayList2 = new ArrayList(3);
                String str5 = str;
                arrayList2.add(str5);
                StringBuilder sb = new StringBuilder("app_id=?");
                if (TextUtils.isEmpty(str2)) {
                    str4 = str2;
                } else {
                    str4 = str2;
                    try {
                        arrayList2.add(str4);
                        sb.append(" and origin=?");
                    } catch (SQLiteException e) {
                        e = e;
                        this.a.b().r().d("(2)Error querying user properties", C1410s1.z(str), str4, e);
                        List list = Collections.EMPTY_LIST;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return list;
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    arrayList2.add(str3 + "*");
                    sb.append(" and name glob ?");
                }
                String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                String string = sb.toString();
                this.a.z();
                cursorQuery = P().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, string, strArr, null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (true) {
                    int size = arrayList.size();
                    this.a.z();
                    if (size < 1000) {
                        String string2 = cursorQuery.getString(0);
                        long j2 = cursorQuery.getLong(1);
                        Object objY = Y(cursorQuery, 2);
                        String string3 = cursorQuery.getString(3);
                        if (objY == null) {
                            try {
                                this.a.b().r().d("(2)Read invalid user property value, ignoring it", C1410s1.z(str5), string3, str3);
                            } catch (SQLiteException e2) {
                                e = e2;
                                str4 = string3;
                                this.a.b().r().d("(2)Error querying user properties", C1410s1.z(str), str4, e);
                                List list2 = Collections.EMPTY_LIST;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                return list2;
                            }
                        } else {
                            arrayList.add(new r4(str5, string3, string2, j2, objY));
                        }
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        str5 = str;
                        str4 = string3;
                    } else {
                        C1401q1 c1401q1R = this.a.b().r();
                        this.a.z();
                        c1401q1R.b("Read more than the max allowed user properties, ignoring excess", 1000);
                        break;
                    }
                }
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e3) {
                e = e3;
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
        C0819m.l(list);
        C0819m.n(list.size());
        if (u()) {
            String str = "(" + TextUtils.join(",", list) + ")";
            if (I("SELECT COUNT(1) FROM queue WHERE rowid IN " + str + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                this.a.b().w().a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                P().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + str + " AND (retry_count IS NULL OR retry_count < 2147483647)");
            } catch (SQLiteException e) {
                this.a.b().r().b("Error incrementing retry count. error", e);
            }
        }
    }

    final void h0() {
        h();
        i();
        if (u()) {
            long jA = this.b.e0().e.a();
            long jC = this.a.c().c();
            long jAbs = Math.abs(jC - jA);
            this.a.z();
            if (jAbs > ((Long) C1366j1.z.a(null)).longValue()) {
                this.b.e0().e.b(jC);
                h();
                i();
                if (u()) {
                    SQLiteDatabase sQLiteDatabaseP = P();
                    String strValueOf = String.valueOf(this.a.c().a());
                    this.a.z();
                    int iDelete = sQLiteDatabaseP.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{strValueOf, String.valueOf(C1354h.i())});
                    if (iDelete > 0) {
                        this.a.b().v().b("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1324b4
    protected final boolean l() {
        return false;
    }

    public final void m(String str, String str2) {
        C0819m.f(str);
        C0819m.f(str2);
        h();
        i();
        try {
            P().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            this.a.b().r().d("Error deleting user property. appId", C1410s1.z(str), this.a.D().f(str2), e);
        }
    }

    final void n(String str, List list) throws Throwable {
        SQLiteDatabase sQLiteDatabase;
        boolean z;
        C0819m.l(list);
        for (int i2 = 0; i2 < list.size(); i2++) {
            com.google.android.gms.internal.measurement.H0 h0 = (com.google.android.gms.internal.measurement.H0) ((com.google.android.gms.internal.measurement.I0) list.get(i2)).t();
            if (h0.v() != 0) {
                for (int i3 = 0; i3 < h0.v(); i3++) {
                    com.google.android.gms.internal.measurement.J0 j0 = (com.google.android.gms.internal.measurement.J0) h0.z(i3).t();
                    com.google.android.gms.internal.measurement.J0 j1 = (com.google.android.gms.internal.measurement.J0) j0.clone();
                    String strB = T4.o.b(j0.z());
                    if (strB != null) {
                        j1.w(strB);
                        z = true;
                    } else {
                        z = false;
                    }
                    int i4 = 0;
                    while (i4 < j0.v()) {
                        com.google.android.gms.internal.measurement.M0 m0Y = j0.y(i4);
                        com.google.android.gms.internal.measurement.J0 j2 = j0;
                        boolean z2 = z;
                        String strB2 = T4.v.b(m0Y.A(), T4.p.a, T4.p.b);
                        if (strB2 != null) {
                            com.google.android.gms.internal.measurement.L0 l0 = (com.google.android.gms.internal.measurement.L0) m0Y.t();
                            l0.v(strB2);
                            j1.x(i4, (com.google.android.gms.internal.measurement.M0) l0.s());
                            z = true;
                        } else {
                            z = z2;
                        }
                        i4++;
                        j0 = j2;
                    }
                    if (z) {
                        h0.x(i3, j1);
                        list.set(i2, (com.google.android.gms.internal.measurement.I0) h0.s());
                    }
                }
            }
            if (h0.w() != 0) {
                for (int i9 = 0; i9 < h0.w(); i9++) {
                    com.google.android.gms.internal.measurement.T0 t0A = h0.A(i9);
                    String strB3 = T4.v.b(t0A.A(), T4.q.a, T4.q.b);
                    if (strB3 != null) {
                        com.google.android.gms.internal.measurement.S0 s0 = (com.google.android.gms.internal.measurement.S0) t0A.t();
                        s0.v(strB3);
                        h0.y(i9, s0);
                        list.set(i2, (com.google.android.gms.internal.measurement.I0) h0.s());
                    }
                }
            }
        }
        i();
        h();
        C0819m.f(str);
        C0819m.l(list);
        SQLiteDatabase sQLiteDatabaseP = P();
        sQLiteDatabaseP.beginTransaction();
        try {
            i();
            h();
            C0819m.f(str);
            SQLiteDatabase sQLiteDatabaseP2 = P();
            sQLiteDatabaseP2.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseP2.delete("event_filters", "app_id=?", new String[]{str});
            Iterator it = list.iterator();
            while (it.hasNext()) {
                com.google.android.gms.internal.measurement.I0 i0 = (com.google.android.gms.internal.measurement.I0) it.next();
                i();
                h();
                C0819m.f(str);
                C0819m.l(i0);
                if (i0.G()) {
                    int iW = i0.w();
                    Iterator it2 = i0.C().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!((com.google.android.gms.internal.measurement.K0) it2.next()).K()) {
                                this.a.b().w().c("Event filter with no ID. Audience definition ignored. appId, audienceId", C1410s1.z(str), Integer.valueOf(iW));
                                break;
                            }
                        } else {
                            Iterator it3 = i0.D().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    Iterator it4 = i0.C().iterator();
                                    while (true) {
                                        com.google.android.gms.internal.measurement.I0 i1 = i0;
                                        String str2 = "app_id";
                                        try {
                                            if (!it4.hasNext()) {
                                                sQLiteDatabase = sQLiteDatabaseP;
                                                Iterator it5 = i1.D().iterator();
                                                while (true) {
                                                    if (it5.hasNext()) {
                                                        com.google.android.gms.internal.measurement.T0 t0 = (com.google.android.gms.internal.measurement.T0) it5.next();
                                                        i();
                                                        h();
                                                        C0819m.f(str);
                                                        C0819m.l(t0);
                                                        if (t0.A().isEmpty()) {
                                                            this.a.b().w().d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", C1410s1.z(str), Integer.valueOf(iW), String.valueOf(t0.F() ? Integer.valueOf(t0.w()) : null));
                                                        } else {
                                                            byte[] bArrI = t0.i();
                                                            ContentValues contentValues = new ContentValues();
                                                            contentValues.put(str2, str);
                                                            String str3 = str2;
                                                            contentValues.put("audience_id", Integer.valueOf(iW));
                                                            contentValues.put("filter_id", t0.F() ? Integer.valueOf(t0.w()) : null);
                                                            Iterator it6 = it5;
                                                            contentValues.put("property_name", t0.A());
                                                            contentValues.put("session_scoped", t0.G() ? Boolean.valueOf(t0.E()) : null);
                                                            contentValues.put("data", bArrI);
                                                            try {
                                                                if (P().insertWithOnConflict("property_filters", null, contentValues, 5) == -1) {
                                                                    this.a.b().r().b("Failed to insert property filter (got -1). appId", C1410s1.z(str));
                                                                } else {
                                                                    str2 = str3;
                                                                    it5 = it6;
                                                                }
                                                            } catch (SQLiteException e) {
                                                                this.a.b().r().c("Error storing property filter. appId", C1410s1.z(str), e);
                                                            }
                                                        }
                                                    }
                                                    sQLiteDatabaseP = sQLiteDatabase;
                                                    break;
                                                }
                                            }
                                            com.google.android.gms.internal.measurement.K0 k0 = (com.google.android.gms.internal.measurement.K0) it4.next();
                                            i();
                                            h();
                                            C0819m.f(str);
                                            C0819m.l(k0);
                                            if (!k0.C().isEmpty()) {
                                                byte[] bArrI2 = k0.i();
                                                sQLiteDatabase = sQLiteDatabaseP;
                                                ContentValues contentValues2 = new ContentValues();
                                                contentValues2.put("app_id", str);
                                                contentValues2.put("audience_id", Integer.valueOf(iW));
                                                contentValues2.put("filter_id", k0.K() ? Integer.valueOf(k0.x()) : null);
                                                contentValues2.put("event_name", k0.C());
                                                contentValues2.put("session_scoped", k0.L() ? Boolean.valueOf(k0.I()) : null);
                                                contentValues2.put("data", bArrI2);
                                                try {
                                                    if (P().insertWithOnConflict("event_filters", null, contentValues2, 5) == -1) {
                                                        this.a.b().r().b("Failed to insert event filter (got -1). appId", C1410s1.z(str));
                                                    }
                                                    i0 = i1;
                                                    sQLiteDatabaseP = sQLiteDatabase;
                                                } catch (SQLiteException e2) {
                                                    this.a.b().r().c("Error storing event filter. appId", C1410s1.z(str), e2);
                                                    i();
                                                    h();
                                                    C0819m.f(str);
                                                    SQLiteDatabase sQLiteDatabaseP3 = P();
                                                    sQLiteDatabaseP3.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iW)});
                                                    sQLiteDatabaseP3.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iW)});
                                                    sQLiteDatabaseP = sQLiteDatabase;
                                                    break;
                                                }
                                            } else {
                                                this.a.b().w().d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", C1410s1.z(str), Integer.valueOf(iW), String.valueOf(k0.K() ? Integer.valueOf(k0.x()) : null));
                                                sQLiteDatabase = sQLiteDatabaseP;
                                            }
                                            i();
                                            h();
                                            C0819m.f(str);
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
                                    this.a.b().w().c("Property filter with no ID. Audience definition ignored. appId, audienceId", C1410s1.z(str), Integer.valueOf(iW));
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    this.a.b().w().b("Audience with no ID. appId", C1410s1.z(str));
                }
            }
            sQLiteDatabase = sQLiteDatabaseP;
            ArrayList arrayList = new ArrayList();
            Iterator it7 = list.iterator();
            while (it7.hasNext()) {
                com.google.android.gms.internal.measurement.I0 i10 = (com.google.android.gms.internal.measurement.I0) it7.next();
                arrayList.add(i10.G() ? Integer.valueOf(i10.w()) : null);
            }
            C0819m.f(str);
            i();
            h();
            SQLiteDatabase sQLiteDatabaseP5 = P();
            try {
                long jI = I("select count(1) from audience_filter_values where app_id=?", new String[]{str});
                int iMax = Math.max(0, Math.min(2000, this.a.z().o(str, C1366j1.G)));
                if (jI > iMax) {
                    ArrayList arrayList2 = new ArrayList();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= arrayList.size()) {
                            String strJoin = TextUtils.join(",", arrayList2);
                            StringBuilder sb = new StringBuilder();
                            sb.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
                            sb.append("(" + strJoin + ")");
                            sb.append(" order by rowid desc limit -1 offset ?)");
                            sQLiteDatabaseP5.delete("audience_filter_values", sb.toString(), new String[]{str, Integer.toString(iMax)});
                            break;
                        }
                        Integer num = (Integer) arrayList.get(i11);
                        if (num == null) {
                            break;
                        }
                        arrayList2.add(Integer.toString(num.intValue()));
                        i11++;
                    }
                }
            } catch (SQLiteException e3) {
                this.a.b().r().c("Database error querying filters. appId", C1410s1.z(str), e3);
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

    public final void p(C1406r2 c1406r2) {
        C0819m.l(c1406r2);
        h();
        i();
        String strD0 = c1406r2.d0();
        C0819m.l(strD0);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strD0);
        contentValues.put("app_instance_id", c1406r2.e0());
        contentValues.put("gmp_app_id", c1406r2.i0());
        contentValues.put("resettable_device_id_hash", c1406r2.a());
        contentValues.put("last_bundle_index", Long.valueOf(c1406r2.Y()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(c1406r2.Z()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(c1406r2.X()));
        contentValues.put("app_version", c1406r2.g0());
        contentValues.put("app_store", c1406r2.f0());
        contentValues.put("gmp_version", Long.valueOf(c1406r2.W()));
        contentValues.put("dev_cert_hash", Long.valueOf(c1406r2.T()));
        contentValues.put("measurement_enabled", Boolean.valueOf(c1406r2.J()));
        contentValues.put("day", Long.valueOf(c1406r2.S()));
        contentValues.put("daily_public_events_count", Long.valueOf(c1406r2.Q()));
        contentValues.put("daily_events_count", Long.valueOf(c1406r2.P()));
        contentValues.put("daily_conversions_count", Long.valueOf(c1406r2.N()));
        contentValues.put("config_fetched_time", Long.valueOf(c1406r2.M()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(c1406r2.V()));
        contentValues.put("app_version_int", Long.valueOf(c1406r2.L()));
        contentValues.put("firebase_instance_id", c1406r2.h0());
        contentValues.put("daily_error_events_count", Long.valueOf(c1406r2.O()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(c1406r2.R()));
        contentValues.put("health_monitor_sample", c1406r2.j0());
        c1406r2.A();
        contentValues.put("android_id", (Long) 0L);
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(c1406r2.I()));
        contentValues.put("admob_app_id", c1406r2.b0());
        contentValues.put("dynamite_version", Long.valueOf(c1406r2.U()));
        contentValues.put("session_stitching_token", c1406r2.b());
        List listC = c1406r2.c();
        if (listC != null) {
            if (listC.isEmpty()) {
                this.a.b().w().b("Safelisted events should not be an empty list. appId", strD0);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", listC));
            }
        }
        B5.b();
        if (this.a.z().B(null, C1366j1.r0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        try {
            SQLiteDatabase sQLiteDatabaseP = P();
            if (sQLiteDatabaseP.update("apps", contentValues, "app_id = ?", new String[]{strD0}) == 0 && sQLiteDatabaseP.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                this.a.b().r().b("Failed to insert/update app (got -1). appId", C1410s1.z(strD0));
            }
        } catch (SQLiteException e) {
            this.a.b().r().c("Error storing app. appId", C1410s1.z(strD0), e);
        }
    }

    public final void q(r rVar) {
        C0819m.l(rVar);
        h();
        i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", rVar.a);
        contentValues.put("name", rVar.b);
        contentValues.put("lifetime_count", Long.valueOf(rVar.c));
        contentValues.put("current_bundle_count", Long.valueOf(rVar.d));
        contentValues.put("last_fire_timestamp", Long.valueOf(rVar.f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(rVar.g));
        contentValues.put("last_bundled_day", rVar.h);
        contentValues.put("last_sampled_complex_event_id", rVar.i);
        contentValues.put("last_sampling_rate", rVar.j);
        contentValues.put("current_session_count", Long.valueOf(rVar.e));
        Boolean bool = rVar.k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (P().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                this.a.b().r().b("Failed to insert/update event aggregates (got -1). appId", C1410s1.z(rVar.a));
            }
        } catch (SQLiteException e) {
            this.a.b().r().c("Error storing event aggregates. appId", C1410s1.z(rVar.a), e);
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
        Context contextF = this.a.f();
        this.a.z();
        return contextF.getDatabasePath("google_app_measurement.db").exists();
    }

    public final boolean v(String str, Long l2, long j2, C1009u1 c1009u1) {
        h();
        i();
        C0819m.l(c1009u1);
        C0819m.f(str);
        C0819m.l(l2);
        byte[] bArrI = c1009u1.i();
        this.a.b().v().c("Saving complex main event, appId, data size", this.a.D().d(str), Integer.valueOf(bArrI.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l2);
        contentValues.put("children_to_process", Long.valueOf(j2));
        contentValues.put("main_event", bArrI);
        try {
            if (P().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            this.a.b().r().b("Failed to insert complex main event (got -1). appId", C1410s1.z(str));
            return false;
        } catch (SQLiteException e) {
            this.a.b().r().c("Error storing complex main event. appId", C1410s1.z(str), e);
            return false;
        }
    }

    public final boolean w(C1331d c1331d) {
        C0819m.l(c1331d);
        h();
        i();
        String str = c1331d.a;
        C0819m.l(str);
        if (X(str, c1331d.c.b) == null) {
            long jI = I("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            this.a.z();
            if (jI >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", c1331d.b);
        contentValues.put("name", c1331d.c.b);
        H(contentValues, "value", C0819m.l(c1331d.c.zza()));
        contentValues.put("active", Boolean.valueOf(c1331d.e));
        contentValues.put("trigger_event_name", c1331d.f);
        contentValues.put("trigger_timeout", Long.valueOf(c1331d.h));
        contentValues.put("timed_out_event", this.a.N().c0(c1331d.g));
        contentValues.put("creation_timestamp", Long.valueOf(c1331d.d));
        contentValues.put("triggered_event", this.a.N().c0(c1331d.i));
        contentValues.put("triggered_timestamp", Long.valueOf(c1331d.c.c));
        contentValues.put("time_to_live", Long.valueOf(c1331d.j));
        contentValues.put("expired_event", this.a.N().c0(c1331d.k));
        try {
            if (P().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            this.a.b().r().b("Failed to insert/update conditional user property (got -1)", C1410s1.z(str));
            return true;
        } catch (SQLiteException e) {
            this.a.b().r().c("Error storing conditional user property", C1410s1.z(str), e);
            return true;
        }
    }

    public final boolean x(r4 r4Var) {
        C0819m.l(r4Var);
        h();
        i();
        if (X(r4Var.a, r4Var.c) == null) {
            if (t4.X(r4Var.c)) {
                if (I("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{r4Var.a}) >= this.a.z().p(r4Var.a, C1366j1.H, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(r4Var.c)) {
                long jI = I("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{r4Var.a, r4Var.b});
                this.a.z();
                if (jI >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", r4Var.a);
        contentValues.put("origin", r4Var.b);
        contentValues.put("name", r4Var.c);
        contentValues.put("set_timestamp", Long.valueOf(r4Var.d));
        H(contentValues, "value", r4Var.e);
        try {
            if (P().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            this.a.b().r().b("Failed to insert/update user property (got -1). appId", C1410s1.z(r4Var.a));
            return true;
        } catch (SQLiteException e) {
            this.a.b().r().c("Error storing user property. appId", C1410s1.z(r4Var.a), e);
            return true;
        }
    }
}
