package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rp1 extends pz1 {
    public final tb0 a;
    public final gr b;
    public final gr c;
    public final long d;

    public rp1(tb0 tb0Var, gr grVar, gr grVar2, long j) {
        this.a = tb0Var;
        this.b = grVar;
        this.c = grVar2;
        this.d = j;
    }

    @Override // com.snap.camerakit.internal.pz1
    public final tb0 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rp1)) {
            return false;
        }
        rp1 rp1Var = (rp1) obj;
        return vc0.f(this.a, rp1Var.a) && vc0.f(this.b, rp1Var.b) && vc0.f(this.c, rp1Var.c) && this.d == rp1Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Video(id=");
        sb.append(this.a);
        sb.append(", uri=");
        sb.append(this.b);
        sb.append(", thumbnailUri=");
        sb.append(this.c);
        sb.append(", durationMs=");
        return w95.a(sb, this.d, ')');
    }
}
