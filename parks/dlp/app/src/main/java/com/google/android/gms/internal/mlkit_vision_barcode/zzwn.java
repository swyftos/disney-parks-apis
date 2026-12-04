package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes3.dex */
public final /* synthetic */ class zzwn implements Runnable {
    public final /* synthetic */ zzwp zza;
    public final /* synthetic */ zzrc zzb;
    public final /* synthetic */ Object zzc;
    public final /* synthetic */ long zzd;
    public final /* synthetic */ com.google.mlkit.vision.barcode.internal.zzk zze;

    public /* synthetic */ zzwn(zzwp zzwpVar, zzrc zzrcVar, Object obj, long j, com.google.mlkit.vision.barcode.internal.zzk zzkVar) {
        this.zza = zzwpVar;
        this.zzb = zzrcVar;
        this.zzc = obj;
        this.zzd = j;
        this.zze = zzkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzh(this.zzb, this.zzc, this.zzd, this.zze);
    }
}
