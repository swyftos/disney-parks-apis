package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class au extends ga0 implements gc0, ik3 {
    public final AtomicInteger a;
    public final jz0 b;
    public final yf3 c;
    public volatile boolean d;
    public volatile boolean e;
    public final ia1 f;
    public final bd4 g;
    public gc0 h;
    public nj i;
    public Collection j;

    public au(jz0 jz0Var, ia1 ia1Var, bd4 bd4Var) {
        yf3 yf3Var = new yf3();
        this.a = new AtomicInteger();
        this.b = jz0Var;
        this.c = yf3Var;
        this.f = ia1Var;
        this.g = bd4Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        synchronized (this) {
            try {
                Collection collection = this.j;
                if (collection == null) {
                    return;
                }
                collection.add(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.h, gc0Var)) {
            this.h = gc0Var;
            try {
                this.f.getClass();
                this.j = new ArrayList();
                nj njVar = new nj(this);
                this.i = njVar;
                this.b.c(this);
                if (this.d) {
                    return;
                }
                this.g.d(njVar);
            } catch (Throwable th) {
                lc4.a(th);
                this.d = true;
                gc0Var.c();
                jz0 jz0Var = this.b;
                jz0Var.c(m16.INSTANCE);
                jz0Var.a(th);
            }
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.d;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        c();
        this.b.a(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        synchronized (this) {
            try {
                Collection collection = this.j;
                if (collection == null) {
                    return;
                }
                this.j = null;
                this.c.offer(collection);
                this.e = true;
                if (this.a.getAndIncrement() == 0) {
                    a00.a(this.c, this.b, this, this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.d) {
            return;
        }
        this.d = true;
        d04.a(this.i.a);
        this.h.c();
        if (this.a.getAndIncrement() == 0) {
            this.c.clear();
        }
    }
}
