package com.snap.camerakit.internal;

import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class j74 {
    public static final bd4 a(fk1 fk1Var, Map map, long j, y22 y22Var, boolean z, ag0 ag0Var) {
        ov2 ov2Var = (ov2) map.get(ag0Var);
        if (ov2Var != null) {
            bd4 bd4VarD = fk1Var.D(ov2Var);
            if (j > 0) {
                bd4VarD = bd4VarD.J(j, TimeUnit.MILLISECONDS, y22Var);
            }
            return z ? bd4VarD.f(y7.a, qw3.a) : bd4VarD;
        }
        throw new IllegalStateException((ag0Var + " resourceRequestTransformer factory is missing!").toString());
    }
}
