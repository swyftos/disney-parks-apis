package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public final class zzeq extends zzg {
    private final zzet zza;
    private boolean zzb;

    zzeq(zzfy zzfyVar) {
        super(zzfyVar);
        this.zza = new zzet(this, zzn(), "google_app_measurement_local.db");
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    protected final boolean zzz() {
        return false;
    }

    public final void zzab() {
        zzb();
        zzd();
        try {
            SQLiteDatabase sQLiteDatabaseZzae = zzae();
            int iDelete = sQLiteDatabaseZzae == null ? sQLiteDatabaseZzae.delete(MMEConstants.INAUTHENTICATE_MESSAGES, null, null) : SQLiteInstrumentation.delete(sQLiteDatabaseZzae, MMEConstants.INAUTHENTICATE_MESSAGES, null, null);
            if (iDelete > 0) {
                zzr().zzx().zza("Reset local analytics data. records", Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error resetting local analytics data. error", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x016b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0170  */
    /* JADX WARN: Code duplicated, block: B:107:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a5 A[Catch: all -> 0x0064, SQLiteException -> 0x0068, SQLiteDatabaseLockedException -> 0x006c, SQLiteFullException -> 0x00d0, TRY_LEAVE, TryCatch #1 {SQLiteFullException -> 0x00d0, blocks: (B:40:0x0081, B:42:0x00a5), top: B:107:0x0081 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:75:0x010c A[Catch: all -> 0x0110, TryCatch #12 {all -> 0x0110, blocks: (B:73:0x0106, B:75:0x010c, B:78:0x0114), top: B:116:0x0106 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0127  */
    /* JADX WARN: Code duplicated, block: B:82:0x012c  */
    /* JADX WARN: Code duplicated, block: B:88:0x013b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0140  */
    /* JADX WARN: Code duplicated, block: B:95:0x015a  */
    /* JADX WARN: Code duplicated, block: B:97:0x015f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r16v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v20 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v22 */
    /* JADX WARN: Type inference failed for: r16v23 */
    /* JADX WARN: Type inference failed for: r16v24 */
    /* JADX WARN: Type inference failed for: r16v25 */
    /* JADX WARN: Type inference failed for: r16v26 */
    /* JADX WARN: Type inference failed for: r16v27 */
    /* JADX WARN: Type inference failed for: r16v28 */
    /* JADX WARN: Type inference failed for: r16v29 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v30 */
    /* JADX WARN: Type inference failed for: r16v31 */
    /* JADX WARN: Type inference failed for: r16v32 */
    /* JADX WARN: Type inference failed for: r16v33 */
    /* JADX WARN: Type inference failed for: r16v34 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    private final boolean zza(int i, byte[] bArr) throws Throwable {
        SQLiteDatabase sQLiteDatabaseZzae;
        ?? r16;
        boolean z;
        ?? RawQuery;
        ?? r17;
        ?? r10;
        ?? r18;
        ?? r11;
        ?? r19;
        ?? r110;
        long j;
        long j2;
        long jDelete;
        zzb();
        zzd();
        ?? r2 = 0;
        if (this.zzb) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", Integer.valueOf(i));
        contentValues.put("entry", bArr);
        int i2 = 0;
        int i3 = 5;
        for (int i4 = 5; i2 < i4; i4 = 5) {
            ?? r7 = 0;
             = 0;
             = 0;
            r7 = 0;
             = 0;
            ?? r8 = 0;
            ?? r9 = 0;
            SQLiteDatabase sQLiteDatabase = null;
            try {
                sQLiteDatabaseZzae = zzae();
                if (sQLiteDatabaseZzae == null) {
                    try {
                        try {
                            this.zzb = true;
                            if (sQLiteDatabaseZzae != null) {
                                sQLiteDatabaseZzae.close();
                            }
                            return r2;
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (SQLiteFullException e) {
                        e = e;
                        r16 = r2;
                        zzr().zzf().zza("Error writing entry; local database full", e);
                        this.zzb = true;
                        if (r9 != 0) {
                            r9.close();
                        }
                        if (sQLiteDatabaseZzae != null) {
                            sQLiteDatabaseZzae.close();
                        }
                        i2++;
                        r2 = r16;
                    } catch (SQLiteException e2) {
                        e = e2;
                        r17 = r2;
                        r10 = 0;
                        z = true;
                        r11 = r10;
                        r18 = r17;
                        sQLiteDatabase = sQLiteDatabaseZzae;
                        RawQuery = r11;
                        r16 = r18;
                        if (sQLiteDatabase != null) {
                            try {
                                if (sQLiteDatabase.inTransaction()) {
                                    sQLiteDatabase.endTransaction();
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                sQLiteDatabaseZzae = sQLiteDatabase;
                                r7 = RawQuery;
                                if (r7 != 0) {
                                    r7.close();
                                }
                                if (sQLiteDatabaseZzae != null) {
                                    sQLiteDatabaseZzae.close();
                                }
                                throw th;
                            }
                        }
                        zzr().zzf().zza("Error writing entry to local database", e);
                        this.zzb = z;
                        if (RawQuery != 0) {
                            RawQuery.close();
                        }
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                        }
                        i2++;
                        r2 = r16;
                    }
                } else {
                    try {
                        try {
                            sQLiteDatabaseZzae.beginTransaction();
                            RawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabaseZzae, "select count(1) from messages", null);
                            if (RawQuery != 0) {
                                try {
                                    try {
                                        try {
                                            if (RawQuery.moveToFirst()) {
                                                j = RawQuery.getLong(r2);
                                            } else {
                                                j = 0;
                                            }
                                            if (j >= 100000) {
                                                try {
                                                    zzr().zzf().zza("Data loss, local db full");
                                                    j2 = 100001 - j;
                                                    jDelete = SQLiteInstrumentation.delete(sQLiteDatabaseZzae, MMEConstants.INAUTHENTICATE_MESSAGES, "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j2)});
                                                    if (jDelete != j2) {
                                                        r19 = r2;
                                                        try {
                                                            try {
                                                                z = true;
                                                                try {
                                                                    zzr().zzf().zza("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(jDelete), Long.valueOf(j2 - jDelete));
                                                                    r19 = r19;
                                                                } catch (SQLiteFullException e3) {
                                                                    e = e3;
                                                                    r110 = r19;
                                                                    r9 = RawQuery;
                                                                    r16 = r110;
                                                                    zzr().zzf().zza("Error writing entry; local database full", e);
                                                                    this.zzb = true;
                                                                    if (r9 != 0) {
                                                                        r9.close();
                                                                    }
                                                                    if (sQLiteDatabaseZzae != null) {
                                                                        sQLiteDatabaseZzae.close();
                                                                    }
                                                                    i2++;
                                                                    r2 = r16;
                                                                } catch (SQLiteException e4) {
                                                                    e = e4;
                                                                    r11 = RawQuery;
                                                                    r18 = r19;
                                                                    sQLiteDatabase = sQLiteDatabaseZzae;
                                                                    RawQuery = r11;
                                                                    r16 = r18;
                                                                    if (sQLiteDatabase != null) {
                                                                        if (sQLiteDatabase.inTransaction()) {
                                                                            sQLiteDatabase.endTransaction();
                                                                        }
                                                                    }
                                                                    zzr().zzf().zza("Error writing entry to local database", e);
                                                                    this.zzb = z;
                                                                    if (RawQuery != 0) {
                                                                        RawQuery.close();
                                                                    }
                                                                    if (sQLiteDatabase != null) {
                                                                        sQLiteDatabase.close();
                                                                    }
                                                                    i2++;
                                                                    r2 = r16;
                                                                }
                                                            } catch (SQLiteDatabaseLockedException unused) {
                                                                r8 = RawQuery;
                                                                r16 = r19;
                                                                SystemClock.sleep(i3);
                                                                i3 += 20;
                                                                if (r8 != 0) {
                                                                    r8.close();
                                                                }
                                                                if (sQLiteDatabaseZzae != null) {
                                                                    sQLiteDatabaseZzae.close();
                                                                }
                                                                i2++;
                                                                r2 = r16;
                                                            }
                                                        } catch (SQLiteFullException e5) {
                                                            e = e5;
                                                            r110 = r19;
                                                            r9 = RawQuery;
                                                            r16 = r110;
                                                            zzr().zzf().zza("Error writing entry; local database full", e);
                                                            this.zzb = true;
                                                            if (r9 != 0) {
                                                                r9.close();
                                                            }
                                                            if (sQLiteDatabaseZzae != null) {
                                                                sQLiteDatabaseZzae.close();
                                                            }
                                                            i2++;
                                                            r2 = r16;
                                                        } catch (SQLiteException e6) {
                                                            e = e6;
                                                            r10 = RawQuery;
                                                            r17 = r19;
                                                            z = true;
                                                            r11 = r10;
                                                            r18 = r17;
                                                            sQLiteDatabase = sQLiteDatabaseZzae;
                                                            RawQuery = r11;
                                                            r16 = r18;
                                                            if (sQLiteDatabase != null) {
                                                                if (sQLiteDatabase.inTransaction()) {
                                                                    sQLiteDatabase.endTransaction();
                                                                }
                                                            }
                                                            zzr().zzf().zza("Error writing entry to local database", e);
                                                            this.zzb = z;
                                                            if (RawQuery != 0) {
                                                                RawQuery.close();
                                                            }
                                                            if (sQLiteDatabase != null) {
                                                                sQLiteDatabase.close();
                                                            }
                                                            i2++;
                                                            r2 = r16;
                                                        }
                                                    } else {
                                                        r19 = r2;
                                                        z = true;
                                                    }
                                                } catch (SQLiteFullException e7) {
                                                    e = e7;
                                                    r19 = r2;
                                                }
                                            } else {
                                                r19 = r2;
                                                z = true;
                                            }
                                            SQLiteInstrumentation.insertOrThrow(sQLiteDatabaseZzae, MMEConstants.INAUTHENTICATE_MESSAGES, null, contentValues);
                                            sQLiteDatabaseZzae.setTransactionSuccessful();
                                            sQLiteDatabaseZzae.endTransaction();
                                            if (RawQuery != 0) {
                                                RawQuery.close();
                                            }
                                            sQLiteDatabaseZzae.close();
                                            return z;
                                        } catch (SQLiteFullException e8) {
                                            e = e8;
                                            r110 = r2;
                                            r9 = RawQuery;
                                            r16 = r110;
                                            zzr().zzf().zza("Error writing entry; local database full", e);
                                            this.zzb = true;
                                            if (r9 != 0) {
                                                r9.close();
                                            }
                                            if (sQLiteDatabaseZzae != null) {
                                                sQLiteDatabaseZzae.close();
                                            }
                                            i2++;
                                            r2 = r16;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r7 = RawQuery;
                                        if (r7 != 0) {
                                            r7.close();
                                        }
                                        if (sQLiteDatabaseZzae != null) {
                                            sQLiteDatabaseZzae.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteDatabaseLockedException unused2) {
                                    r19 = r2;
                                    r8 = RawQuery;
                                    r16 = r19;
                                    SystemClock.sleep(i3);
                                    i3 += 20;
                                    if (r8 != 0) {
                                        r8.close();
                                    }
                                    if (sQLiteDatabaseZzae != null) {
                                        sQLiteDatabaseZzae.close();
                                    }
                                    i2++;
                                    r2 = r16;
                                } catch (SQLiteException e9) {
                                    e = e9;
                                    r17 = r2;
                                    r10 = RawQuery;
                                    z = true;
                                    r11 = r10;
                                    r18 = r17;
                                    sQLiteDatabase = sQLiteDatabaseZzae;
                                    RawQuery = r11;
                                    r16 = r18;
                                    if (sQLiteDatabase != null) {
                                        if (sQLiteDatabase.inTransaction()) {
                                            sQLiteDatabase.endTransaction();
                                        }
                                    }
                                    zzr().zzf().zza("Error writing entry to local database", e);
                                    this.zzb = z;
                                    if (RawQuery != 0) {
                                        RawQuery.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.close();
                                    }
                                    i2++;
                                    r2 = r16;
                                }
                            } else {
                                j = 0;
                                if (j >= 100000) {
                                    zzr().zzf().zza("Data loss, local db full");
                                    j2 = 100001 - j;
                                    jDelete = SQLiteInstrumentation.delete(sQLiteDatabaseZzae, MMEConstants.INAUTHENTICATE_MESSAGES, "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j2)});
                                    if (jDelete != j2) {
                                        r19 = r2;
                                        z = true;
                                        zzr().zzf().zza("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(jDelete), Long.valueOf(j2 - jDelete));
                                        r19 = r19;
                                    } else {
                                        r19 = r2;
                                        z = true;
                                    }
                                } else {
                                    r19 = r2;
                                    z = true;
                                }
                                SQLiteInstrumentation.insertOrThrow(sQLiteDatabaseZzae, MMEConstants.INAUTHENTICATE_MESSAGES, null, contentValues);
                                sQLiteDatabaseZzae.setTransactionSuccessful();
                                sQLiteDatabaseZzae.endTransaction();
                                if (RawQuery != 0) {
                                    RawQuery.close();
                                }
                                sQLiteDatabaseZzae.close();
                                return z;
                            }
                        } catch (SQLiteDatabaseLockedException unused3) {
                            r16 = r2;
                        }
                    } catch (SQLiteFullException e10) {
                        e = e10;
                        r16 = r2;
                    } catch (SQLiteException e11) {
                        e = e11;
                        r18 = r2;
                        z = true;
                        r11 = 0;
                    }
                    if (r7 != 0) {
                        r7.close();
                    }
                    if (sQLiteDatabaseZzae != null) {
                        sQLiteDatabaseZzae.close();
                    }
                    throw th;
                }
                r16 = r2;
            } catch (SQLiteDatabaseLockedException unused4) {
                r16 = r2;
                sQLiteDatabaseZzae = null;
            } catch (SQLiteFullException e12) {
                e = e12;
                r16 = r2;
                sQLiteDatabaseZzae = null;
            } catch (SQLiteException e13) {
                e = e13;
                r16 = r2;
                z = true;
                RawQuery = 0;
            } catch (Throwable th4) {
                th = th4;
                sQLiteDatabaseZzae = null;
            }
            SystemClock.sleep(i3);
            i3 += 20;
            if (r8 != 0) {
                r8.close();
            }
            if (sQLiteDatabaseZzae != null) {
                sQLiteDatabaseZzae.close();
            }
            i2++;
            r2 = r16;
        }
        ?? r111 = r2;
        zzr().zzx().zza("Failed to write entry to local database");
        return r111;
    }

    public final boolean zza(zzao zzaoVar) {
        Parcel parcelObtain = Parcel.obtain();
        zzaoVar.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length > 131072) {
            zzr().zzg().zza("Event is too long for local database. Sending event directly to service");
            return false;
        }
        return zza(0, bArrMarshall);
    }

    public final boolean zza(zzkq zzkqVar) {
        Parcel parcelObtain = Parcel.obtain();
        zzkqVar.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length > 131072) {
            zzr().zzg().zza("User property too long for local database. Sending directly to service");
            return false;
        }
        return zza(1, bArrMarshall);
    }

    public final boolean zza(zzw zzwVar) {
        zzp();
        byte[] bArrZza = zzkr.zza((Parcelable) zzwVar);
        if (bArrZza.length > 131072) {
            zzr().zzg().zza("Conditional user property too long for local database. Sending directly to service");
            return false;
        }
        return zza(2, bArrZza);
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e8  */
    public final List<AbstractSafeParcelable> zza(int i) throws Throwable {
        SQLiteDatabase sQLiteDatabaseZzae;
        Cursor cursorQuery;
        String str;
        String[] strArr;
        zzkq zzkqVarCreateFromParcel;
        zzw zzwVarCreateFromParcel;
        zzd();
        zzb();
        Cursor cursor = null;
        if (this.zzb) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!zzaf()) {
            return arrayList;
        }
        int i2 = 5;
        for (int i3 = 0; i3 < 5; i3++) {
            try {
                sQLiteDatabaseZzae = zzae();
                if (sQLiteDatabaseZzae == null) {
                    this.zzb = true;
                    if (sQLiteDatabaseZzae != null) {
                        sQLiteDatabaseZzae.close();
                    }
                    return null;
                }
                try {
                    sQLiteDatabaseZzae.beginTransaction();
                    long jZza = zza(sQLiteDatabaseZzae);
                    long j = -1;
                    if (jZza != -1) {
                        strArr = new String[]{String.valueOf(jZza)};
                        str = "rowid<?";
                    } else {
                        str = null;
                        strArr = null;
                    }
                    cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseZzae, MMEConstants.INAUTHENTICATE_MESSAGES, new String[]{"rowid", "type", "entry"}, str, strArr, null, null, "rowid asc", Integer.toString(100));
                    while (cursorQuery.moveToNext()) {
                        try {
                            j = cursorQuery.getLong(0);
                            int i4 = cursorQuery.getInt(1);
                            byte[] blob = cursorQuery.getBlob(2);
                            if (i4 == 0) {
                                Parcel parcelObtain = Parcel.obtain();
                                try {
                                    try {
                                        parcelObtain.unmarshall(blob, 0, blob.length);
                                        parcelObtain.setDataPosition(0);
                                        zzao zzaoVarCreateFromParcel = zzao.CREATOR.createFromParcel(parcelObtain);
                                        parcelObtain.recycle();
                                        if (zzaoVarCreateFromParcel != null) {
                                            arrayList.add(zzaoVarCreateFromParcel);
                                        }
                                    } catch (SafeParcelReader.ParseException unused) {
                                        zzr().zzf().zza("Failed to load event from local database");
                                        parcelObtain.recycle();
                                    }
                                } catch (Throwable th) {
                                    parcelObtain.recycle();
                                    throw th;
                                }
                            } else if (i4 == 1) {
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    try {
                                        parcelObtain2.unmarshall(blob, 0, blob.length);
                                        parcelObtain2.setDataPosition(0);
                                        zzkqVarCreateFromParcel = zzkq.CREATOR.createFromParcel(parcelObtain2);
                                        parcelObtain2.recycle();
                                    } catch (SafeParcelReader.ParseException unused2) {
                                        zzr().zzf().zza("Failed to load user property from local database");
                                        parcelObtain2.recycle();
                                        zzkqVarCreateFromParcel = null;
                                    }
                                    if (zzkqVarCreateFromParcel != null) {
                                        arrayList.add(zzkqVarCreateFromParcel);
                                    }
                                } catch (Throwable th2) {
                                    parcelObtain2.recycle();
                                    throw th2;
                                }
                            } else if (i4 == 2) {
                                Parcel parcelObtain3 = Parcel.obtain();
                                try {
                                    try {
                                        parcelObtain3.unmarshall(blob, 0, blob.length);
                                        parcelObtain3.setDataPosition(0);
                                        zzwVarCreateFromParcel = zzw.CREATOR.createFromParcel(parcelObtain3);
                                        parcelObtain3.recycle();
                                    } catch (SafeParcelReader.ParseException unused3) {
                                        zzr().zzf().zza("Failed to load conditional user property from local database");
                                        parcelObtain3.recycle();
                                        zzwVarCreateFromParcel = null;
                                    }
                                    if (zzwVarCreateFromParcel != null) {
                                        arrayList.add(zzwVarCreateFromParcel);
                                    }
                                } catch (Throwable th3) {
                                    parcelObtain3.recycle();
                                    throw th3;
                                }
                            } else if (i4 == 3) {
                                zzr().zzi().zza("Skipping app launch break");
                            } else {
                                zzr().zzf().zza("Unknown record type in local database");
                            }
                        } catch (SQLiteDatabaseLockedException unused4) {
                            SystemClock.sleep(i2);
                            i2 += 20;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            if (sQLiteDatabaseZzae != null) {
                                sQLiteDatabaseZzae.close();
                            }
                        } catch (SQLiteFullException e) {
                            e = e;
                            zzr().zzf().zza("Error reading entries from local database", e);
                            this.zzb = true;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            if (sQLiteDatabaseZzae != null) {
                                sQLiteDatabaseZzae.close();
                            }
                        } catch (SQLiteException e2) {
                            e = e2;
                            if (sQLiteDatabaseZzae != null) {
                                try {
                                    if (sQLiteDatabaseZzae.inTransaction()) {
                                        sQLiteDatabaseZzae.endTransaction();
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    cursor = cursorQuery;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    if (sQLiteDatabaseZzae != null) {
                                        sQLiteDatabaseZzae.close();
                                    }
                                    throw th;
                                }
                            }
                            zzr().zzf().zza("Error reading entries from local database", e);
                            this.zzb = true;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            if (sQLiteDatabaseZzae != null) {
                                sQLiteDatabaseZzae.close();
                            }
                        }
                    }
                    if (SQLiteInstrumentation.delete(sQLiteDatabaseZzae, MMEConstants.INAUTHENTICATE_MESSAGES, "rowid <= ?", new String[]{Long.toString(j)}) < arrayList.size()) {
                        zzr().zzf().zza("Fewer entries removed from local database than expected");
                    }
                    sQLiteDatabaseZzae.setTransactionSuccessful();
                    sQLiteDatabaseZzae.endTransaction();
                    cursorQuery.close();
                    sQLiteDatabaseZzae.close();
                    return arrayList;
                } catch (SQLiteDatabaseLockedException unused5) {
                    cursorQuery = null;
                } catch (SQLiteFullException e3) {
                    e = e3;
                    cursorQuery = null;
                } catch (SQLiteException e4) {
                    e = e4;
                    cursorQuery = null;
                } catch (Throwable th5) {
                    th = th5;
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (sQLiteDatabaseZzae != null) {
                        sQLiteDatabaseZzae.close();
                    }
                    throw th;
                }
            } catch (SQLiteDatabaseLockedException unused6) {
                sQLiteDatabaseZzae = null;
                cursorQuery = null;
            } catch (SQLiteFullException e5) {
                e = e5;
                sQLiteDatabaseZzae = null;
                cursorQuery = null;
            } catch (SQLiteException e6) {
                e = e6;
                sQLiteDatabaseZzae = null;
                cursorQuery = null;
            } catch (Throwable th6) {
                th = th6;
                sQLiteDatabaseZzae = null;
            }
        }
        zzr().zzi().zza("Failed to read events from database in reasonable time");
        return null;
    }

    public final boolean zzac() {
        return zza(3, new byte[0]);
    }

    public final boolean zzad() {
        zzd();
        zzb();
        if (this.zzb || !zzaf()) {
            return false;
        }
        int i = 5;
        for (int i2 = 0; i2 < 5; i2++) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                try {
                    SQLiteDatabase sQLiteDatabaseZzae = zzae();
                    if (sQLiteDatabaseZzae == null) {
                        this.zzb = true;
                        if (sQLiteDatabaseZzae != null) {
                            sQLiteDatabaseZzae.close();
                        }
                        return false;
                    }
                    sQLiteDatabaseZzae.beginTransaction();
                    SQLiteInstrumentation.delete(sQLiteDatabaseZzae, MMEConstants.INAUTHENTICATE_MESSAGES, "type == ?", new String[]{Integer.toString(3)});
                    sQLiteDatabaseZzae.setTransactionSuccessful();
                    sQLiteDatabaseZzae.endTransaction();
                    sQLiteDatabaseZzae.close();
                    return true;
                } catch (SQLiteException e) {
                    if (0 != 0) {
                        try {
                            if (sQLiteDatabase.inTransaction()) {
                                sQLiteDatabase.endTransaction();
                            }
                        } catch (Throwable th) {
                            if (0 != 0) {
                                sQLiteDatabase.close();
                            }
                            throw th;
                        }
                    }
                    zzr().zzf().zza("Error deleting app launch break from local database", e);
                    this.zzb = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            } catch (SQLiteDatabaseLockedException unused) {
                SystemClock.sleep(i);
                i += 20;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            } catch (SQLiteFullException e2) {
                zzr().zzf().zza("Error deleting app launch break from local database", e2);
                this.zzb = true;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            }
        }
        zzr().zzi().zza("Error deleting app launch break from local database in reasonable time");
        return false;
    }

    private static long zza(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorQuery;
        Cursor cursor = null;
        try {
            String[] strArr = {"rowid"};
            String[] strArr2 = {"3"};
            if (sQLiteDatabase != null) {
                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabase, MMEConstants.INAUTHENTICATE_MESSAGES, strArr, "type=?", strArr2, null, null, "rowid desc", "1");
            } else {
                cursorQuery = sQLiteDatabase.query(MMEConstants.INAUTHENTICATE_MESSAGES, strArr, "type=?", strArr2, null, null, "rowid desc", "1");
            }
            cursor = cursorQuery;
            if (cursor.moveToFirst()) {
                long j = cursor.getLong(0);
                cursor.close();
                return j;
            }
            cursor.close();
            return -1L;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
                throw th;
            }
            throw th;
        }
    }

    @VisibleForTesting
    private final SQLiteDatabase zzae() throws SQLiteException {
        if (this.zzb) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.zza.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.zzb = true;
        return null;
    }

    @VisibleForTesting
    private final boolean zzaf() {
        return zzn().getDatabasePath("google_app_measurement_local.db").exists();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ void zza() {
        super.zza();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ void zzb() {
        super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ void zzc() {
        super.zzc();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ void zzd() {
        super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zza zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzhc zzf() {
        return super.zzf();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzer zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzir zzh() {
        return super.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzii zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzeq zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzjv zzk() {
        return super.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ zzai zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs, com.google.android.gms.measurement.internal.zzgu
    public final /* bridge */ /* synthetic */ Clock zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs, com.google.android.gms.measurement.internal.zzgu
    public final /* bridge */ /* synthetic */ Context zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ zzes zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ zzkr zzp() {
        return super.zzp();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs, com.google.android.gms.measurement.internal.zzgu
    public final /* bridge */ /* synthetic */ zzfv zzq() {
        return super.zzq();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs, com.google.android.gms.measurement.internal.zzgu
    public final /* bridge */ /* synthetic */ zzeu zzr() {
        return super.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ zzfg zzs() {
        return super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs
    public final /* bridge */ /* synthetic */ zzy zzt() {
        return super.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzgs, com.google.android.gms.measurement.internal.zzgu
    public final /* bridge */ /* synthetic */ zzx zzu() {
        return super.zzu();
    }
}
