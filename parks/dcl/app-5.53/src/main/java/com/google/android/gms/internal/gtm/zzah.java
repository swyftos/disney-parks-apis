package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzah implements Runnable {
    private final /* synthetic */ zzae zzvw;
    private final /* synthetic */ String zzvy;
    private final /* synthetic */ Runnable zzvz;

    zzah(zzae zzaeVar, String str, Runnable runnable) {
        this.zzvw = zzaeVar;
        this.zzvy = str;
        this.zzvz = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzvw.zzvu.zzy(this.zzvy);
        Runnable runnable = this.zzvz;
        if (runnable != null) {
            runnable.run();
        }
    }
}
