package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ja {
    public static of0 a(t70 t70Var) {
        t70Var.l(t70Var.b + 1);
        int iR = t70Var.r();
        long j = ((long) t70Var.b) + ((long) iR);
        int i = iR / 18;
        long[] jArrCopyOf = new long[i];
        long[] jArrCopyOf2 = new long[i];
        for (int i2 = 0; i2 < i; i2++) {
            long jM = t70Var.m();
            if (jM == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                break;
            }
            jArrCopyOf[i2] = jM;
            jArrCopyOf2[i2] = t70Var.m();
            t70Var.l(t70Var.b + 2);
        }
        int i3 = t70Var.b;
        t70Var.l(i3 + ((int) (j - ((long) i3))));
        return new of0(jArrCopyOf, jArrCopyOf2);
    }
}
