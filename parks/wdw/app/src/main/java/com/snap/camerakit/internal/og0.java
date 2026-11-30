package com.snap.camerakit.internal;

import java.io.EOFException;

/* JADX INFO: loaded from: classes31.dex */
public abstract class og0 {
    public static final byte[] a = by0.b("0123456789abcdef");

    public static final String a(long j, ox3 ox3Var) throws EOFException {
        vc0.j(ox3Var, "<this>");
        if (j > 0) {
            long j2 = j - 1;
            if (ox3Var.U(j2) == 13) {
                String strE = ox3Var.E(j2, hn0.a);
                ox3Var.o0(2L);
                return strE;
            }
        }
        String strE2 = ox3Var.E(j, hn0.a);
        ox3Var.o0(1L);
        return strE2;
    }
}
