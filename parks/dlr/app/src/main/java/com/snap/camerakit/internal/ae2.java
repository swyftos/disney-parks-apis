package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ae2 implements mx3 {
    public static final int a = Math.max(1, Integer.getInteger("rx3.buffer-size", n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER).intValue());

    public static w44 G(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return new w44(obj);
    }

    public static pa c(u01 u01Var, sv3 sv3Var) {
        Objects.requireNonNull(u01Var, "source is null");
        Objects.requireNonNull(sv3Var, "mode is null");
        return new pa(u01Var, sv3Var);
    }

    public static tk e(f72 f72Var) {
        Objects.requireNonNull(f72Var, "supplier is null");
        return new tk(f72Var);
    }

    public static n01 i(Callable callable) {
        Objects.requireNonNull(callable, "callable is null");
        return new n01(callable);
    }

    public static z42 k(ArrayList arrayList) {
        return new z42(arrayList);
    }

    public static v52 l(long j, TimeUnit timeUnit, y22 y22Var) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(y22Var, "scheduler is null");
        return new v52(Math.max(0L, j), timeUnit, y22Var);
    }

    public static ae2 p(mx3 mx3Var) {
        if (mx3Var instanceof ae2) {
            return (ae2) mx3Var;
        }
        Objects.requireNonNull(mx3Var, "publisher is null");
        return new dz2(mx3Var);
    }

    public static ae2 q(mx3... mx3VarArr) {
        Objects.requireNonNull(mx3VarArr, "sources is null");
        if (mx3VarArr.length == 0) {
            return p44.b;
        }
        return mx3VarArr.length == 1 ? p(mx3VarArr[0]) : new g44(mx3VarArr);
    }

    public static jj3 r(ArrayList arrayList, pq2 pq2Var) {
        int i = a;
        s81.a(i, "bufferSize");
        return new jj3(arrayList, pq2Var, i);
    }

    public static pg4 x(Throwable th) {
        Objects.requireNonNull(th, "throwable is null");
        return new pg4(new rl3(th));
    }

    public final v05 A(pq2 pq2Var) {
        return new v05(this, pq2Var);
    }

    public abstract void B(ku3 ku3Var);

    public final rg0 C(pq2 pq2Var) {
        Objects.requireNonNull(pq2Var, "handler is null");
        return new rg0(this, pq2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ae2 D(pq2 pq2Var) {
        int i = a;
        s81.a(i, "bufferSize");
        if (!(this instanceof oc4)) {
            return new kb5(this, pq2Var, i);
        }
        Object obj = ((oc4) this).get();
        return obj == null ? p44.b : new er0(obj, pq2Var);
    }

    public final wj3 E(Object obj) {
        return new tj3(this, y7.a);
    }

    public final em F(pq2 pq2Var) {
        return new em(this, pq2Var);
    }

    public final wq0 H(Object obj) {
        return new wq0(this, new rl3(obj));
    }

    @Override // com.snap.camerakit.internal.mx3
    public final void b(pi0 pi0Var) {
        if (pi0Var instanceof ku3) {
            u((ku3) pi0Var);
        } else {
            Objects.requireNonNull(pi0Var, "subscriber is null");
            u(new bb3(pi0Var));
        }
    }

    public final il f(pq2 pq2Var) {
        s81.a(IntCompanionObject.MAX_VALUE, "maxConcurrency");
        return new il(this, pq2Var);
    }

    public final d70 g(long j) {
        if (j >= 0) {
            return new d70(this, j);
        }
        throw new IllegalArgumentException(jx.a("count >= 0 required but it was ", j));
    }

    public final gc0 h(mo2 mo2Var, mo2 mo2Var2, jz4 jz4Var) {
        ow2 ow2Var = new ow2(mo2Var, mo2Var2, tt3.INSTANCE);
        u(ow2Var);
        return ow2Var;
    }

    public final gu1 j(mo2 mo2Var, jz4 jz4Var) {
        Objects.requireNonNull(jz4Var, "onCancel is null");
        return new gu1(this, mo2Var, jz4Var);
    }

    public final ae2 m(ae2 ae2Var) {
        Objects.requireNonNull(ae2Var, "other is null");
        return new pq0(new mx3[]{this, ae2Var}).o(oi4.a, 2, a);
    }

    public final ae2 n(nf2 nf2Var) {
        Objects.requireNonNull(nf2Var, "composer is null");
        return p(nf2Var.b(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ae2 o(pq2 pq2Var, int i, int i2) {
        s81.a(i, "maxConcurrency");
        s81.a(i2, "bufferSize");
        if (!(this instanceof oc4)) {
            return new j46(this, pq2Var, i, i2);
        }
        Object obj = ((oc4) this).get();
        return obj == null ? p44.b : new er0(obj, pq2Var);
    }

    public final ok3 s(y22 y22Var) {
        Objects.requireNonNull(y22Var, "scheduler is null");
        return new ok3(this, y22Var, !(this instanceof pa));
    }

    public final na5 t(b31 b31Var) {
        return new na5(this, b31Var);
    }

    public final void u(ku3 ku3Var) {
        Objects.requireNonNull(ku3Var, "subscriber is null");
        try {
            B(ku3Var);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            lc4.a(th);
            ud0.g(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final mw v() {
        s81.a(1, "bufferSize");
        ev5 ev5Var = new ev5();
        AtomicReference atomicReference = new AtomicReference();
        return new mw(new a56(atomicReference, ev5Var), this, atomicReference, ev5Var);
    }

    public final j11 w(ae2 ae2Var) {
        Objects.requireNonNull(ae2Var, "other is null");
        return new j11(this, ae2Var);
    }

    public final mh4 y(mx3 mx3Var) {
        Objects.requireNonNull(mx3Var, "other is null");
        return new mh4(this, mx3Var);
    }

    public final mh4 z(Object obj) {
        Objects.requireNonNull(obj, "defaultItem is null");
        return new mh4(this, new w44(obj));
    }
}
