package androidx.media3.exoplayer;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class m1 {
    public final b7.d0.b a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;

    m1(b7.d0.b bVar, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4, boolean z10) {
        boolean z11 = true;
        com.google.common.base.s.d(!z10 || z3);
        com.google.common.base.s.d(!z4 || z3);
        if (z2 && (z3 || z4 || z10)) {
            z11 = false;
        }
        com.google.common.base.s.d(z11);
        this.a = bVar;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
        this.j = z10;
    }

    public m1 a(long j) {
        return j == this.c ? this : new m1(this.a, this.b, j, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
    }

    public m1 b(long j) {
        return j == this.b ? this : new m1(this.a, j, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m1.class == obj.getClass()) {
            m1 m1Var = (m1) obj;
            if (this.b == m1Var.b && this.c == m1Var.c && this.d == m1Var.d && this.e == m1Var.e && this.f == m1Var.f && this.g == m1Var.g && this.h == m1Var.h && this.i == m1Var.i && this.j == m1Var.j && Objects.equals(this.a, m1Var.a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.a.hashCode()) * 31) + ((int) this.b)) * 31) + ((int) this.c)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0)) * 31) + (this.j ? 1 : 0);
    }
}
