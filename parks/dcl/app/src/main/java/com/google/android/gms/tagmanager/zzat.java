package com.google.android.gms.tagmanager;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.newrelic.agent.android.tracing.ActivityTrace;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
final class zzat implements DataLayer.zzc {
    private static final String zzafx = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' STRING NOT NULL, '%s' BLOB NOT NULL, '%s' INTEGER NOT NULL);", "datalayer", AnalyticsConstants.EventDataKeys.Identity.VisitorID.ID, "key", "value", "expires");
    private final Executor zzafy;
    private zzax zzafz;
    private int zzaga;
    private final Context zzrm;
    private Clock zzsd;

    public zzat(Context context) {
        this(context, DefaultClock.getInstance(), "google_tagmanager.db", ActivityTrace.MAX_TRACES, com.google.android.gms.internal.gtm.zzdf.zzgp().zzr(com.google.android.gms.internal.gtm.zzdi.zzadg));
    }

    @VisibleForTesting
    private zzat(Context context, Clock clock, String str, int i, Executor executor) {
        this.zzrm = context;
        this.zzsd = clock;
        this.zzaga = ActivityTrace.MAX_TRACES;
        this.zzafy = executor;
        this.zzafz = new zzax(this, context, str);
    }

    @Override // com.google.android.gms.tagmanager.DataLayer.zzc
    public final void zza(List<DataLayer.zza> list, long j) {
        ArrayList arrayList = new ArrayList();
        for (DataLayer.zza zzaVar : list) {
            arrayList.add(new zzay(zzaVar.mKey, zzf(zzaVar.mValue)));
        }
        this.zzafy.execute(new zzau(this, arrayList, j));
    }

    @Override // com.google.android.gms.tagmanager.DataLayer.zzc
    public final void zza(zzaq zzaqVar) {
        this.zzafy.execute(new zzav(this, zzaqVar));
    }

    @Override // com.google.android.gms.tagmanager.DataLayer.zzc
    public final void zzas(String str) {
        this.zzafy.execute(new zzaw(this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DataLayer.zza> zzht() {
        try {
            zzl(this.zzsd.currentTimeMillis());
            List<zzay> listZzhu = zzhu();
            ArrayList arrayList = new ArrayList();
            for (zzay zzayVar : listZzhu) {
                arrayList.add(new DataLayer.zza(zzayVar.zzagg, zza(zzayVar.zzagh)));
            }
            zzhw();
            return arrayList;
        } catch (Throwable th) {
            zzhw();
            throw th;
        }
    }

    private static Object zza(byte[] bArr) throws Throwable {
        ObjectInputStream objectInputStream;
        Throwable th;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                Object object = objectInputStream.readObject();
                try {
                    objectInputStream.close();
                    byteArrayInputStream.close();
                } catch (IOException unused) {
                }
                return object;
            } catch (IOException unused2) {
                if (objectInputStream != null) {
                    try {
                        objectInputStream.close();
                    } catch (IOException unused3) {
                        return null;
                    }
                }
                byteArrayInputStream.close();
                return null;
            } catch (ClassNotFoundException unused4) {
                if (objectInputStream != null) {
                    try {
                        objectInputStream.close();
                    } catch (IOException unused5) {
                        return null;
                    }
                }
                byteArrayInputStream.close();
                return null;
            } catch (Throwable th2) {
                th = th2;
                if (objectInputStream != null) {
                    try {
                        objectInputStream.close();
                    } catch (IOException unused6) {
                        throw th;
                    }
                }
                byteArrayInputStream.close();
                throw th;
            }
        } catch (IOException unused7) {
            objectInputStream = null;
        } catch (ClassNotFoundException unused8) {
            objectInputStream = null;
        } catch (Throwable th3) {
            objectInputStream = null;
            th = th3;
        }
    }

    private static byte[] zzf(Object obj) throws Throwable {
        ObjectOutputStream objectOutputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream2 = null;
        try {
            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeObject(obj);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    objectOutputStream.close();
                    byteArrayOutputStream.close();
                } catch (IOException unused) {
                }
                return byteArray;
            } catch (IOException unused2) {
                if (objectOutputStream != null) {
                    try {
                        objectOutputStream.close();
                    } catch (IOException unused3) {
                        return null;
                    }
                }
                byteArrayOutputStream.close();
                return null;
            } catch (Throwable th) {
                th = th;
                objectOutputStream2 = objectOutputStream;
                if (objectOutputStream2 != null) {
                    try {
                        objectOutputStream2.close();
                    } catch (IOException unused4) {
                        throw th;
                    }
                }
                byteArrayOutputStream.close();
                throw th;
            }
        } catch (IOException unused5) {
            objectOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x0090 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:3:0x0001, B:5:0x0018, B:7:0x0046, B:10:0x004a, B:12:0x0052, B:13:0x006b, B:17:0x0073, B:19:0x0083, B:21:0x008d, B:20:0x0088, B:22:0x0090, B:24:0x0099, B:25:0x009d, B:27:0x00a3), top: B:38:0x0001, outer: #1, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0099 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:3:0x0001, B:5:0x0018, B:7:0x0046, B:10:0x004a, B:12:0x0052, B:13:0x006b, B:17:0x0073, B:19:0x0083, B:21:0x008d, B:20:0x0088, B:22:0x0090, B:24:0x0099, B:25:0x009d, B:27:0x00a3), top: B:38:0x0001, outer: #1, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00a3 A[Catch: all -> 0x0071, LOOP:0: B:25:0x009d->B:27:0x00a3, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x0071, blocks: (B:3:0x0001, B:5:0x0018, B:7:0x0046, B:10:0x004a, B:12:0x0052, B:13:0x006b, B:17:0x0073, B:19:0x0083, B:21:0x008d, B:20:0x0088, B:22:0x0090, B:24:0x0099, B:25:0x009d, B:27:0x00a3), top: B:38:0x0001, outer: #1, inners: #2 }] */
    public final synchronized void zzb(List<zzay> list, long j) {
        long j2;
        SQLiteDatabase sQLiteDatabaseZzau;
        SQLiteDatabase sQLiteDatabaseZzau2;
        try {
            long jCurrentTimeMillis = this.zzsd.currentTimeMillis();
            zzl(jCurrentTimeMillis);
            int iZzhv = (zzhv() - this.zzaga) + list.size();
            if (iZzhv > 0) {
                List<String> listZzu = zzu(iZzhv);
                int size = listZzu.size();
                StringBuilder sb = new StringBuilder(64);
                sb.append("DataLayer store full, deleting ");
                sb.append(size);
                sb.append(" entries to make room.");
                zzdi.zzaw(sb.toString());
                String[] strArr = (String[]) listZzu.toArray(new String[0]);
                if (strArr != null && strArr.length != 0 && (sQLiteDatabaseZzau2 = zzau("Error opening database for deleteEntries.")) != null) {
                    try {
                        SQLiteInstrumentation.delete(sQLiteDatabaseZzau2, "datalayer", String.format("%s in (%s)", AnalyticsConstants.EventDataKeys.Identity.VisitorID.ID, TextUtils.join(com.go.disney.disneycruise.athome.utils.AnalyticsConstants.ANALYTICS_DELIMITER, Collections.nCopies(strArr.length, "?"))), strArr);
                    } catch (SQLiteException unused) {
                        String strValueOf = String.valueOf(Arrays.toString(strArr));
                        zzdi.zzac(strValueOf.length() != 0 ? "Error deleting entries ".concat(strValueOf) : new String("Error deleting entries "));
                    }
                    j2 = jCurrentTimeMillis + j;
                    sQLiteDatabaseZzau = zzau("Error opening database for writeEntryToDatabase.");
                    if (sQLiteDatabaseZzau != null) {
                        for (zzay zzayVar : list) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("expires", Long.valueOf(j2));
                            contentValues.put("key", zzayVar.zzagg);
                            contentValues.put("value", zzayVar.zzagh);
                            SQLiteInstrumentation.insert(sQLiteDatabaseZzau, "datalayer", null, contentValues);
                        }
                    }
                    zzhw();
                } else {
                    j2 = jCurrentTimeMillis + j;
                    sQLiteDatabaseZzau = zzau("Error opening database for writeEntryToDatabase.");
                    if (sQLiteDatabaseZzau != null) {
                        while (r10.hasNext()) {
                            ContentValues contentValues2 = new ContentValues();
                            contentValues2.put("expires", Long.valueOf(j2));
                            contentValues2.put("key", zzayVar.zzagg);
                            contentValues2.put("value", zzayVar.zzagh);
                            SQLiteInstrumentation.insert(sQLiteDatabaseZzau, "datalayer", null, contentValues2);
                        }
                    }
                    zzhw();
                }
            } else {
                j2 = jCurrentTimeMillis + j;
                sQLiteDatabaseZzau = zzau("Error opening database for writeEntryToDatabase.");
                if (sQLiteDatabaseZzau != null) {
                    while (r10.hasNext()) {
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("expires", Long.valueOf(j2));
                        contentValues3.put("key", zzayVar.zzagg);
                        contentValues3.put("value", zzayVar.zzagh);
                        SQLiteInstrumentation.insert(sQLiteDatabaseZzau, "datalayer", null, contentValues3);
                    }
                }
                zzhw();
            }
        } catch (Throwable th) {
            zzhw();
            throw th;
        }
        throw th;
    }

    private final List<zzay> zzhu() {
        SQLiteDatabase sQLiteDatabaseZzau = zzau("Error opening database for loadSerialized.");
        ArrayList arrayList = new ArrayList();
        if (sQLiteDatabaseZzau == null) {
            return arrayList;
        }
        Cursor cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseZzau, "datalayer", new String[]{"key", "value"}, null, null, null, null, AnalyticsConstants.EventDataKeys.Identity.VisitorID.ID, null);
        while (cursorQuery.moveToNext()) {
            try {
                arrayList.add(new zzay(cursorQuery.getString(0), cursorQuery.getBlob(1)));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzat(String str) {
        SQLiteDatabase sQLiteDatabaseZzau = zzau("Error opening database for clearKeysWithPrefix.");
        if (sQLiteDatabaseZzau == null) {
            return;
        }
        try {
            int iDelete = SQLiteInstrumentation.delete(sQLiteDatabaseZzau, "datalayer", "key = ? OR key LIKE ?", new String[]{str, String.valueOf(str).concat(".%")});
            StringBuilder sb = new StringBuilder(25);
            sb.append("Cleared ");
            sb.append(iDelete);
            sb.append(" items");
            zzdi.zzab(sb.toString());
        } catch (SQLiteException e) {
            String strValueOf = String.valueOf(e);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 44 + strValueOf.length());
            sb2.append("Error deleting entries with key prefix: ");
            sb2.append(str);
            sb2.append(" (");
            sb2.append(strValueOf);
            sb2.append(").");
            zzdi.zzac(sb2.toString());
        } finally {
            zzhw();
        }
    }

    private final void zzl(long j) {
        SQLiteDatabase sQLiteDatabaseZzau = zzau("Error opening database for deleteOlderThan.");
        if (sQLiteDatabaseZzau == null) {
            return;
        }
        try {
            int iDelete = SQLiteInstrumentation.delete(sQLiteDatabaseZzau, "datalayer", "expires <= ?", new String[]{Long.toString(j)});
            StringBuilder sb = new StringBuilder(33);
            sb.append("Deleted ");
            sb.append(iDelete);
            sb.append(" expired items");
            zzdi.zzab(sb.toString());
        } catch (SQLiteException unused) {
            zzdi.zzac("Error deleting old entries.");
        }
    }

    private final List<String> zzu(int i) {
        ArrayList arrayList = new ArrayList();
        if (i <= 0) {
            zzdi.zzac("Invalid maxEntries specified. Skipping.");
            return arrayList;
        }
        SQLiteDatabase sQLiteDatabaseZzau = zzau("Error opening database for peekEntryIds.");
        if (sQLiteDatabaseZzau != null) {
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseZzau, "datalayer", new String[]{AnalyticsConstants.EventDataKeys.Identity.VisitorID.ID}, null, null, null, null, String.format("%s ASC", AnalyticsConstants.EventDataKeys.Identity.VisitorID.ID), Integer.toString(i));
                    if (cursorQuery.moveToFirst()) {
                        do {
                            arrayList.add(String.valueOf(cursorQuery.getLong(0)));
                        } while (cursorQuery.moveToNext());
                    }
                    cursorQuery.close();
                    return arrayList;
                } catch (SQLiteException e) {
                    String strValueOf = String.valueOf(e.getMessage());
                    zzdi.zzac(strValueOf.length() != 0 ? "Error in peekEntries fetching entryIds: ".concat(strValueOf) : new String("Error in peekEntries fetching entryIds: "));
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return arrayList;
                }
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                cursorQuery.close();
                throw th;
            }
        }
        return arrayList;
    }

    private final int zzhv() {
        SQLiteDatabase sQLiteDatabaseZzau = zzau("Error opening database for getNumStoredEntries.");
        if (sQLiteDatabaseZzau == null) {
            return 0;
        }
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabaseZzau, "SELECT COUNT(*) from datalayer", null);
                int i = cursorRawQuery.moveToFirst() ? (int) cursorRawQuery.getLong(0) : 0;
                cursorRawQuery.close();
                return i;
            } catch (SQLiteException unused) {
                zzdi.zzac("Error getting numStoredEntries");
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return 0;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    private final SQLiteDatabase zzau(String str) {
        try {
            return this.zzafz.getWritableDatabase();
        } catch (SQLiteException unused) {
            zzdi.zzac(str);
            return null;
        }
    }

    private final void zzhw() {
        try {
            this.zzafz.close();
        } catch (SQLiteException unused) {
        }
    }
}
