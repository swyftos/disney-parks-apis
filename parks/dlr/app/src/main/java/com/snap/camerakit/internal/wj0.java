package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class wj0 implements at2 {
    public static ee1 a(py1 py1Var) {
        Objects.requireNonNull(py1Var, "onSubscribe is null");
        return new ee1(py1Var);
    }

    public static ko1 b(f72 f72Var) {
        Objects.requireNonNull(f72Var, "supplier is null");
        return new ko1(f72Var);
    }

    public static rc3 d(Throwable th) {
        Objects.requireNonNull(th, "throwable is null");
        return new rc3(th);
    }

    public static fa0 j(Object obj) {
        return new fa0(obj);
    }

    public final pi2 c(mo2 mo2Var) {
        return new pi2(this, mo2Var);
    }

    public final vn3 e(y22 y22Var) {
        Objects.requireNonNull(y22Var, "scheduler is null");
        return new vn3(this, y22Var);
    }

    public final zk4 f(cu cuVar) {
        return new zk4(this, cuVar);
    }

    public final me5 g(pq2 pq2Var) {
        return new me5(this, pq2Var);
    }

    public final ro5 h(Object obj) {
        return new ro5(this, obj);
    }

    public final void i(k41 k41Var) {
        Objects.requireNonNull(k41Var, "observer is null");
        try {
            l(k41Var);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            lc4.a(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final bd4 k(pq2 pq2Var) {
        return new sk4(this, pq2Var);
    }

    public abstract void l(k41 k41Var);

    public final ru0 m(pq2 pq2Var) {
        return new ru0(this, pq2Var);
    }
}
