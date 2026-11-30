package com.snap.camerakit.internal;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s42 extends bz5 implements ku3 {
    public final y7 c;
    public final boolean d;
    public at0 e;
    public long f;
    public boolean g;

    public s42(ku3 ku3Var, y7 y7Var, boolean z) {
        super(ku3Var);
        this.c = y7Var;
        this.d = z;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (this.g) {
            return;
        }
        long j = this.f;
        if (j != 0) {
            this.f = j + 1;
            return;
        }
        this.g = true;
        this.e.b();
        e(obj);
    }

    @Override // com.snap.camerakit.internal.bz5, com.snap.camerakit.internal.at0
    public final void b() {
        set(4);
        this.b = null;
        this.e.b();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.e, at0Var)) {
            this.e = at0Var;
            this.a.d(this);
            at0Var.a(LongCompanionObject.MAX_VALUE);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (this.g) {
            ud0.g(th);
        } else {
            this.g = true;
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (this.g) {
            return;
        }
        this.g = true;
        y7 y7Var = this.c;
        if (y7Var == null) {
            if (this.d) {
                this.a.a((Throwable) new NoSuchElementException());
                return;
            } else {
                this.a.a();
                return;
            }
        }
        e(y7Var);
    }
}
