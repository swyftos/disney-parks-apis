package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a61 implements cc4 {
    public final cs1 a;
    public final r8 b;

    public a61(cs1 cs1Var) {
        a aVar = a.a;
        vc0.j(cs1Var, "diagnosticsRecordEventReporter");
        this.a = cs1Var;
        this.b = aVar;
    }

    @Override // com.snap.camerakit.internal.cc4
    public final nd0 a(rp3 rp3Var, v41 v41Var, m53 m53Var) {
        vc0.j(rp3Var, "method");
        vc0.j(v41Var, "callOptions");
        vc0.j(m53Var, "next");
        nd0 nd0VarE = m53Var.e(rp3Var, v41Var);
        return new jw0(nd0VarE, this, "[" + rp3Var.b + '$' + nd0VarE.hashCode() + ']');
    }
}
