package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class wj3 implements dl1 {
    public static wj3 h(fp2 fp2Var, dl1 dl1Var, o95 o95Var, q34 q34Var) {
        Objects.requireNonNull(dl1Var, "source2 is null");
        return new eb1(new dl1[]{fp2Var, dl1Var, o95Var}, new z70(q34Var));
    }

    public static dk3 k(Callable callable) {
        Objects.requireNonNull(callable, "callable is null");
        return new dk3(callable);
    }

    public static ar4 m(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return new ar4(obj);
    }

    public static gr4 n(TimeUnit timeUnit, y22 y22Var) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(y22Var, "scheduler is null");
        return new gr4(timeUnit, y22Var);
    }

    public static r05 o(hw hwVar) {
        Objects.requireNonNull(hwVar, "source is null");
        return new r05(hwVar);
    }

    public static qa5 p(f72 f72Var) {
        Objects.requireNonNull(f72Var, "supplier is null");
        return new qa5(f72Var);
    }

    public final gz2 A(pq2 pq2Var) {
        return new gz2(this, pq2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final bd4 B() {
        return this instanceof q25 ? ((q25) this).a() : new hv5(this);
    }

    public final xa5 C(pq2 pq2Var) {
        return new xa5(this, pq2Var);
    }

    public final sl D(pq2 pq2Var) {
        Objects.requireNonNull(pq2Var, "itemSupplier is null");
        return new sl(this, pq2Var, null);
    }

    @Override // com.snap.camerakit.internal.dl1
    public final void d(p1 p1Var) {
        Objects.requireNonNull(p1Var, "observer is null");
        try {
            v(p1Var);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            lc4.a(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final h1 e(mo2 mo2Var) {
        return new h1(this, mo2Var);
    }

    public final pa1 f(pq2 pq2Var) {
        return new pa1(this, pq2Var);
    }

    public final n83 g(mo2 mo2Var, mo2 mo2Var2) {
        Objects.requireNonNull(mo2Var, "onSuccess is null");
        n83 n83Var = new n83(mo2Var, mo2Var2);
        d(n83Var);
        return n83Var;
    }

    public final wj3 i(s44 s44Var) {
        r52 r52Var = r52.a;
        Objects.requireNonNull(s44Var, "source2 is null");
        return new eb1(new dl1[]{this, s44Var}, new px(r52Var));
    }

    public final wj3 j(d56 d56Var) {
        Objects.requireNonNull(d56Var, "transformer is null");
        dl1 dl1VarA = d56Var.a(this);
        Objects.requireNonNull(dl1VarA, "source is null");
        return dl1VarA instanceof wj3 ? (wj3) dl1VarA : new wt3(dl1VarA);
    }

    public final g54 l(long j, TimeUnit timeUnit, y22 y22Var) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(y22Var, "scheduler is null");
        return new g54(this, j, timeUnit, y22Var);
    }

    public final pu5 q(jz4 jz4Var) {
        Objects.requireNonNull(jz4Var, "onDispose is null");
        return new pu5(this, jz4Var);
    }

    public final w46 r(y22 y22Var) {
        Objects.requireNonNull(y22Var, "scheduler is null");
        return new w46(this, y22Var);
    }

    public final h60 s(mo2 mo2Var) {
        return new h60(this, mo2Var);
    }

    public final fp2 t(y22 y22Var) {
        Objects.requireNonNull(y22Var, "scheduler is null");
        return new fp2(this, y22Var);
    }

    public final ep4 u(pq2 pq2Var) {
        return new qu1(this, pq2Var);
    }

    public abstract void v(p1 p1Var);

    public final sl w(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return new sl(this, null, obj);
    }

    public final x60 x(y22 y22Var) {
        Objects.requireNonNull(y22Var, "scheduler is null");
        return new x60(this, y22Var);
    }

    public final wj0 y() {
        return new i86(this);
    }

    public final bd4 z(pq2 pq2Var) {
        return new se2(this, pq2Var);
    }
}
