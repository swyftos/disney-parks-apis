package com.snap.camerakit.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f62 extends BroadcastReceiver implements Runnable {
    public final ju1 a;
    public final Handler b;
    public final /* synthetic */ zf2 c;

    public f62(zf2 zf2Var, Handler handler, ju1 ju1Var) {
        this.c = zf2Var;
        this.b = handler;
        this.a = ju1Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c.c) {
            this.a.a.n(-1, 3, false);
        }
    }
}
