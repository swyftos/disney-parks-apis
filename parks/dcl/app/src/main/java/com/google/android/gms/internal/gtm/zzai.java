package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes5.dex */
final class zzai implements Runnable {
    private final /* synthetic */ zzae zzvw;
    private final /* synthetic */ zzcd zzwa;

    zzai(zzae zzaeVar, zzcd zzcdVar) {
        this.zzvw = zzaeVar;
        this.zzwa = zzcdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzvw.zzvu.zza(this.zzwa);
    }
}
