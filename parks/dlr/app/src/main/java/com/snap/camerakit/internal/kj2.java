package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class kj2 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public kj2(kj2 kj2Var) {
        this.a = kj2Var.a;
        this.b = kj2Var.b;
        this.c = kj2Var.c;
        this.d = kj2Var.d;
        this.e = kj2Var.e;
    }

    public final boolean a() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kj2)) {
            return false;
        }
        kj2 kj2Var = (kj2) obj;
        return this.a.equals(kj2Var.a) && this.b == kj2Var.b && this.c == kj2Var.c && this.d == kj2Var.d && this.e == kj2Var.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public kj2(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }
}
