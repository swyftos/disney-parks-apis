package com.snap.camerakit.internal;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dv1 extends bz5 implements ku3 {
    public final boolean c;
    public at0 d;
    public boolean e;

    public dv1(ku3 ku3Var, boolean z) {
        super(ku3Var);
        this.c = z;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (this.e) {
            return;
        }
        if (this.b == null) {
            this.b = obj;
            return;
        }
        this.e = true;
        this.d.b();
        this.a.a((Throwable) new IllegalArgumentException("Sequence contains more than one element!"));
    }

    @Override // com.snap.camerakit.internal.bz5, com.snap.camerakit.internal.at0
    public final void b() {
        set(4);
        this.b = null;
        this.d.b();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.d, at0Var)) {
            this.d = at0Var;
            this.a.d(this);
            at0Var.a(LongCompanionObject.MAX_VALUE);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (this.e) {
            ud0.g(th);
        } else {
            this.e = true;
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (this.e) {
            return;
        }
        this.e = true;
        Object obj = this.b;
        this.b = null;
        if (obj == null) {
            obj = null;
        }
        if (obj == null) {
            if (this.c) {
                this.a.a((Throwable) new NoSuchElementException());
                return;
            } else {
                this.a.a();
                return;
            }
        }
        e(obj);
    }
}
