package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r56 extends cc {
    public final String b;
    public final long c;
    public final long d;

    public r56(String str, long j, long j2) {
        vc0.j(str, "name");
        this.b = str;
        this.c = j;
        this.d = j2;
    }

    @Override // com.snap.camerakit.internal.cc
    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!r56.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        vc0.g(obj, "null cannot be cast to non-null type com.snap.camerakit.metrics.OperationalMetric.Timer");
        r56 r56Var = (r56) obj;
        return vc0.f(this.b, r56Var.b) && this.c == r56Var.c && this.d == r56Var.d && vc0.f(this.a, r56Var.a);
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.c;
    }

    public final int hashCode() {
        return this.a.hashCode() + zj1.a(this.d, zj1.a(this.c, this.b.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "Timer(\n\tname='" + this.b + "', \n\ttimestamp=" + this.c + ", \n\tvalue=" + this.d + ", \n\tdimensions=" + this.a + "\n)";
    }
}
