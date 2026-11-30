package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wg4 extends p21 {
    public final pq2 f;

    public wg4(o91 o91Var, pq2 pq2Var) {
        super(o91Var);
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

    @Override // com.snap.camerakit.internal.o91
    public final boolean c(Object obj) {
        if (this.d) {
            return true;
        }
        if (this.e != 0) {
            this.a.c(null);
            return true;
        }
        try {
            Object objA = this.f.a(obj);
            Objects.requireNonNull(objA, "The mapper function returned a null value.");
            return this.a.c(objA);
        } catch (Throwable th) {
            lc4.a(th);
            this.b.b();
            a(th);
            return true;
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
