package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x55 extends rp5 {
    public final z33 a;
    public final ny0 b;
    public final int c;

    public x55(z33 z33Var, ny0 ny0Var, int i) {
        vc0.j(z33Var, "content");
        vc0.j(ny0Var, "networkTransport");
        this.a = z33Var;
        this.b = ny0Var;
        this.c = i;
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
        if (!(obj instanceof x55)) {
            return false;
        }
        x55 x55Var = (x55) obj;
        return vc0.f(this.a, x55Var.a) && this.b == x55Var.b && this.c == x55Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Download.End.Success(\n\turi=" + this.a.a.a + ", \n\tsha256=" + this.a.b + ", \n\tnetworkReachability=" + this.b + ", \n\tcode=" + this.c + "\n)";
    }
}
