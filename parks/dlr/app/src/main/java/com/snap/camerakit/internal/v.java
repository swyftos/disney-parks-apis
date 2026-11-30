package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class v {
    public static void a(kj5 kj5Var, nj1 nj1Var, jz4 jz4Var) {
        yn4 yn4Var = yn4.a;
        Objects.requireNonNull(jz4Var, "onSuccess is null");
        om0 om0Var = new om0(nj1Var, oi4.d, yn4Var, jz4Var);
        nj1Var.a(om0Var);
        kj5Var.m(om0Var);
    }
}
