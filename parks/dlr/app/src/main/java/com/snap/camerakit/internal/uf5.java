package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uf5 extends rp5 {
    public final z33 a;
    public final ny0 b;
    public final long c;
    public final long d;

    public uf5(z33 z33Var, ny0 ny0Var, long j, long j2) {
        vc0.j(z33Var, "content");
        vc0.j(ny0Var, "networkTransport");
        this.a = z33Var;
        this.b = ny0Var;
        this.c = j;
        this.d = j2;
    }

    @Override // com.snap.camerakit.internal.rp5
    public final z33 a() {
        return this.a;
    }

    @Override // com.snap.camerakit.internal.rp5
    public final ny0 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uf5)) {
            return false;
        }
        uf5 uf5Var = (uf5) obj;
        return vc0.f(this.a, uf5Var.a) && this.b == uf5Var.b && this.c == uf5Var.c && this.d == uf5Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + zj1.a(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "Download.End.Success(\n\turi=" + this.a.a.a + ", \n\tsha256=" + this.a.b + ", \n\tnetworkReachability=" + this.b + ", \n\tlatencyMillis=" + this.c + "\n)";
    }
}
