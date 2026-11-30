package com.snap.camerakit.internal;

import java.util.LinkedHashSet;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cp2 implements ku3, gc0 {
    public final p1 a;
    public Object b;
    public at0 c;

    public cp2(p1 p1Var, LinkedHashSet linkedHashSet) {
        this.a = p1Var;
        this.b = linkedHashSet;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        Object obj2 = this.b;
        if (obj2 != null) {
            try {
                this.b = dr4.a.a(obj2, obj);
            } catch (Throwable th) {
                lc4.a(th);
                this.c.b();
                a(th);
            }
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.c.b();
        this.c = xc1.CANCELLED;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.c, at0Var)) {
            this.c = at0Var;
            this.a.c(this);
            at0Var.a(LongCompanionObject.MAX_VALUE);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c == xc1.CANCELLED;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (this.b != null) {
            this.b = null;
            this.c = xc1.CANCELLED;
            this.a.a(th);
            return;
        }
        ud0.g(th);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        Object obj = this.b;
        if (obj != null) {
            this.b = null;
            this.c = xc1.CANCELLED;
            this.a.b(obj);
        }
    }
}
