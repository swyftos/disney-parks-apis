package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t46 extends AtomicLong implements ku3, at0 {
    public final ku3 a;
    public final m1 b;
    public at0 c;
    public boolean d;

    public t46(ku3 ku3Var, m1 m1Var) {
        this.a = ku3Var;
        this.b = m1Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (this.d) {
            return;
        }
        if (get() != 0) {
            this.a.a(obj);
            vl3.d(this, 1L);
            return;
        }
        try {
            this.b.getClass();
        } catch (Throwable th) {
            lc4.a(th);
            this.c.b();
            a(th);
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        this.c.b();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.c, at0Var)) {
            this.c = at0Var;
            this.a.d(this);
            at0Var.a(LongCompanionObject.MAX_VALUE);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (this.d) {
            ud0.g(th);
        } else {
            this.d = true;
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j)) {
            vl3.b(this, j);
        }
    }
}
