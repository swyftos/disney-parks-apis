package com.snap.camerakit.internal;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pm extends ms1 {
    public final Handler a;
    public final l2 b;
    public volatile boolean c;

    public pm(Handler handler, l2 l2Var) {
        this.a = handler;
        this.b = l2Var;
    }

    @Override // com.snap.camerakit.internal.ms1
    public final gc0 b(Runnable runnable, long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "unit");
        if (this.c) {
            m16 m16Var = m16.INSTANCE;
            vc0.i(m16Var, "disposed()");
            return m16Var;
        }
        l2 l2Var = this.b;
        if (!(runnable instanceof kh0)) {
            if (runnable instanceof j24) {
                Runnable runnable2 = ((j24) runnable).a;
                if (runnable2 instanceof kh0) {
                    l2Var = ((kh0) runnable2).b;
                }
            }
            runnable = new kh0(runnable, l2Var);
        }
        Runnable runnableC = ud0.c(runnable);
        Handler handler = this.a;
        ex exVar = new ex(handler, runnableC);
        Message messageObtain = Message.obtain(handler, exVar);
        messageObtain.obj = this;
        t4.m.a(messageObtain, true);
        this.a.sendMessageDelayed(messageObtain, Math.max(0L, timeUnit.toMillis(j)));
        if (!this.c) {
            return exVar;
        }
        this.a.removeCallbacks(exVar);
        m16 m16Var2 = m16.INSTANCE;
        vc0.i(m16Var2, "disposed()");
        return m16Var2;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.c = true;
        this.a.removeCallbacksAndMessages(this);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c;
    }
}
