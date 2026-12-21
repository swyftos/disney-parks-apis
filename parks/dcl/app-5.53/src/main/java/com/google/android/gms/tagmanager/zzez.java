package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.gtm.zzop;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzez implements Runnable {
    private final /* synthetic */ zzex zzajn;
    private final /* synthetic */ zzop zzajo;

    zzez(zzex zzexVar, zzop zzopVar) {
        this.zzajn = zzexVar;
        this.zzajo = zzopVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzajn.zzb(this.zzajo);
    }
}
