package com.snap.camerakit.internal;

import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fk5 implements b03 {
    public final ao2 a;
    public final d56 b;

    public fk5(ao2 ao2Var, d56 d56Var) {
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
        List list = (List) obj;
        vc0.j(list, "input");
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        w73 w73VarL0 = bd4.H(list).l0(new e05(this));
        s81.a(16, "capacityHint");
        return new yg4(w73VarL0).f(new ea5(this, hcVar, hxVar));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return (List) a((List) jfVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fk5)) {
            return false;
        }
        fk5 fk5Var = (fk5) obj;
        return vc0.f(this.a, fk5Var.a) && vc0.f(this.b, fk5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ApplyFiltersWithTransformer(filterApplicator=" + this.a + ", transformer=" + this.b + ')';
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object a(Object obj) {
        List list = (List) obj;
        vc0.j(list, "input");
        w73 w73VarL0 = bd4.H(list).l0(new eq4(this));
        s81.a(16, "capacityHint");
        yg4 yg4Var = new yg4(w73VarL0);
        oe oeVar = new oe();
        yg4Var.d(oeVar);
        Object objD = oeVar.d();
        vc0.i(objD, "override fun execute(inp…e(transformedInput)\n    }");
        return (List) this.a.d().a((List) objD);
    }
}
