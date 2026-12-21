package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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
