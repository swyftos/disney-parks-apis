package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dt4 {
    public final Object a;
    public final int b;
    public final jv4 c;
    public final Object d;
    public final int e;
    public final long f;
    public final long g;
    public final int h;
    public final int i;

    static {
        new jq();
    }

    public dt4(Object obj, int i, jv4 jv4Var, Object obj2, int i2, long j, long j2, int i3, int i4) {
        this.a = obj;
        this.b = i;
        this.c = jv4Var;
        this.d = obj2;
        this.e = i2;
        this.f = j;
        this.g = j2;
        this.h = i3;
        this.i = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dt4.class == obj.getClass()) {
            dt4 dt4Var = (dt4) obj;
            if (this.b == dt4Var.b && this.e == dt4Var.e && this.f == dt4Var.f && this.g == dt4Var.g && this.h == dt4Var.h && this.i == dt4Var.i && ur3.a(this.a, dt4Var.a) && ur3.a(this.d, dt4Var.d) && ur3.a(this.c, dt4Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Integer.valueOf(this.b), this.c, this.d, Integer.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g), Integer.valueOf(this.h), Integer.valueOf(this.i)});
    }
}
