package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ce2 {
    public static final m42 a(final m42... m42VarArr) {
        return new m42() { // from class: com.snap.camerakit.internal.be2
            @Override // com.snap.camerakit.internal.nf2
            public final mx3 b(ae2 ae2Var) {
                return ce2.b(m42VarArr, ae2Var);
            }
        };
    }

    public static final mx3 b(m42[] m42VarArr, ae2 ae2Var) {
        vc0.j(m42VarArr, "$contentTransformers");
        vc0.j(ae2Var, "upstream");
        for (m42 m42Var : m42VarArr) {
            ae2Var = ae2Var.n(m42Var);
            vc0.i(ae2Var, "acc.compose(value)");
        }
        return ae2Var;
    }
}
