package com.snap.camerakit.internal;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wr2 extends ec2 implements hx {
    public final /* synthetic */ v13 b;
    public final /* synthetic */ Handler c;
    public final /* synthetic */ CopyOnWriteArrayList d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr2(v13 v13Var, Handler handler, CopyOnWriteArrayList copyOnWriteArrayList) {
        super(1);
        this.b = v13Var;
        this.c = handler;
        this.d = copyOnWriteArrayList;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        Runnable runnable = (Runnable) obj;
        vc0.j(runnable, "runnable");
        if (this.b.a.o() || !this.c.post(runnable)) {
            this.d.add(runnable);
        }
        return u92.a;
    }
}
