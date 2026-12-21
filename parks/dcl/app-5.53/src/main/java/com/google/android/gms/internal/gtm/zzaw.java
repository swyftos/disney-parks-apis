package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzaw implements Runnable {
    private final /* synthetic */ zzce zzxh;
    private final /* synthetic */ zzav zzxi;

    zzaw(zzav zzavVar, zzce zzceVar) {
        this.zzxi = zzavVar;
        this.zzxh = zzceVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzxi.zzxe.isConnected()) {
            return;
        }
        this.zzxi.zzxe.zzr("Connected to service after a timeout");
        this.zzxi.zzxe.zza(this.zzxh);
    }
}
