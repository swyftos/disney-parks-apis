package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fg4 implements b03 {
    public final ao2 a;
    public final d56 b;

    public fg4(ao2 ao2Var, d56 d56Var) {
        vc0.j(ao2Var, "filterApplicator");
        this.a = ao2Var;
        this.b = d56Var;
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return lt5.a;
    }

    @Override // com.snap.camerakit.internal.b03
    public final wj3 b(Object obj, hc hcVar, hx hxVar) {
        st1 st1Var = (st1) obj;
        vc0.j(st1Var, "input");
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        return wj3.m(st1Var).j(this.b).f(new d44(this, hcVar, hxVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return (Boolean) a((st1) jfVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fg4)) {
            return false;
        }
        fg4 fg4Var = (fg4) obj;
        return vc0.f(this.a, fg4Var.a) && vc0.f(this.b, fg4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ApplyFilterWithTransformer(filterApplicator=" + this.a + ", transformer=" + this.b + ')';
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object a(Object obj) {
        st1 st1Var = (st1) obj;
        vc0.j(st1Var, "input");
        wj3 wj3VarJ = wj3.m(st1Var).j(this.b);
        oe oeVar = new oe();
        wj3VarJ.d(oeVar);
        Object objD = oeVar.d();
        vc0.i(objD, "just(input).compose(transformer).blockingGet()");
        return (Boolean) this.a.f().a((st1) objD);
    }
}
