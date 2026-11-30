package com.google.android.gms.internal.mlkit_common;

import com.disney.wdpro.virtualqueue.couchbase.dto.model.CommonData;

/* JADX INFO: loaded from: classes30.dex */
public final class zzss {
    private static zzsr zza;

    public static synchronized zzsh zza(zzsb zzsbVar) {
        try {
            if (zza == null) {
                zza = new zzsr(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (zzsh) zza.get(zzsbVar);
    }

    public static synchronized zzsh zzb(String str) {
        return zza(zzsb.zzd(CommonData.KEY).zzd());
    }
}
