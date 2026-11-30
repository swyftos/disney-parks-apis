package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes5.dex */
final class zzaf implements Runnable {
    private final /* synthetic */ int zzvv;
    private final /* synthetic */ zzae zzvw;

    zzaf(zzae zzaeVar, int i) {
        this.zzvw = zzaeVar;
        this.zzvv = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzvw.zzvu.zzg(((long) this.zzvv) * 1000);
    }
}
