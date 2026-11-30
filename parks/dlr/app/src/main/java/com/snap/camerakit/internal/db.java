package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class db extends AtomicLong implements ku3, at0 {
    public final ku3 a;
    public at0 b;
    public boolean c;

    public db(ku3 ku3Var) {
        this.a = ku3Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (this.c) {
            return;
        }
        if (get() != 0) {
            this.a.a(obj);
            vl3.d(this, 1L);
        } else {
            this.b.b();
            a((Throwable) new i16("could not emit value due to lack of requests"));
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        this.b.b();
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        if (xc1.a(this.b, at0Var)) {
            this.b = at0Var;
            this.a.d(this);
            at0Var.a(LongCompanionObject.MAX_VALUE);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        if (this.c) {
            ud0.g(th);
        } else {
            this.c = true;
            this.a.a(th);
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j)) {
            vl3.b(this, j);
        }
    }
}
