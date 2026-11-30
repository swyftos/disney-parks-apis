package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class pb {
    public static final dl1 a(d56[] d56VarArr, wj3 wj3Var) {
        vc0.j(d56VarArr, "$singleTransformers");
        vc0.j(wj3Var, "upstream");
        for (d56 d56Var : d56VarArr) {
            wj3Var = wj3Var.j(d56Var);
            vc0.i(wj3Var, "combinedUpstream.compose(observableTransformer)");
        }
        return wj3Var;
    }

    public static final d56 b(final d56... d56VarArr) {
        vc0.j(d56VarArr, "singleTransformers");
        boolean z = d56VarArr.length == 0;
        if (xn0.a && z) {
            throw new AssertionError("singleTransformers cannot be empty");
        }
        return new d56() { // from class: com.snap.camerakit.internal.ob
            @Override // com.snap.camerakit.internal.d56
            public final dl1 a(wj3 wj3Var) {
                return pb.a(d56VarArr, wj3Var);
            }
        };
    }
}
