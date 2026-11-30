package com.snap.camerakit.internal;

import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ep4 implements kz4 {
    public static qj a(h34 h34Var) {
        Objects.requireNonNull(h34Var, "source is null");
        return new qj(h34Var);
    }

    public static re0 c(jz4 jz4Var) {
        Objects.requireNonNull(jz4Var, "action is null");
        return new re0(jz4Var);
    }

    public static dp0 d(Callable callable) {
        Objects.requireNonNull(callable, "callable is null");
        return new dp0(callable);
    }

    public static ez0 f(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        return new ez0(runnable);
    }

    public static qx2 h(Collection collection) {
        Objects.requireNonNull(collection, "sources is null");
        return new qx2(collection);
    }

    public final nu b(long j, TimeUnit timeUnit, y22 y22Var) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(y22Var, "scheduler is null");
        return new nu(this, j, timeUnit, y22Var);
    }

    public final kp0 e(Object obj) {
        Objects.requireNonNull(obj, "completionValue is null");
        return new kp0(this, obj);
    }

    public final kt2 g(jz4 jz4Var, v75 v75Var) {
        Objects.requireNonNull(jz4Var, "onComplete is null");
        kt2 kt2Var = new kt2(jz4Var, v75Var);
        m(kt2Var);
        return kt2Var;
    }

    public final lp4 i(mo2 mo2Var, mo2 mo2Var2, jz4 jz4Var, jz4 jz4Var2) {
        Objects.requireNonNull(jz4Var, "onComplete is null");
        Objects.requireNonNull(jz4Var2, "onDispose is null");
        return new lp4(this, mo2Var, mo2Var2, jz4Var, jz4Var2);
    }

    public final dj5 j(ep4 ep4Var) {
        Objects.requireNonNull(ep4Var, "next is null");
        return new dj5(this, ep4Var);
    }

    public final kj5 k(y22 y22Var) {
        Objects.requireNonNull(y22Var, "scheduler is null");
        return new kj5(this, y22Var);
    }

    public final b36 l(bd4 bd4Var) {
        return new b36(this, bd4Var);
    }

    public final void m(j73 j73Var) {
        Objects.requireNonNull(j73Var, "observer is null");
        try {
            o(j73Var);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            lc4.a(th);
            ud0.g(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final es3 n() {
        return new es3(this, oi4.g);
    }

    public abstract void o(j73 j73Var);
}
