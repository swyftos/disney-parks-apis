package com.google.android.gms.internal.mlkit_common;

import com.disney.wdpro.virtualqueue.couchbase.dto.model.CommonData;

/* JADX INFO: loaded from: classes30.dex */
public abstract class zzsb {
    public static zzsa zzd(String str) {
        zzrs zzrsVar = new zzrs();
        zzrsVar.zzc(CommonData.KEY);
        zzrsVar.zza(true);
        zzrsVar.zzb(1);
        return zzrsVar;
    }

    public abstract int zza();

    public abstract String zzb();

    public abstract boolean zzc();
}
