package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dl implements ik3, gc0 {
    public final ik3 a;
    public final n3 b;
    public Object c;
    public gc0 d;
    public boolean e;

    public dl(ik3 ik3Var, n3 n3Var, Object obj) {
        this.a = ik3Var;
        this.b = n3Var;
        this.c = obj;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        if (this.e) {
            return;
        }
        try {
            Object objA = this.b.a(this.c, obj);
            Objects.requireNonNull(objA, "The accumulator returned a null value");
            this.c = objA;
            this.a.a(objA);
        } catch (Throwable th) {
            lc4.a(th);
            this.d.c();
            a(th);
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        if (d04.a(this.d, gc0Var)) {
            this.d = gc0Var;
            this.a.c(this);
            this.a.a(this.c);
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
        this.a.a();
    }
}
