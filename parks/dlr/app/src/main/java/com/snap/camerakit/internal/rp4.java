package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rp4 {
    public final long a;
    public final ps2 b;
    public final int c;
    public final i6 d;
    public final long e;
    public final ps2 f;
    public final int g;
    public final i6 h;
    public final long i;
    public final long j;

    public rp4(long j, ps2 ps2Var, int i, i6 i6Var, long j2, ps2 ps2Var2, int i2, i6 i6Var2, long j3, long j4) {
        this.a = j;
        this.b = ps2Var;
        this.c = i;
        this.d = i6Var;
        this.e = j2;
        this.f = ps2Var2;
        this.g = i2;
        this.h = i6Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rp4.class == obj.getClass()) {
            rp4 rp4Var = (rp4) obj;
            if (this.a == rp4Var.a && this.c == rp4Var.c && this.e == rp4Var.e && this.g == rp4Var.g && this.i == rp4Var.i && this.j == rp4Var.j && ur3.a(this.b, rp4Var.b) && ur3.a(this.d, rp4Var.d) && ur3.a(this.f, rp4Var.f) && ur3.a(this.h, rp4Var.h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j)});
    }
}
