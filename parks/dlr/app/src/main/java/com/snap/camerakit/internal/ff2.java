package com.snap.camerakit.internal;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ff2 implements ku3, gc0 {
    public final p1 a;
    public at0 b;
    public boolean c;
    public Object d;

    public ff2(p1 p1Var) {
        this.a = p1Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (this.c) {
            return;
        }
        if (this.d == null) {
            this.d = obj;
            return;
        }
        this.c = true;
        this.b.b();
        this.b = xc1.CANCELLED;
        this.a.a(new IllegalArgumentException("Sequence contains more than one element!"));
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.b.b();
        this.b = xc1.CANCELLED;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.b, at0Var)) {
            this.b = at0Var;
            this.a.c(this);
            at0Var.a(LongCompanionObject.MAX_VALUE);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.b == xc1.CANCELLED;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (this.c) {
            ud0.g(th);
            return;
        }
        this.c = true;
        this.b = xc1.CANCELLED;
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b = xc1.CANCELLED;
        Object obj = this.d;
        this.d = null;
        if (obj == null) {
            obj = null;
        }
        if (obj != null) {
            this.a.b(obj);
        } else {
            this.a.a(new NoSuchElementException());
        }
    }
}
