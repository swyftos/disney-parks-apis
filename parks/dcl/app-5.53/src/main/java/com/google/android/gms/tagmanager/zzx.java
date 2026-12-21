package com.google.android.gms.tagmanager;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzx extends com.google.android.gms.internal.gtm.zzdj {
    private final ContainerHolder.ContainerAvailableListener zzaes;
    private final /* synthetic */ zzv zzaet;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzx(zzv zzvVar, ContainerHolder.ContainerAvailableListener containerAvailableListener, Looper looper) {
        super(looper);
        this.zzaet = zzvVar;
        this.zzaes = containerAvailableListener;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what == 1) {
            this.zzaes.onContainerAvailable(this.zzaet, (String) message.obj);
        } else {
            zzdi.zzav("Don't know how to handle this message.");
        }
    }
}
