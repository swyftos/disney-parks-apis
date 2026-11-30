package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class be3 extends dz3 {
    public final gr b;
    public final wj0 c;
    public final String d;

    public be3(gr grVar, wj0 wj0Var, String str) {
        super(grVar);
        this.b = grVar;
        this.c = wj0Var;
        this.d = str;
    }

    @Override // com.snap.camerakit.internal.dz3
    public final gr a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof be3)) {
            return false;
        }
        be3 be3Var = (be3) obj;
        return vc0.f(this.b, be3Var.b) && vc0.f(this.c, be3Var.c) && vc0.f(this.d, be3Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Resolvable(uri=");
        sb.append(this.b);
        sb.append(", content=");
        sb.append(this.c);
        sb.append(", cacheKey=");
        return vd5.a(sb, this.d, ')');
    }
}
