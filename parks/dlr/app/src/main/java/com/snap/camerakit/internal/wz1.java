package com.snap.camerakit.internal;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wz1 implements z04, qo2 {
    public final e11 a;
    public final sw4 b;
    public final hx c;
    public final a5 d;
    public final hc e;
    public final gs5 f;
    public final r8 g;
    public final long h;
    public final TimeUnit i;
    public final long j;
    public final TimeUnit k;
    public final ua0 l;
    public final ConcurrentHashMap m;
    public final in3 n;

    public wz1(e11 e11Var, sw4 sw4Var, hx hxVar, a5 a5Var, hc hcVar, gs5 gs5Var, int i, int i2) {
        ec6 ec6Var = ec6.a;
        i = (i2 & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) != 0 ? 2 : i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        vc0.j(timeUnit, "requestDisposeDelayTimeUnit");
        vc0.j(timeUnit, "unusedResponseDisposeDelayTimeUnit");
        this.a = e11Var;
        this.b = sw4Var;
        this.c = hxVar;
        this.d = a5Var;
        this.e = hcVar;
        this.f = gs5Var;
        this.g = ec6Var;
        this.h = 1L;
        this.i = timeUnit;
        this.j = 5L;
        this.k = timeUnit;
        this.l = ts1.a(a5Var.j, i);
        this.m = new ConcurrentHashMap();
        this.n = new in3();
    }

    public static final void g(yc5 yc5Var, wz1 wz1Var, be3 be3Var) {
        vc0.j(yc5Var, "$statusSubject");
        vc0.j(wz1Var, "this$0");
        vc0.j(be3Var, "$resolvable");
        if (((b35[]) yc5Var.b.get()).length != 0) {
            return;
        }
        wz1Var.m.remove(new y56(be3Var.b, be3Var.d));
    }

    @Override // com.snap.camerakit.internal.z04
    public final bd4 a(xm0 xm0Var) {
        r44 r44VarZ;
        vc0.j(xm0Var, "payload");
        o5 o5VarE = e(xm0Var, false);
        if (o5VarE != null) {
            be3 be3Var = (be3) o5VarE.a;
            r44VarZ = be3Var.c.g(new yq(be3Var, this)).k(xp1.a).Z((gy) o5VarE.c);
        } else {
            r44VarZ = null;
        }
        return r44VarZ == null ? bd4.j0(j16.a) : r44VarZ;
    }

    @Override // com.snap.camerakit.internal.z04
    public final gr b(xm0 xm0Var) {
        return ((dz3) this.c.a(xm0Var)).a();
    }

    @Override // com.snap.camerakit.internal.z04
    public final wj0 c(fl2 fl2Var) {
        bd4 bd4Var;
        vc0.j(fl2Var, "request");
        o5 o5VarE = e(fl2Var.a, fl2Var.c);
        pp4 pp4Var = (o5VarE == null || (bd4Var = (bd4) o5VarE.b) == null) ? null : new pp4(bd4Var);
        return pp4Var == null ? q23.a : pp4Var;
    }

    @Override // com.snap.camerakit.internal.qo2
    public final void d(ik3 ik3Var) {
        vc0.j(ik3Var, "observer");
        this.n.V(ik3Var);
    }

    public final o5 e(xm0 xm0Var, boolean z) {
        dz3 dz3Var = (dz3) this.c.a(xm0Var);
        if (!(dz3Var instanceof be3)) {
            if (dz3Var instanceof xo3) {
                return null;
            }
            throw new vh3();
        }
        if (z) {
            be3 be3Var = (be3) dz3Var;
            y56 y56VarF = f(be3Var);
            return new o5(dz3Var, ((bd4) y56VarF.a).c0(new u51(this, be3Var, xm0Var)).m0(), (gy) y56VarF.b);
        }
        be3 be3Var2 = (be3) dz3Var;
        y56 y56VarF2 = f(be3Var2);
        return new o5(dz3Var, ((bd4) y56VarF2.a).q0(new uf1(be3Var2, xm0Var)).p(hr5.class).m0(), (gy) y56VarF2.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final y56 f(final be3 be3Var) {
        ConcurrentHashMap concurrentHashMap = this.m;
        y56 y56Var = new y56(be3Var.b, be3Var.d);
        Object objPutIfAbsent = concurrentHashMap.get(y56Var);
        if (objPutIfAbsent == null) {
            final yc5 yc5VarA0 = yc5.A0(j16.a);
            zk4 zk4VarF = be3Var.c.g(new yq(be3Var, this)).c(new g10(yc5VarA0, this, be3Var)).f(be3Var.c.g(new ll0(yc5VarA0, this, be3Var)));
            y56 y56Var2 = new y56((zk4VarF instanceof q25 ? ((q25) zk4VarF).a() : new w45(zk4VarF)).o(new jz4() { // from class: com.snap.camerakit.internal.vz1
                @Override // com.snap.camerakit.internal.jz4
                public final void run() {
                    wz1.g(yc5VarA0, this, be3Var);
                }
            }).r0().z0(this.h, this.i, this.d.g), yc5VarA0);
            objPutIfAbsent = concurrentHashMap.putIfAbsent(y56Var, y56Var2);
            if (objPutIfAbsent == null) {
                objPutIfAbsent = y56Var2;
            }
        }
        return (y56) objPutIfAbsent;
    }
}
