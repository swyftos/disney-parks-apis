package com.google.android.gms.internal.gtm;

import android.content.ComponentName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzax implements Runnable {
    private final /* synthetic */ ComponentName val$name;
    private final /* synthetic */ zzav zzxi;

    zzax(zzav zzavVar, ComponentName componentName) {
        this.zzxi = zzavVar;
        this.val$name = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzxi.zzxe.onServiceDisconnected(this.val$name);
    }
}
