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
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.util.Clock;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzev extends zzg {
    private final zzeu zza;
    private boolean zzb;

    zzev(zzgd zzgdVar) {
        super(zzgdVar);
        this.zza = new zzeu(this, zzn(), "google_app_measurement_local.db");
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    protected final boolean zzz() {
        return false;
    }

    public final void zzab() {
        int iDelete;
        zzb();
        zzd();
        try {
            SQLiteDatabase sQLiteDatabaseZzae = zzae();
            if (!(sQLiteDatabaseZzae instanceof SQLiteDatabase)) {
                iDelete = sQLiteDatabaseZzae.delete("messages", null, null);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseZzae;
                iDelete = SQLiteInstrumentation.delete(sQLiteDatabaseZzae, "messages", (String) null, (String[]) null);
            }
            if (iDelete > 0) {
                zzr().zzx().zza("Reset local analytics data. records", Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e) {
            zzr().zzf().zza("Error resetting local analytics data. error", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x015a  */
    /* JADX WARN: Code duplicated, block: B:105:0x015f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0179  */
    /* JADX WARN: Code duplicated, block: B:112:0x017e  */
    /* JADX WARN: Code duplicated, block: B:116:0x018b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0190  */
    /* JADX WARN: Code duplicated, block: B:128:0x0126 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a4 A[Catch: all -> 0x0069, SQLiteException -> 0x006c, SQLiteDatabaseLockedException -> 0x0070, SQLiteFullException -> 0x0074, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0069, blocks: (B:26:0x005e, B:28:0x0064, B:41:0x0085, B:43:0x00a4, B:46:0x00b0, B:48:0x00b5, B:50:0x00bf, B:52:0x00c7, B:61:0x00e3, B:63:0x00e7, B:65:0x00f1, B:64:0x00eb, B:45:0x00a9), top: B:126:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a9 A[Catch: all -> 0x0069, SQLiteException -> 0x006c, SQLiteDatabaseLockedException -> 0x0070, SQLiteFullException -> 0x00d9, TRY_ENTER, TryCatch #4 {all -> 0x0069, blocks: (B:26:0x005e, B:28:0x0064, B:41:0x0085, B:43:0x00a4, B:46:0x00b0, B:48:0x00b5, B:50:0x00bf, B:52:0x00c7, B:61:0x00e3, B:63:0x00e7, B:65:0x00f1, B:64:0x00eb, B:45:0x00a9), top: B:126:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b5 A[Catch: all -> 0x0069, SQLiteException -> 0x006c, SQLiteDatabaseLockedException -> 0x0070, SQLiteFullException -> 0x00d9, TRY_LEAVE, TryCatch #4 {all -> 0x0069, blocks: (B:26:0x005e, B:28:0x0064, B:41:0x0085, B:43:0x00a4, B:46:0x00b0, B:48:0x00b5, B:50:0x00bf, B:52:0x00c7, B:61:0x00e3, B:63:0x00e7, B:65:0x00f1, B:64:0x00eb, B:45:0x00a9), top: B:126:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00df  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e7 A[Catch: all -> 0x0069, SQLiteException -> 0x0102, SQLiteDatabaseLockedException -> 0x0104, SQLiteFullException -> 0x0106, TryCatch #3 {SQLiteDatabaseLockedException -> 0x0104, blocks: (B:50:0x00bf, B:52:0x00c7, B:61:0x00e3, B:63:0x00e7, B:65:0x00f1, B:64:0x00eb), top: B:124:0x00bf }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00eb A[Catch: all -> 0x0069, SQLiteException -> 0x0102, SQLiteDatabaseLockedException -> 0x0104, SQLiteFullException -> 0x0106, TryCatch #3 {SQLiteDatabaseLockedException -> 0x0104, blocks: (B:50:0x00bf, B:52:0x00c7, B:61:0x00e3, B:63:0x00e7, B:65:0x00f1, B:64:0x00eb), top: B:124:0x00bf }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:89:0x012c A[Catch: all -> 0x014b, TryCatch #6 {all -> 0x014b, blocks: (B:87:0x0126, B:89:0x012c, B:90:0x012f), top: B:128:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0142  */
    /* JADX WARN: Code duplicated, block: B:94:0x0147  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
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
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    private final boolean zza(int i, byte[] bArr) throws Throwable {
        SQLiteDatabase sQLiteDatabaseZzae;
        ?? r16;
        boolean z;
        ?? r10;
        ?? r17;
        Cursor cursorRawQuery;
        long j;
        long j2;
        String[] strArr;
        int iDelete;
        long j3;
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
            r7 = 0;
             = 0;
            r7 = 0;
            ?? r8 = 0;
            r7 = 0;
            SQLiteDatabase sQLiteDatabase = null;
            try {
                sQLiteDatabaseZzae = zzae();
                if (sQLiteDatabaseZzae == null) {
                    try {
                        this.zzb = true;
                        if (sQLiteDatabaseZzae != null) {
                            sQLiteDatabaseZzae.close();
                        }
                        return r2;
                    } catch (SQLiteFullException e) {
                        e = e;
                        r16 = r2;
                        try {
                            zzr().zzf().zza("Error writing entry; local database full", e);
                            this.zzb = true;
                            if (r7 != 0) {
                                r7.close();
                            }
                            if (sQLiteDatabaseZzae != null) {
                                sQLiteDatabaseZzae.close();
                            }
                            i2++;
                            r2 = r16;
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (SQLiteException e2) {
                        e = e2;
                        r17 = r2;
                        r10 = 0;
                        z = true;
                        sQLiteDatabase = sQLiteDatabaseZzae;
                        r10 = r10;
                        r16 = r17;
                        if (sQLiteDatabase != null) {
                            try {
                                if (sQLiteDatabase.inTransaction()) {
                                    sQLiteDatabase.endTransaction();
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                sQLiteDatabaseZzae = sQLiteDatabase;
                                r7 = r10;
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
                        if (r10 != 0) {
                            r10.close();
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
                            if (!(sQLiteDatabaseZzae instanceof SQLiteDatabase)) {
                                cursorRawQuery = sQLiteDatabaseZzae.rawQuery("select count(1) from messages", null);
                            } else {
                                SQLiteDatabase sQLiteDatabase2 = sQLiteDatabaseZzae;
                                cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabaseZzae, "select count(1) from messages", (String[]) null);
                            }
                            r10 = cursorRawQuery;
                            if (r10 != 0) {
                                try {
                                    try {
                                        try {
                                            if (r10.moveToFirst()) {
                                                j = r10.getLong(r2);
                                            } else {
                                                j = 0;
                                            }
                                            if (j >= 100000) {
                                                try {
                                                    zzr().zzf().zza("Data loss, local db full");
                                                    j2 = 100001 - j;
                                                    strArr = new String[1];
                                                    strArr[r2] = Long.toString(j2);
                                                    if (!(sQLiteDatabaseZzae instanceof SQLiteDatabase)) {
                                                        iDelete = sQLiteDatabaseZzae.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", strArr);
                                                    } else {
                                                        SQLiteDatabase sQLiteDatabase3 = sQLiteDatabaseZzae;
                                                        iDelete = SQLiteInstrumentation.delete(sQLiteDatabaseZzae, "messages", "rowid in (select rowid from messages order by rowid asc limit ?)", strArr);
                                                    }
                                                    j3 = iDelete;
                                                    if (j3 != j2) {
                                                        r17 = r2;
                                                        try {
                                                            try {
                                                                z = true;
                                                                try {
                                                                    zzr().zzf().zza("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j2 - j3));
                                                                    r17 = r17;
                                                                } catch (SQLiteFullException e3) {
                                                                    e = e3;
                                                                    r7 = r10;
                                                                    r16 = r17;
                                                                    zzr().zzf().zza("Error writing entry; local database full", e);
                                                                    this.zzb = true;
                                                                    if (r7 != 0) {
                                                                        r7.close();
                                                                    }
                                                                    if (sQLiteDatabaseZzae != null) {
                                                                        sQLiteDatabaseZzae.close();
                                                                    }
                                                                    i2++;
                                                                    r2 = r16;
                                                                } catch (SQLiteException e4) {
                                                                    e = e4;
                                                                    sQLiteDatabase = sQLiteDatabaseZzae;
                                                                    r10 = r10;
                                                                    r16 = r17;
                                                                    if (sQLiteDatabase != null) {
                                                                        if (sQLiteDatabase.inTransaction()) {
                                                                            sQLiteDatabase.endTransaction();
                                                                        }
                                                                    }
                                                                    zzr().zzf().zza("Error writing entry to local database", e);
                                                                    this.zzb = z;
                                                                    if (r10 != 0) {
                                                                        r10.close();
                                                                    }
                                                                    if (sQLiteDatabase != null) {
                                                                        sQLiteDatabase.close();
                                                                    }
                                                                    i2++;
                                                                    r2 = r16;
                                                                }
                                                            } catch (SQLiteDatabaseLockedException unused) {
                                                                r8 = r10;
                                                                r16 = r17;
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
                                                            r17 = r17;
                                                            r7 = r10;
                                                            r16 = r17;
                                                            zzr().zzf().zza("Error writing entry; local database full", e);
                                                            this.zzb = true;
                                                            if (r7 != 0) {
                                                                r7.close();
                                                            }
                                                            if (sQLiteDatabaseZzae != null) {
                                                                sQLiteDatabaseZzae.close();
                                                            }
                                                            i2++;
                                                            r2 = r16;
                                                        } catch (SQLiteException e6) {
                                                            e = e6;
                                                            r10 = r10;
                                                            r17 = r17;
                                                            z = true;
                                                            sQLiteDatabase = sQLiteDatabaseZzae;
                                                            r10 = r10;
                                                            r16 = r17;
                                                            if (sQLiteDatabase != null) {
                                                                if (sQLiteDatabase.inTransaction()) {
                                                                    sQLiteDatabase.endTransaction();
                                                                }
                                                            }
                                                            zzr().zzf().zza("Error writing entry to local database", e);
                                                            this.zzb = z;
                                                            if (r10 != 0) {
                                                                r10.close();
                                                            }
                                                            if (sQLiteDatabase != null) {
                                                                sQLiteDatabase.close();
                                                            }
                                                            i2++;
                                                            r2 = r16;
                                                        }
                                                    } else {
                                                        r17 = r2;
                                                        z = true;
                                                    }
                                                } catch (SQLiteFullException e7) {
                                                    e = e7;
                                                    r17 = r2;
                                                }
                                            } else {
                                                r17 = r2;
                                                z = true;
                                            }
                                            if (!(sQLiteDatabaseZzae instanceof SQLiteDatabase)) {
                                                sQLiteDatabaseZzae.insertOrThrow("messages", null, contentValues);
                                            } else {
                                                SQLiteDatabase sQLiteDatabase4 = sQLiteDatabaseZzae;
                                                SQLiteInstrumentation.insertOrThrow(sQLiteDatabaseZzae, "messages", (String) null, contentValues);
                                            }
                                            sQLiteDatabaseZzae.setTransactionSuccessful();
                                            sQLiteDatabaseZzae.endTransaction();
                                            if (r10 != 0) {
                                                r10.close();
                                            }
                                            if (sQLiteDatabaseZzae != null) {
                                                sQLiteDatabaseZzae.close();
                                            }
                                            return z;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            r7 = r10;
                                            if (r7 != 0) {
                                                r7.close();
                                            }
                                            if (sQLiteDatabaseZzae != null) {
                                                sQLiteDatabaseZzae.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteFullException e8) {
                                        e = e8;
                                        r17 = r2;
                                        r7 = r10;
                                        r16 = r17;
                                        zzr().zzf().zza("Error writing entry; local database full", e);
                                        this.zzb = true;
                                        if (r7 != 0) {
                                            r7.close();
                                        }
                                        if (sQLiteDatabaseZzae != null) {
                                            sQLiteDatabaseZzae.close();
                                        }
                                        i2++;
                                        r2 = r16;
                                    }
                                } catch (SQLiteDatabaseLockedException unused2) {
                                    r17 = r2;
                                    r8 = r10;
                                    r16 = r17;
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
                                    r10 = r10;
                                    z = true;
                                    sQLiteDatabase = sQLiteDatabaseZzae;
                                    r10 = r10;
                                    r16 = r17;
                                    if (sQLiteDatabase != null) {
                                        if (sQLiteDatabase.inTransaction()) {
                                            sQLiteDatabase.endTransaction();
                                        }
                                    }
                                    zzr().zzf().zza("Error writing entry to local database", e);
                                    this.zzb = z;
                                    if (r10 != 0) {
                                        r10.close();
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
                                    strArr = new String[1];
                                    strArr[r2] = Long.toString(j2);
                                    if (!(sQLiteDatabaseZzae instanceof SQLiteDatabase)) {
                                        iDelete = sQLiteDatabaseZzae.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", strArr);
                                    } else {
                                        SQLiteDatabase sQLiteDatabase5 = sQLiteDatabaseZzae;
                                        iDelete = SQLiteInstrumentation.delete(sQLiteDatabaseZzae, "messages", "rowid in (select rowid from messages order by rowid asc limit ?)", strArr);
                                    }
                                    j3 = iDelete;
                                    if (j3 != j2) {
                                        r17 = r2;
                                        z = true;
                                        zzr().zzf().zza("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j2 - j3));
                                        r17 = r17;
                                    } else {
                                        r17 = r2;
                                        z = true;
                                    }
                                } else {
                                    r17 = r2;
                                    z = true;
                                }
                                if (!(sQLiteDatabaseZzae instanceof SQLiteDatabase)) {
                                    sQLiteDatabaseZzae.insertOrThrow("messages", null, contentValues);
                                } else {
                                    SQLiteDatabase sQLiteDatabase6 = sQLiteDatabaseZzae;
                                    SQLiteInstrumentation.insertOrThrow(sQLiteDatabaseZzae, "messages", (String) null, contentValues);
                                }
                                sQLiteDatabaseZzae.setTransactionSuccessful();
                                sQLiteDatabaseZzae.endTransaction();
                                if (r10 != 0) {
                                    r10.close();
                                }
                                if (sQLiteDatabaseZzae != null) {
                                    sQLiteDatabaseZzae.close();
                                }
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
                        r17 = r2;
                        z = true;
                        r10 = 0;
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
                r10 = 0;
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
        ?? r18 = r2;
        zzr().zzx().zza("Failed to write entry to local database");
        return r18;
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

    public final boolean zza(zzkr zzkrVar) {
        Parcel parcelObtain = Parcel.obtain();
        zzkrVar.writeToParcel(parcelObtain, 0);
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
        byte[] bArrZza = zzkw.zza((Parcelable) zzwVar);
        if (bArrZza.length > 131072) {
            zzr().zzg().zza("Conditional user property too long for local database. Sending directly to service");
            return false;
        }
        return zza(2, bArrZza);
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01d4 A[Catch: all -> 0x0228, TryCatch #4 {all -> 0x0228, blocks: (B:31:0x0086, B:33:0x008c, B:35:0x009a, B:37:0x00ad, B:39:0x00b2, B:45:0x00c9, B:46:0x00cc, B:44:0x00c5, B:48:0x00cf, B:50:0x00e2, B:57:0x00fc, B:58:0x0100, B:59:0x0103, B:55:0x00f5, B:61:0x0106, B:63:0x0119, B:70:0x0133, B:71:0x0138, B:72:0x013b, B:68:0x012c, B:74:0x013e, B:75:0x014d, B:76:0x015c, B:78:0x016c, B:80:0x0178, B:82:0x017e, B:83:0x018b, B:79:0x0171, B:114:0x01ce, B:116:0x01d4, B:117:0x01d7, B:132:0x020b, B:124:0x01f5), top: B:151:0x01ce }] */
    /* JADX WARN: Code duplicated, block: B:119:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:121:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:127:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:129:0x0201  */
    /* JADX WARN: Code duplicated, block: B:134:0x021a  */
    /* JADX WARN: Code duplicated, block: B:136:0x021f  */
    /* JADX WARN: Code duplicated, block: B:141:0x022c  */
    /* JADX WARN: Code duplicated, block: B:143:0x0231  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r10v6, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r10v7, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r10v8, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v9, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r23v1, types: [java.util.List<com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable>] */
    /* JADX WARN: Type inference failed for: r23v10 */
    /* JADX WARN: Type inference failed for: r23v11 */
    /* JADX WARN: Type inference failed for: r23v12 */
    /* JADX WARN: Type inference failed for: r23v13 */
    /* JADX WARN: Type inference failed for: r23v14 */
    /* JADX WARN: Type inference failed for: r23v15 */
    /* JADX WARN: Type inference failed for: r23v16 */
    /* JADX WARN: Type inference failed for: r23v17 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r23v8 */
    /* JADX WARN: Type inference failed for: r23v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List<com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable>] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final List<AbstractSafeParcelable> zza(int i) throws Throwable {
        ?? Zzae;
        ?? r23;
        ?? Query;
        ?? r14;
        ?? r13;
        int iDelete;
        ?? r15;
        ?? r16;
        zzd();
        zzb();
        ?? r3 = 0;
        if (this.zzb) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (zzaf()) {
            int i2 = 5;
            int i3 = 0;
            while (i3 < 5) {
                try {
                    Zzae = zzae();
                    try {
                        if (Zzae == 0) {
                            this.zzb = true;
                            if (Zzae != 0) {
                                Zzae.close();
                            }
                            return r3;
                        }
                        try {
                            try {
                                Zzae.beginTransaction();
                                long jZza = zza((SQLiteDatabase) Zzae);
                                long j = -1;
                                if (jZza != -1) {
                                    r14 = new String[]{String.valueOf(jZza)};
                                    r13 = "rowid<?";
                                } else {
                                    ?? r17 = r3;
                                    r14 = r17;
                                    r13 = r17;
                                }
                                String[] strArr = new String[3];
                                strArr[0] = "rowid";
                                strArr[1] = "type";
                                r23 = r3;
                                try {
                                    strArr[2] = "entry";
                                    String string = Integer.toString(100);
                                    if (!(Zzae instanceof SQLiteDatabase)) {
                                        Query = Zzae.query("messages", strArr, r13, r14, null, null, "rowid asc", string);
                                    } else {
                                        Query = SQLiteInstrumentation.query((SQLiteDatabase) Zzae, "messages", strArr, (String) r13, (String[]) r14, (String) null, (String) null, "rowid asc", string);
                                    }
                                    while (Query.moveToNext()) {
                                        try {
                                            j = Query.getLong(0);
                                            int i4 = Query.getInt(1);
                                            byte[] blob = Query.getBlob(2);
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
                                                        zzkr zzkrVarCreateFromParcel = zzkr.CREATOR.createFromParcel(parcelObtain2);
                                                        parcelObtain2.recycle();
                                                        r15 = zzkrVarCreateFromParcel;
                                                    } catch (SafeParcelReader.ParseException unused2) {
                                                        zzr().zzf().zza("Failed to load user property from local database");
                                                        parcelObtain2.recycle();
                                                        r15 = r23;
                                                    }
                                                    if (r15 != 0) {
                                                        arrayList.add(r15);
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
                                                        zzw zzwVarCreateFromParcel = zzw.CREATOR.createFromParcel(parcelObtain3);
                                                        parcelObtain3.recycle();
                                                        r16 = zzwVarCreateFromParcel;
                                                    } catch (SafeParcelReader.ParseException unused3) {
                                                        zzr().zzf().zza("Failed to load conditional user property from local database");
                                                        parcelObtain3.recycle();
                                                        r16 = r23;
                                                    }
                                                    if (r16 != 0) {
                                                        arrayList.add(r16);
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
                                            if (Query != 0) {
                                                Query.close();
                                            }
                                            if (Zzae != 0) {
                                                Zzae.close();
                                            }
                                            i3++;
                                            r3 = r23;
                                        } catch (SQLiteFullException e) {
                                            e = e;
                                            zzr().zzf().zza("Error reading entries from local database", e);
                                            this.zzb = true;
                                            if (Query != 0) {
                                                Query.close();
                                            }
                                            if (Zzae != 0) {
                                                Zzae.close();
                                            }
                                            i3++;
                                            r3 = r23;
                                        } catch (SQLiteException e2) {
                                            e = e2;
                                            if (Zzae != 0) {
                                                try {
                                                    if (Zzae.inTransaction()) {
                                                        Zzae.endTransaction();
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    r3 = Query;
                                                    if (r3 != 0) {
                                                        r3.close();
                                                    }
                                                    if (Zzae != 0) {
                                                        Zzae.close();
                                                    }
                                                    throw th;
                                                }
                                            }
                                            zzr().zzf().zza("Error reading entries from local database", e);
                                            this.zzb = true;
                                            if (Query != 0) {
                                                Query.close();
                                            }
                                            if (Zzae != 0) {
                                                Zzae.close();
                                            }
                                            i3++;
                                            r3 = r23;
                                        }
                                    }
                                    String[] strArr2 = {Long.toString(j)};
                                    if (!(Zzae instanceof SQLiteDatabase)) {
                                        iDelete = Zzae.delete("messages", "rowid <= ?", strArr2);
                                    } else {
                                        iDelete = SQLiteInstrumentation.delete((SQLiteDatabase) Zzae, "messages", "rowid <= ?", strArr2);
                                    }
                                    if (iDelete < arrayList.size()) {
                                        zzr().zzf().zza("Fewer entries removed from local database than expected");
                                    }
                                    Zzae.setTransactionSuccessful();
                                    Zzae.endTransaction();
                                    if (Query != 0) {
                                        Query.close();
                                    }
                                    if (Zzae != 0) {
                                        Zzae.close();
                                    }
                                } catch (SQLiteDatabaseLockedException unused5) {
                                    Query = r23;
                                    SystemClock.sleep(i2);
                                    i2 += 20;
                                    if (Query != 0) {
                                        Query.close();
                                    }
                                    if (Zzae != 0) {
                                        Zzae.close();
                                    }
                                    i3++;
                                    r3 = r23;
                                } catch (SQLiteFullException e3) {
                                    e = e3;
                                    Query = r23;
                                    zzr().zzf().zza("Error reading entries from local database", e);
                                    this.zzb = true;
                                    if (Query != 0) {
                                        Query.close();
                                    }
                                    if (Zzae != 0) {
                                        Zzae.close();
                                    }
                                    i3++;
                                    r3 = r23;
                                } catch (SQLiteException e4) {
                                    e = e4;
                                    Query = r23;
                                    if (Zzae != 0) {
                                        if (Zzae.inTransaction()) {
                                            Zzae.endTransaction();
                                        }
                                    }
                                    zzr().zzf().zza("Error reading entries from local database", e);
                                    this.zzb = true;
                                    if (Query != 0) {
                                        Query.close();
                                    }
                                    if (Zzae != 0) {
                                        Zzae.close();
                                    }
                                    i3++;
                                    r3 = r23;
                                } catch (Throwable th5) {
                                    th = th5;
                                    r3 = r23;
                                    if (r3 != 0) {
                                        r3.close();
                                    }
                                    if (Zzae != 0) {
                                        Zzae.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        } catch (SQLiteDatabaseLockedException unused6) {
                            r23 = r3;
                        } catch (SQLiteFullException e5) {
                            e = e5;
                            r23 = r3;
                        } catch (SQLiteException e6) {
                            e = e6;
                            r23 = r3;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (SQLiteDatabaseLockedException unused7) {
                    r23 = r3;
                    Zzae = r23;
                    Query = Zzae;
                } catch (SQLiteFullException e7) {
                    e = e7;
                    r23 = r3;
                    Zzae = r23;
                    Query = Zzae;
                } catch (SQLiteException e8) {
                    e = e8;
                    r23 = r3;
                    Zzae = r23;
                    Query = Zzae;
                } catch (Throwable th8) {
                    th = th8;
                    Zzae = r3;
                }
            }
            ?? r24 = r3;
            zzr().zzi().zza("Failed to read events from database in reasonable time");
            return r24;
        }
        return arrayList;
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
                    String[] strArr = {Integer.toString(3)};
                    if (!(sQLiteDatabaseZzae instanceof SQLiteDatabase)) {
                        sQLiteDatabaseZzae.delete("messages", "type == ?", strArr);
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = sQLiteDatabaseZzae;
                        SQLiteInstrumentation.delete(sQLiteDatabaseZzae, "messages", "type == ?", strArr);
                    }
                    sQLiteDatabaseZzae.setTransactionSuccessful();
                    sQLiteDatabaseZzae.endTransaction();
                    if (sQLiteDatabaseZzae != null) {
                        sQLiteDatabaseZzae.close();
                    }
                    return true;
                } catch (SQLiteDatabaseLockedException unused) {
                    SystemClock.sleep(i);
                    i += 20;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            } catch (SQLiteFullException e) {
                zzr().zzf().zza("Error deleting app launch break from local database", e);
                this.zzb = true;
                if (0 != 0) {
                    sQLiteDatabase.close();
                }
            } catch (SQLiteException e2) {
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
            if (!(sQLiteDatabase instanceof SQLiteDatabase)) {
                cursorQuery = sQLiteDatabase.query("messages", strArr, "type=?", strArr2, null, null, "rowid desc", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            } else {
                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabase, "messages", strArr, "type=?", strArr2, (String) null, (String) null, "rowid desc", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            }
            cursor = cursorQuery;
            if (cursor.moveToFirst()) {
                return cursor.getLong(0);
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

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

    private final boolean zzaf() {
        return zzn().getDatabasePath("google_app_measurement_local.db").exists();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zza() {
        super.zza();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zzb() {
        super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zzc() {
        super.zzc();
    }

    @Override // com.google.android.gms.measurement.internal.zzd, com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zzd() {
        super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zza zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzhh zzf() {
        return super.zzf();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzes zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzis zzh() {
        return super.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzin zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzev zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzd
    public final /* bridge */ /* synthetic */ zzjw zzk() {
        return super.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzai zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ Clock zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ Context zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzex zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzkw zzp() {
        return super.zzp();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ zzfw zzq() {
        return super.zzq();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ zzez zzr() {
        return super.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzfl zzs() {
        return super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzy zzt() {
        return super.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ zzx zzu() {
        return super.zzu();
    }
}
