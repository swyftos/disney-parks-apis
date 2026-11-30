package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class bd4 implements qo2 {
    public static bd4 A(bd4 bd4Var, qo2 qo2Var, s32 s32Var) {
        cl1 cl1Var = cl1.a;
        Objects.requireNonNull(bd4Var, "source1 is null");
        return F(new qo2[]{bd4Var, qo2Var, s32Var}, new z70(cl1Var), ae2.a);
    }

    public static bd4 B(bd4 bd4Var, bd4 bd4Var2, bd4 bd4Var3) {
        return G(bd4Var, bd4Var2, bd4Var3).z(oi4.a, 3, ae2.a);
    }

    public static bd4 C(bd4 bd4Var, bd4 bd4Var2, bd4 bd4Var3, gs4 gs4Var) {
        z70 z70Var = new z70(gs4Var);
        int i = ae2.a;
        qo2[] qo2VarArr = {bd4Var, bd4Var2, bd4Var3};
        s81.a(i, "bufferSize");
        return new w01(qo2VarArr, z70Var, i);
    }

    public static bd4 E(qo2... qo2VarArr) {
        if (qo2VarArr.length == 0) {
            return lt5.a;
        }
        return qo2VarArr.length == 1 ? b0(qo2VarArr[0]) : new g73(G(qo2VarArr), oi4.a, ae2.a, v53.BOUNDARY);
    }

    public static bd4 F(qo2[] qo2VarArr, pq2 pq2Var, int i) {
        if (qo2VarArr.length == 0) {
            return lt5.a;
        }
        s81.a(i, "bufferSize");
        return new ys1(qo2VarArr, null, pq2Var, i << 1);
    }

    public static bd4 G(Object... objArr) {
        Objects.requireNonNull(objArr, "items is null");
        if (objArr.length == 0) {
            return lt5.a;
        }
        return objArr.length == 1 ? j0(objArr[0]) : new qs3(objArr);
    }

    public static vz4 H(Collection collection) {
        Objects.requireNonNull(collection, "source is null");
        return new vz4(collection);
    }

    public static f36 K(f72 f72Var) {
        Objects.requireNonNull(f72Var, "supplier is null");
        return new f36(f72Var);
    }

    public static st5 T(qo2 qo2Var) {
        if (qo2Var instanceof bd4) {
            throw new IllegalArgumentException("unsafeCreate(Observable) should be upgraded");
        }
        return new st5(qo2Var);
    }

    public static z83 Y(long j, TimeUnit timeUnit, y22 y22Var) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(y22Var, "scheduler is null");
        return new z83(Math.max(j, 0L), timeUnit, y22Var);
    }

    public static bd4 b0(qo2 qo2Var) {
        Objects.requireNonNull(qo2Var, "source is null");
        return qo2Var instanceof bd4 ? (bd4) qo2Var : new st5(qo2Var);
    }

    public static g42 j0(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return new g42(obj);
    }

    public static ys1 k(ArrayList arrayList, pq2 pq2Var) {
        int i = ae2.a;
        s81.a(i, "bufferSize");
        return new ys1(null, arrayList, pq2Var, i << 1);
    }

    public static ut1 l(long j, long j2, TimeUnit timeUnit, y22 y22Var) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(y22Var, "scheduler is null");
        return new ut1(Math.max(0L, j), Math.max(0L, j2), timeUnit, y22Var);
    }

    public static e34 r(u0 u0Var) {
        Objects.requireNonNull(u0Var, "source is null");
        return new e34(u0Var);
    }

    public static u34 s(Callable callable) {
        Objects.requireNonNull(callable, "callable is null");
        return new u34(callable);
    }

    public static bd4 u(n3 n3Var, bd4 bd4Var, qo2 qo2Var) {
        Objects.requireNonNull(qo2Var, "source1 is null");
        Objects.requireNonNull(bd4Var, "source2 is null");
        Objects.requireNonNull(n3Var, "combiner is null");
        return F(new qo2[]{qo2Var, bd4Var}, new px(n3Var), ae2.a);
    }

    public static bd4 x(qo2 qo2Var, qo2 qo2Var2) {
        Objects.requireNonNull(qo2Var, "source1 is null");
        Objects.requireNonNull(qo2Var2, "source2 is null");
        return G(qo2Var, qo2Var2).z(oi4.a, 2, ae2.a);
    }

    public final bd4 D(zq4 zq4Var) {
        Objects.requireNonNull(zq4Var, "composer is null");
        return b0(zq4Var.a(this));
    }

    public final d05 I(y22 y22Var) {
        int i = ae2.a;
        Objects.requireNonNull(y22Var, "scheduler is null");
        s81.a(i, "bufferSize");
        return new d05(this, y22Var, i);
    }

    public final et5 J(long j, TimeUnit timeUnit, y22 y22Var) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(y22Var, "scheduler is null");
        return new et5(this, j, timeUnit, y22Var);
    }

    public final y40 L(long j, TimeUnit timeUnit, y22 y22Var) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(y22Var, "scheduler is null");
        return new y40(this, j, timeUnit, y22Var);
    }

    public final iz0 M(bd4 bd4Var) {
        return new iz0(this, bd4Var);
    }

    public final b52 N(b31 b31Var) {
        return new b52(this, b31Var);
    }

    public final n73 O(mo2 mo2Var) {
        return new n73(this, mo2Var);
    }

    public final d83 P(Class cls) {
        return new d83(new g0(this, new lm1(cls)), new ec1(cls));
    }

    public final qi3 Q(jz4 jz4Var) {
        o62 o62Var = oi4.d;
        Objects.requireNonNull(jz4Var, "onDispose is null");
        return new qi3(this, o62Var, jz4Var);
    }

    public final vj3 R(y22 y22Var) {
        Objects.requireNonNull(y22Var, "scheduler is null");
        return new vj3(y22Var, this);
    }

    public final hz4 S(pq2 pq2Var) {
        return new hz4(this, pq2Var);
    }

    public final Object U() {
        p4 p4Var = new p4();
        d(p4Var);
        if (p4Var.getCount() != 0) {
            try {
                p4Var.await();
            } catch (InterruptedException e) {
                p4Var.c();
                throw z14.b(e);
            }
        }
        Throwable th = p4Var.b;
        if (th != null) {
            throw z14.b(th);
        }
        Object obj = p4Var.a;
        if (obj != null) {
            return obj;
        }
        throw new NoSuchElementException();
    }

    public final void V(ik3 ik3Var) {
        Objects.requireNonNull(ik3Var, "observer is null");
        if (ik3Var instanceof ei1) {
            d(ik3Var);
        } else {
            d(new ei1(ik3Var));
        }
    }

    public final fb W(y22 y22Var) {
        Objects.requireNonNull(y22Var, "scheduler is null");
        return new fb(y22Var, this);
    }

    public final kj1 X() {
        t03 t03Var = t03.INSTANCE;
        Objects.requireNonNull(t03Var, "collectionSupplier is null");
        return new kj1(this, t03Var);
    }

    public final r44 Z(bd4 bd4Var) {
        Objects.requireNonNull(bd4Var, "other is null");
        return new r44(this, bd4Var);
    }

    public final r44 a0(Object obj) {
        Objects.requireNonNull(obj, "defaultItem is null");
        return new r44(this, new g42(obj));
    }

    public final bd4 c0(pq2 pq2Var) {
        return z(pq2Var, IntCompanionObject.MAX_VALUE, ae2.a);
    }

    @Override // com.snap.camerakit.internal.qo2
    public final void d(ik3 ik3Var) {
        Objects.requireNonNull(ik3Var, "observer is null");
        try {
            d0(ik3Var);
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

    public abstract void d0(ik3 ik3Var);

    public final g0 e(b31 b31Var) {
        Objects.requireNonNull(b31Var, "predicate is null");
        return new g0(this, b31Var);
    }

    public final vk1 e0(bd4 bd4Var) {
        return new vk1(this, bd4Var);
    }

    public final qv f(Object obj, n3 n3Var) {
        Objects.requireNonNull(obj, "initialValue is null");
        return new qv(this, new rl3(obj), n3Var);
    }

    public final s32 f0() {
        return new s32(this, s81.a);
    }

    public final r40 g(bd4 bd4Var) {
        ia1 ia1Var = ia1.INSTANCE;
        Objects.requireNonNull(ia1Var, "bufferSupplier is null");
        return new r40(this, bd4Var, ia1Var);
    }

    public final wj3 g0(Object obj) {
        Objects.requireNonNull(obj, "defaultItem is null");
        return new o95(this, obj);
    }

    public final o60 h(qo2 qo2Var, n3 n3Var) {
        Objects.requireNonNull(qo2Var, "other is null");
        Objects.requireNonNull(n3Var, "combiner is null");
        return new o60(n3Var, this, qo2Var);
    }

    public final ep4 h0(pq2 pq2Var) {
        return new qj1(this, pq2Var);
    }

    public final gc0 i(mo2 mo2Var, mo2 mo2Var2, jz4 jz4Var) {
        Objects.requireNonNull(mo2Var, "onNext is null");
        Objects.requireNonNull(jz4Var, "onComplete is null");
        jm2 jm2Var = new jm2(mo2Var, mo2Var2, jz4Var);
        d(jm2Var);
        return jm2Var;
    }

    public final m50 i0() {
        return new m50(this);
    }

    public final ww0 j(mo2 mo2Var, og1 og1Var) {
        Objects.requireNonNull(og1Var, "container is null");
        ww0 ww0Var = new ww0(mo2Var, og1Var);
        og1Var.a(ww0Var);
        d(ww0Var);
        return ww0Var;
    }

    public final od2 k0(pq2 pq2Var) {
        return new od2(this, pq2Var);
    }

    public final w73 l0(pq2 pq2Var) {
        return new w73(this, pq2Var);
    }

    public final s32 m(md mdVar) {
        return new s32(this, mdVar);
    }

    public final dk5 m0() {
        return new dk5(this, new rl3(lt5.a));
    }

    public final ae2 n(sv3 sv3Var) {
        Objects.requireNonNull(sv3Var, "strategy is null");
        vo2 vo2Var = new vo2(this);
        int i = x24.a[sv3Var.ordinal()];
        if (i == 1) {
            return new m1(vo2Var);
        }
        if (i == 2) {
            return new m60(vo2Var);
        }
        if (i == 3) {
            return vo2Var;
        }
        if (i == 4) {
            return new pl(vo2Var);
        }
        int i2 = ae2.a;
        s81.a(i2, "capacity");
        return new tu5(vo2Var, i2);
    }

    public final z36 n0(Object obj) {
        return new z36(this, new rl3(obj));
    }

    public final on2 o(jz4 jz4Var) {
        Objects.requireNonNull(jz4Var, "onFinally is null");
        return new on2(this, jz4Var);
    }

    public final ik o0(pq2 pq2Var) {
        int i = ae2.a;
        s81.a(i, "bufferSize");
        return new ik(this, pq2Var, i);
    }

    public final d83 p(Class cls) {
        return new d83(this, new ec1(cls));
    }

    public final z36 p0() {
        return new z36(this, kv1.a);
    }

    public final qi3 q(mo2 mo2Var) {
        return new qi3(this, mo2Var, oi4.c);
    }

    public final d83 q0(pq2 pq2Var) {
        Objects.requireNonNull(pq2Var, "mapper is null");
        return new d83(this, pq2Var);
    }

    public final gu5 r0() {
        s81.a(1, "bufferSize");
        i44 i44Var = new i44();
        AtomicReference atomicReference = new AtomicReference();
        return new gu5(new jq4(atomicReference, i44Var), this, atomicReference, i44Var);
    }

    public final dq0 s0(pq2 pq2Var) {
        return new dq0(this, pq2Var);
    }

    public final b44 t(ep4 ep4Var) {
        return new b44(ep4Var, this);
    }

    public final fk1 t0() {
        return new fv(this).B0();
    }

    public final de2 u0(pq2 pq2Var) {
        return new de2(this, pq2Var);
    }

    public final bd4 v(g42 g42Var) {
        return E(g42Var, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final bd4 v0(pq2 pq2Var) {
        int i = ae2.a;
        Objects.requireNonNull(pq2Var, "mapper is null");
        s81.a(i, "bufferSize");
        if (!(this instanceof oc4)) {
            return new q05(this, pq2Var, i);
        }
        Object obj = ((oc4) this).get();
        return obj == null ? lt5.a : new a1(obj, pq2Var);
    }

    public final bd4 w(qo2 qo2Var) {
        Objects.requireNonNull(qo2Var, "other is null");
        return x(this, qo2Var);
    }

    public final ou5 w0(pq2 pq2Var) {
        return new ou5(this, pq2Var);
    }

    public final g60 x0(pq2 pq2Var) {
        return new g60(this, pq2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final bd4 y(pq2 pq2Var) {
        s81.a(2, "bufferSize");
        if (!(this instanceof oc4)) {
            return new g73(this, pq2Var, 2, v53.IMMEDIATE);
        }
        Object obj = ((oc4) this).get();
        return obj == null ? lt5.a : new a1(obj, pq2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final bd4 z(pq2 pq2Var, int i, int i2) {
        s81.a(i, "maxConcurrency");
        s81.a(i2, "bufferSize");
        if (!(this instanceof oc4)) {
            return new ru(this, pq2Var, i, i2);
        }
        Object obj = ((oc4) this).get();
        return obj == null ? lt5.a : new a1(obj, pq2Var);
    }
}
