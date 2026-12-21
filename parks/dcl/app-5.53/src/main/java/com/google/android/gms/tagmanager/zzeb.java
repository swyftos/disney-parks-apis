package com.google.android.gms.tagmanager;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@VisibleForTesting
@Instrumented
final class zzeb implements zzcb {
    private static final String zzxj = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' INTEGER NOT NULL, '%s' TEXT NOT NULL,'%s' INTEGER NOT NULL);", "gtm_hits", "hit_id", "hit_time", "hit_url", "hit_first_send_time");
    private final zzed zzaie;
    private volatile zzbe zzaif;
    private final zzcc zzaig;
    private final String zzaih;
    private long zzaii;
    private final int zzaij;
    private final Context zzrm;
    private Clock zzsd;

    zzeb(zzcc zzccVar, Context context) {
        this(zzccVar, context, "gtm_urls.db", 2000);
    }

    @VisibleForTesting
    private zzeb(zzcc zzccVar, Context context, String str, int i) {
        Context applicationContext = context.getApplicationContext();
        this.zzrm = applicationContext;
        this.zzaih = str;
        this.zzaig = zzccVar;
        this.zzsd = DefaultClock.getInstance();
        this.zzaie = new zzed(this, applicationContext, str);
        this.zzaif = new zzfu(applicationContext, new zzec(this));
        this.zzaii = 0L;
        this.zzaij = 2000;
    }

    @Override // com.google.android.gms.tagmanager.zzcb
    public final void zzb(long j, String str) {
        long jCurrentTimeMillis = this.zzsd.currentTimeMillis();
        if (jCurrentTimeMillis > this.zzaii + 86400000) {
            this.zzaii = jCurrentTimeMillis;
            SQLiteDatabase sQLiteDatabaseZzau = zzau("Error opening database for deleteStaleHits.");
            if (sQLiteDatabaseZzau != null) {
                SQLiteInstrumentation.delete(sQLiteDatabaseZzau, "gtm_hits", "HIT_TIME < ?", new String[]{Long.toString(this.zzsd.currentTimeMillis() - 2592000000L)});
                this.zzaig.zze(zziv() == 0);
            }
        }
        int iZziv = (zziv() - this.zzaij) + 1;
        if (iZziv > 0) {
            List<String> listZzz = zzz(iZziv);
            int size = listZzz.size();
            StringBuilder sb = new StringBuilder(51);
            sb.append("Store full, deleting ");
            sb.append(size);
            sb.append(" hits to make room.");
            zzdi.zzab(sb.toString());
            zza((String[]) listZzz.toArray(new String[0]));
        }
        SQLiteDatabase sQLiteDatabaseZzau2 = zzau("Error opening database for putHit");
        if (sQLiteDatabaseZzau2 != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("hit_time", Long.valueOf(j));
            contentValues.put("hit_url", str);
            contentValues.put("hit_first_send_time", (Integer) 0);
            try {
                SQLiteInstrumentation.insert(sQLiteDatabaseZzau2, "gtm_hits", (String) null, contentValues);
                this.zzaig.zze(false);
            } catch (SQLiteException unused) {
                zzdi.zzac("Error storing hit");
            }
        }
    }

    private final List<String> zzz(int i) {
        ArrayList arrayList = new ArrayList();
        if (i <= 0) {
            zzdi.zzac("Invalid maxHits specified. Skipping");
            return arrayList;
        }
        SQLiteDatabase sQLiteDatabaseZzau = zzau("Error opening database for peekHitIds.");
        if (sQLiteDatabaseZzau != null) {
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseZzau, "gtm_hits", new String[]{"hit_id"}, (String) null, (String[]) null, (String) null, (String) null, String.format("%s ASC", "hit_id"), Integer.toString(i));
                    if (cursorQuery.moveToFirst()) {
                        do {
                            arrayList.add(String.valueOf(cursorQuery.getLong(0)));
                        } while (cursorQuery.moveToNext());
                    }
                    cursorQuery.close();
                    return arrayList;
                } catch (SQLiteException e) {
                    String strValueOf = String.valueOf(e.getMessage());
                    zzdi.zzac(strValueOf.length() != 0 ? "Error in peekHits fetching hitIds: ".concat(strValueOf) : new String("Error in peekHits fetching hitIds: "));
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

    private final List<zzbw> zzaa(int i) {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase sQLiteDatabaseZzau = zzau("Error opening database for peekHits");
        if (sQLiteDatabaseZzau == null) {
            return arrayList;
        }
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseZzau, "gtm_hits", new String[]{"hit_id", "hit_time", "hit_first_send_time"}, (String) null, (String[]) null, (String) null, (String) null, String.format("%s ASC", "hit_id"), Integer.toString(40));
                ArrayList arrayList2 = new ArrayList();
                try {
                    int i2 = 0;
                    if (cursorQuery.moveToFirst()) {
                        do {
                            arrayList2.add(new zzbw(cursorQuery.getLong(0), cursorQuery.getLong(1), cursorQuery.getLong(2)));
                        } while (cursorQuery.moveToNext());
                    }
                    cursorQuery.close();
                    try {
                        try {
                            cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseZzau, "gtm_hits", new String[]{"hit_id", "hit_url"}, (String) null, (String[]) null, (String) null, (String) null, String.format("%s ASC", "hit_id"), Integer.toString(40));
                            if (cursorQuery.moveToFirst()) {
                                int i3 = 0;
                                do {
                                    if (((SQLiteCursor) cursorQuery).getWindow().getNumRows() > 0) {
                                        ((zzbw) arrayList2.get(i3)).zzbc(cursorQuery.getString(1));
                                    } else {
                                        zzdi.zzac(String.format("HitString for hitId %d too large.  Hit will be deleted.", Long.valueOf(((zzbw) arrayList2.get(i3)).zzih())));
                                    }
                                    i3++;
                                } while (cursorQuery.moveToNext());
                            }
                            cursorQuery.close();
                            return arrayList2;
                        } catch (SQLiteException e) {
                            String strValueOf = String.valueOf(e.getMessage());
                            zzdi.zzac(strValueOf.length() != 0 ? "Error in peekHits fetching hit url: ".concat(strValueOf) : new String("Error in peekHits fetching hit url: "));
                            ArrayList arrayList3 = new ArrayList();
                            int size = arrayList2.size();
                            boolean z = false;
                            while (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                zzbw zzbwVar = (zzbw) obj;
                                if (TextUtils.isEmpty(zzbwVar.zzij())) {
                                    if (z) {
                                        break;
                                    }
                                    z = true;
                                }
                                arrayList3.add(zzbwVar);
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return arrayList3;
                        }
                    } catch (Throwable th) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    arrayList = arrayList2;
                    String strValueOf2 = String.valueOf(e.getMessage());
                    zzdi.zzac(strValueOf2.length() != 0 ? "Error in peekHits fetching hitIds: ".concat(strValueOf2) : new String("Error in peekHits fetching hitIds: "));
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return arrayList;
                }
            } catch (SQLiteException e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th2;
        }
    }

    private final void zza(String[] strArr) {
        SQLiteDatabase sQLiteDatabaseZzau;
        if (strArr == null || strArr.length == 0 || (sQLiteDatabaseZzau = zzau("Error opening database for deleteHits.")) == null) {
            return;
        }
        try {
            SQLiteInstrumentation.delete(sQLiteDatabaseZzau, "gtm_hits", String.format("HIT_ID in (%s)", TextUtils.join(AnalyticsConstants.ANALYTICS_DELIMITER, Collections.nCopies(strArr.length, "?"))), strArr);
            this.zzaig.zze(zziv() == 0);
        } catch (SQLiteException unused) {
            zzdi.zzac("Error deleting hits");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zze(long j) {
        zza(new String[]{String.valueOf(j)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzb(long j, long j2) {
        SQLiteDatabase sQLiteDatabaseZzau = zzau("Error opening database for getNumStoredHits.");
        if (sQLiteDatabaseZzau == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("hit_first_send_time", Long.valueOf(j2));
        try {
            SQLiteInstrumentation.update(sQLiteDatabaseZzau, "gtm_hits", contentValues, "hit_id=?", new String[]{String.valueOf(j)});
        } catch (SQLiteException unused) {
            StringBuilder sb = new StringBuilder(69);
            sb.append("Error setting HIT_FIRST_DISPATCH_TIME for hitId: ");
            sb.append(j);
            zzdi.zzac(sb.toString());
            zze(j);
        }
    }

    private final int zziv() {
        SQLiteDatabase sQLiteDatabaseZzau = zzau("Error opening database for getNumStoredHits.");
        if (sQLiteDatabaseZzau == null) {
            return 0;
        }
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabaseZzau, "SELECT COUNT(*) from gtm_hits", (String[]) null);
                int i = cursorRawQuery.moveToFirst() ? (int) cursorRawQuery.getLong(0) : 0;
                cursorRawQuery.close();
                return i;
            } catch (SQLiteException unused) {
                zzdi.zzac("Error getting numStoredHits");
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

    private final int zziw() {
        SQLiteDatabase sQLiteDatabaseZzau = zzau("Error opening database for getNumStoredHits.");
        if (sQLiteDatabaseZzau == null) {
            return 0;
        }
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseZzau, "gtm_hits", new String[]{"hit_id", "hit_first_send_time"}, "hit_first_send_time=0", (String[]) null, (String) null, (String) null, (String) null);
                int count = cursorQuery.getCount();
                cursorQuery.close();
                return count;
            } catch (SQLiteException unused) {
                zzdi.zzac("Error getting num untried hits");
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return 0;
            }
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
    }

    @Override // com.google.android.gms.tagmanager.zzcb
    public final void dispatch() {
        zzdi.zzab("GTM Dispatch running...");
        if (this.zzaif.zzhy()) {
            List<zzbw> listZzaa = zzaa(40);
            if (listZzaa.isEmpty()) {
                zzdi.zzab("...nothing to dispatch");
                this.zzaig.zze(true);
            } else {
                this.zzaif.zzd(listZzaa);
                if (zziw() > 0) {
                    zzfn.zzjq().dispatch();
                }
            }
        }
    }

    private final SQLiteDatabase zzau(String str) {
        try {
            return this.zzaie.getWritableDatabase();
        } catch (SQLiteException unused) {
            zzdi.zzac(str);
            return null;
        }
    }
}
