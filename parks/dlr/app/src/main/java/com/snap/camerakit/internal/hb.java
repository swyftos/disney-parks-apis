package com.snap.camerakit.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hb extends Handler {
    public final /* synthetic */ iw a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb(iw iwVar, Looper looper) {
        super(looper);
        this.a = iwVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        iw.d(this.a, message);
    }
}
