package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xq4 extends wm1 {
    public final pq2 f;

    public xq4(ku3 ku3Var, pq2 pq2Var) {
        super(ku3Var);
        this.f = pq2Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (this.d) {
            return;
        }
        if (this.e != 0) {
            this.a.a((Object) null);
            return;
        }
        try {
            Object objA = this.f.a(obj);
            Objects.requireNonNull(objA, "The mapper function returned a null value.");
            this.a.a(objA);
        } catch (Throwable th) {
            lc4.a(th);
            this.b.b();
            a(th);
        }
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        Object objPoll = this.c.poll();
        if (objPoll == null) {
            return null;
        }
        Object objA = this.f.a(objPoll);
        Objects.requireNonNull(objA, "The mapper function returned a null value.");
        return objA;
    }
}
