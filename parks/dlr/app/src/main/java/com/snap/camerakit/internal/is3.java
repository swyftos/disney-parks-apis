package com.snap.camerakit.internal;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class is3 implements ik3, gc0 {
    public final ik3 a;
    public final Object b;
    public final boolean c;
    public gc0 d;
    public long e;
    public boolean f;

    public is3(ik3 ik3Var, Object obj, boolean z) {
        this.a = ik3Var;
        this.b = obj;
        this.c = z;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.f) {
            return;
        }
        long j = this.e;
        if (j != 0) {
            this.e = j + 1;
            return;
        }
        this.f = true;
        this.d.c();
        this.a.a(obj);
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.d, gc0Var)) {
            this.d = gc0Var;
            this.a.c(this);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.d.o();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.d.c();
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        if (this.f) {
            ud0.g(th);
        } else {
            this.f = true;
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        Object obj = this.b;
        if (obj == null && this.c) {
            this.a.a((Throwable) new NoSuchElementException());
            return;
        }
        if (obj != null) {
            this.a.a(obj);
        }
        this.a.a();
    }
}
