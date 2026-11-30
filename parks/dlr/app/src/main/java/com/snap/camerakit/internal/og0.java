package com.snap.camerakit.internal;

import java.io.EOFException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class og0 {
    public static final byte[] a = by0.b("0123456789abcdef");

    public static final String a(long j, ox3 ox3Var) throws EOFException {
        vc0.j(ox3Var, "<this>");
        if (j > 0) {
            long j2 = j - 1;
            if (ox3Var.Q(j2) == 13) {
                String strW = ox3Var.w(j2, hn0.a);
                ox3Var.v0(2L);
                return strW;
            }
        }
        String strW2 = ox3Var.w(j, hn0.a);
        ox3Var.v0(1L);
        return strW2;
    }
}
