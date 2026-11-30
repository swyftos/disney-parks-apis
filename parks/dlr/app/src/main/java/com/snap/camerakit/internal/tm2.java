package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tm2 implements j73 {
    public final j73 a;
    public final nj1 b;
    public final j95 c;
    public final AtomicBoolean d;

    public tm2(j73 j73Var, nj1 nj1Var) {
        vc0.j(j73Var, "delegate");
        this.a = j73Var;
        this.b = nj1Var;
        this.c = gc0.i(new jz4() { // from class: com.snap.camerakit.internal.sm2
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                tm2.b(this.a);
            }
        });
        this.d = new AtomicBoolean(false);
    }

    public static final void b(tm2 tm2Var) {
        vc0.j(tm2Var, "this$0");
        if (tm2Var.d.compareAndSet(false, true)) {
            tm2Var.a.a();
        }
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a() {
        this.b.c(this.c);
        if (this.d.compareAndSet(false, true)) {
            this.a.a();
        }
    }

    @Override // com.snap.camerakit.internal.j73
    public final void c(gc0 gc0Var) {
        vc0.j(gc0Var, "d");
        this.b.a(this.c);
        this.a.c(gc0Var);
    }

    @Override // com.snap.camerakit.internal.j73
    public final void a(Throwable th) {
        vc0.j(th, "e");
        this.b.c(this.c);
        this.a.a(th);
    }
}
