package com.snap.camerakit.internal;

import java.io.EOFException;
import java.io.InterruptedIOException;
import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class aa5 {
    public final bq0 a;
    public final int b;
    public final x36 c = new x36();

    public aa5(bq0 bq0Var, int i) {
        this.a = bq0Var;
        this.b = i;
    }

    public final long a(fj5 fj5Var) throws EOFException, InterruptedIOException {
        h23 h23Var;
        long j;
        boolean zA;
        while (true) {
            h23Var = (h23) fj5Var;
            long j2 = h23Var.d;
            int i = h23Var.f;
            j = 6;
            if (((long) i) + j2 >= h23Var.c - 6) {
                j = 6;
                break;
            }
            bq0 bq0Var = this.a;
            int i2 = this.b;
            x36 x36Var = this.c;
            long j3 = j2 + ((long) i);
            byte[] bArr = new byte[2];
            h23Var.g(bArr, 0, 2, false);
            if ((((bArr[0] & UByte.MAX_VALUE) << 8) | (bArr[1] & UByte.MAX_VALUE)) != i2) {
                h23Var.f = 0;
                h23Var.f((int) (j3 - h23Var.d), false);
                zA = false;
            } else {
                t70 t70Var = new t70(16);
                System.arraycopy(bArr, 0, t70Var.a, 0, 2);
                t70Var.j(d36.a(fj5Var, t70Var.a, 2, 14));
                h23Var.f = 0;
                h23Var.f((int) (j3 - h23Var.d), false);
                zA = s0.a(t70Var, bq0Var, i2, x36Var);
            }
            if (zA) {
                break;
            }
            h23Var.f(1, false);
        }
        long j4 = h23Var.d + ((long) h23Var.f);
        long j5 = h23Var.c;
        if (j4 < j5 - j) {
            return this.c.a;
        }
        h23Var.f((int) (j5 - j4), false);
        return this.a.j;
    }
}
