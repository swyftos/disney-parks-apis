package com.snap.camerakit.internal;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oz4 implements ik3, gc0 {
    public final p1 a;
    public final Object b;
    public gc0 c;
    public long d;
    public boolean e;

    public oz4(p1 p1Var, Object obj) {
        this.a = p1Var;
        this.b = obj;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.e) {
            return;
        }
        long j = this.d;
        if (j != 0) {
            this.d = j + 1;
            return;
        }
        this.e = true;
        this.c.c();
        this.a.b(obj);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.c, gc0Var)) {
            this.c = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c.o();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.c.c();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.e) {
            ud0.g(th);
        } else {
            this.e = true;
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.e) {
            return;
        }
        this.e = true;
        Object obj = this.b;
        if (obj != null) {
            this.a.b(obj);
        } else {
            this.a.a(new NoSuchElementException());
        }
    }
}
