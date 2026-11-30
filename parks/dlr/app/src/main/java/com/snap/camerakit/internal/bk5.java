package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bk5 extends dn1 {
    public bk5(final bq0 bq0Var, int i, long j, long j2) {
        long j3;
        long j4;
        Objects.requireNonNull(bq0Var);
        w21 w21Var = new w21() { // from class: com.snap.camerakit.internal.ak5
            @Override // com.snap.camerakit.internal.w21
            public final long a(long j5) {
                return bq0Var.a(j5);
            }
        };
        aa5 aa5Var = new aa5(bq0Var, i);
        long j5 = bq0Var.j;
        long j6 = j5 == 0 ? -9223372036854775807L : (1000000 * j5) / ((long) bq0Var.e);
        int i2 = bq0Var.d;
        if (i2 > 0) {
            j3 = (((long) i2) + ((long) bq0Var.c)) / 2;
            j4 = 1;
        } else {
            int i3 = bq0Var.a;
            j3 = ((((i3 != bq0Var.b || i3 <= 0) ? 4096L : i3) * ((long) bq0Var.g)) * ((long) bq0Var.h)) / 8;
            j4 = 64;
        }
        super(w21Var, aa5Var, j6, j5, j, j2, j3 + j4, Math.max(6, bq0Var.c));
    }
}
