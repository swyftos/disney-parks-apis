package com.google.android.gms.tagmanager;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzau implements Runnable {
    private final /* synthetic */ List zzagb;
    private final /* synthetic */ long zzagc;
    private final /* synthetic */ zzat zzagd;

    zzau(zzat zzatVar, List list, long j) {
        this.zzagd = zzatVar;
        this.zzagb = list;
        this.zzagc = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzagd.zzb(this.zzagb, this.zzagc);
    }
}
