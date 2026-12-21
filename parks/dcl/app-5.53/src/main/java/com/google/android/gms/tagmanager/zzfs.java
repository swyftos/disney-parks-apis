package com.google.android.gms.tagmanager;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzfs implements Handler.Callback {
    private final /* synthetic */ zzfr zzala;

    zzfs(zzfr zzfrVar) {
        this.zzala = zzfrVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (1 == message.what && zzfn.zzakn.equals(message.obj)) {
            this.zzala.zzakz.dispatch();
            if (!this.zzala.zzakz.isPowerSaveMode()) {
                zzfr zzfrVar = this.zzala;
                zzfrVar.zzh(zzfrVar.zzakz.zzakr);
            }
        }
        return true;
    }
}
