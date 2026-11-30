package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes5.dex */
final class zzct implements zzbw {
    private final /* synthetic */ Runnable zzacj;
    private final /* synthetic */ zzcq zzack;

    zzct(zzcq zzcqVar, Runnable runnable) {
        this.zzack = zzcqVar;
        this.zzacj = runnable;
    }

    @Override // com.google.android.gms.internal.gtm.zzbw
    public final void zza(Throwable th) {
        this.zzack.handler.post(this.zzacj);
    }
}
