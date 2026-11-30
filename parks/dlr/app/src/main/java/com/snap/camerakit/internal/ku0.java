package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ku0 {
    public static void a(wj0 wj0Var, nj1 nj1Var, mo2 mo2Var) {
        Objects.requireNonNull(nj1Var, "composite is null");
        om0 om0Var = new om0(nj1Var, mo2Var, null, oi4.c);
        nj1Var.a(om0Var);
        wj0Var.i(om0Var);
    }
}
