package com.google.android.gms.internal.mlkit_common;

import com.google.mlkit.common.sdkinternal.ModelType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public abstract class zzsj {
    public static zzsi zzh() {
        zzrv zzrvVar = new zzrv();
        zzrvVar.zzg("NA");
        zzrvVar.zzf(false);
        zzrvVar.zze(false);
        zzrvVar.zzd(ModelType.UNKNOWN);
        zzrvVar.zzb(zzmu.NO_ERROR);
        zzrvVar.zza(zzna.UNKNOWN_STATUS);
        zzrvVar.zzc(0);
        return zzrvVar;
    }

    public abstract int zza();

    public abstract ModelType zzb();

    public abstract zzmu zzc();

    public abstract zzna zzd();

    public abstract String zze();

    public abstract boolean zzf();

    public abstract boolean zzg();
}
