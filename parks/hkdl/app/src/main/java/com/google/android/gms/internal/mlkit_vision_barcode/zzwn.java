package com.google.android.gms.internal.mlkit_vision_barcode;

import nd0.k;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final /* synthetic */ class zzwn implements Runnable {
    public final /* synthetic */ zzwp zza;
    public final /* synthetic */ zzrc zzb;
    public final /* synthetic */ Object zzc;
    public final /* synthetic */ long zzd;
    public final /* synthetic */ k zze;

    public /* synthetic */ zzwn(zzwp zzwpVar, zzrc zzrcVar, Object obj, long j, k kVar) {
        this.zza = zzwpVar;
        this.zzb = zzrcVar;
        this.zzc = obj;
        this.zzd = j;
        this.zze = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzh(this.zzb, this.zzc, this.zzd, this.zze);
    }
}
