package com.snap.camerakit.internal;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uv1 extends b62 {
    public final ByteBuffer a;
    public final int b;
    public final int c;

    public uv1(int i, int i2, ByteBuffer byteBuffer) {
        vc0.j(byteBuffer, "buffer");
        this.a = byteBuffer;
        this.b = i;
        this.c = i2;
    }

    public final ByteBuffer a() {
        return this.a;
    }

    public final int b() {
        return this.c;
    }

    public final int c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uv1)) {
            return false;
        }
        uv1 uv1Var = (uv1) obj;
        return vc0.f(this.a, uv1Var.a) && this.b == uv1Var.b && this.c == uv1Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + xn2.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NV21Frame(buffer=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        return uh0.a(sb, this.c, ')');
    }
}
