package com.snap.camerakit.internal;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yz extends ms1 {
    public final Handler a;
    public volatile boolean b;

    public yz(Handler handler) {
        this.a = handler;
    }

    @Override // com.snap.camerakit.internal.ms1
    public final gc0 b(Runnable runnable, long j, TimeUnit timeUnit) {
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        if (this.b) {
            return m16.INSTANCE;
        }
        Handler handler = this.a;
        ea0 ea0Var = new ea0(handler, runnable);
        Message messageObtain = Message.obtain(handler, ea0Var);
        messageObtain.obj = this;
        messageObtain.setAsynchronous(true);
        this.a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
        if (!this.b) {
            return ea0Var;
        }
        this.a.removeCallbacks(ea0Var);
        return m16.INSTANCE;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.b = true;
        this.a.removeCallbacksAndMessages(this);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.b;
    }
}
