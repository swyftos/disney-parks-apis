package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jh5 extends hr5 implements gc0 {
    public final gh a;
    public final gr b;
    public final xm0 c;
    public final ec2 d;

    /* JADX WARN: Multi-variable type inference failed */
    public jh5(gh ghVar, gr grVar, xm0 xm0Var, hc hcVar) {
        vc0.j(ghVar, "opener");
        vc0.j(grVar, "uri");
        vc0.j(xm0Var, "payload");
        this.a = ghVar;
        this.b = grVar;
        this.c = xm0Var;
        this.d = (ec2) hcVar;
    }

    @Override // com.snap.camerakit.internal.hr5
    public final xm0 a() {
        return this.c;
    }

    @Override // com.snap.camerakit.internal.hr5
    public final gr b() {
        return this.b;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.a.c();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jh5)) {
            return false;
        }
        jh5 jh5Var = (jh5) obj;
        return vc0.f(this.a, jh5Var.a) && vc0.f(this.b, jh5Var.b) && vc0.f(this.c, jh5Var.c) && vc0.f(this.d, jh5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.a.o();
    }

    public final String toString() {
        return "WithContentOpened(opener=" + this.a + ", uri=" + this.b + ", payload=" + this.c + ", onResourceConsumed=" + this.d + ')';
    }
}
