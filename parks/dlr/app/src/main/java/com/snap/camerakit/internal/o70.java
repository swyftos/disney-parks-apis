package com.snap.camerakit.internal;

import android.os.Handler;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o70 extends y22 {
    public final Handler c;
    public final l2 d;

    public o70(Handler handler, l2 l2Var) {
        this.c = handler;
        this.d = l2Var;
    }

    @Override // com.snap.camerakit.internal.y22
    public final gc0 b(Runnable runnable, long j, TimeUnit timeUnit) {
        vc0.j(runnable, "run");
        vc0.j(timeUnit, "unit");
        l2 l2Var = this.d;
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
        Handler handler = this.c;
        ex exVar = new ex(handler, runnableC);
        handler.postDelayed(exVar, Math.max(0L, timeUnit.toMillis(j)));
        return exVar;
    }

    @Override // com.snap.camerakit.internal.y22
    public final ms1 k() {
        return new pm(this.c, this.d);
    }
}
