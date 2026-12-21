package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import androidx.collection.ArrayMap;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public final class zzch implements zzcl {
    private static final Map<Uri, zzch> zza = new ArrayMap();
    private static final String[] zzh = {"key", "value"};
    private final ContentResolver zzb;
    private final Uri zzc;
    private final ContentObserver zzd;
    private final Object zze;
    private volatile Map<String, String> zzf;
    private final List<zzcm> zzg;

    private zzch(ContentResolver contentResolver, Uri uri) {
        zzcj zzcjVar = new zzcj(this, null);
        this.zzd = zzcjVar;
        this.zze = new Object();
        this.zzg = new ArrayList();
        this.zzb = contentResolver;
        this.zzc = uri;
        contentResolver.registerContentObserver(uri, false, zzcjVar);
    }

    public static zzch zza(ContentResolver contentResolver, Uri uri) {
        zzch zzchVar;
        synchronized (zzch.class) {
            Map<Uri, zzch> map = zza;
            zzchVar = map.get(uri);
            if (zzchVar == null) {
                try {
                    zzch zzchVar2 = new zzch(contentResolver, uri);
                    try {
                        map.put(uri, zzchVar2);
                    } catch (SecurityException unused) {
                    }
                    zzchVar = zzchVar2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return zzchVar;
    }

    public final Map<String, String> zza() {
        Map<String, String> mapZze = this.zzf;
        if (mapZze == null) {
            synchronized (this.zze) {
                try {
                    mapZze = this.zzf;
                    if (mapZze == null) {
                        mapZze = zze();
                        this.zzf = mapZze;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mapZze != null ? mapZze : Collections.EMPTY_MAP;
    }

    public final void zzb() {
        synchronized (this.zze) {
            this.zzf = null;
            zzcv.zza();
        }
        synchronized (this) {
            try {
                Iterator<zzcm> it = this.zzg.iterator();
                while (it.hasNext()) {
                    it.next().zza();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final Map<String, String> zze() {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return (Map) zzco.zza(new zzcn(this) { // from class: com.google.android.gms.internal.measurement.zzck
                private final zzch zza;

                {
                    this.zza = this;
                }

                @Override // com.google.android.gms.internal.measurement.zzcn
                public final Object zza() {
                    return this.zza.zzd();
                }
            });
        } catch (SQLiteException | IllegalStateException | SecurityException unused) {
            LogInstrumentation.e("ConfigurationContentLoader", "PhenotypeFlag unable to load ContentProvider, using default values");
            return null;
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    static synchronized void zzc() {
        try {
            for (zzch zzchVar : zza.values()) {
                zzchVar.zzb.unregisterContentObserver(zzchVar.zzd);
            }
            zza.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcl
    public final /* synthetic */ Object zza(String str) {
        return zza().get(str);
    }

    final /* synthetic */ Map zzd() {
        ArrayMap map;
        Cursor cursorQuery = this.zzb.query(this.zzc, zzh, null, null, null);
        if (cursorQuery == null) {
            return Collections.EMPTY_MAP;
        }
        try {
            int count = cursorQuery.getCount();
            if (count == 0) {
                return Collections.EMPTY_MAP;
            }
            if (count <= 256) {
                map = new ArrayMap(count);
            } else {
                map = new HashMap(count, 1.0f);
            }
            while (cursorQuery.moveToNext()) {
                map.put(cursorQuery.getString(0), cursorQuery.getString(1));
            }
            return map;
        } finally {
            cursorQuery.close();
        }
    }
}
