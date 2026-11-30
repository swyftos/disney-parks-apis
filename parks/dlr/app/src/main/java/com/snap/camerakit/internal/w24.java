package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class w24 {
    public static sc2 a(zy4 zy4Var, hc hcVar) {
        vc0.j(zy4Var, "mode");
        int i = tr3.a[zy4Var.ordinal()];
        if (i == 1) {
            return new et4(hcVar);
        }
        if (i == 2) {
            return new fs1(hcVar);
        }
        if (i == 3) {
            return new pb0(hcVar);
        }
        throw new vh3();
    }
}
