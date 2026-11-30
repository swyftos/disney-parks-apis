package com.snap.camerakit.internal;

import io.jsonwebtoken.JwtParser;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class qy1 {
    public static ua2 a(ev2 ev2Var, int i) {
        vc0.j(ev2Var, "<this>");
        boolean z = i > 0;
        Integer numValueOf = Integer.valueOf(i);
        if (!z) {
            throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + JwtParser.SEPARATOR_CHAR);
        }
        int i2 = ev2Var.a;
        int i3 = ev2Var.b;
        if (ev2Var.c <= 0) {
            i = -i;
        }
        return new ua2(i2, i3, i);
    }

    public static ev2 b(int i, int i2) {
        return i2 <= Integer.MIN_VALUE ? ev2.d : new ev2(i, i2 - 1);
    }
}
