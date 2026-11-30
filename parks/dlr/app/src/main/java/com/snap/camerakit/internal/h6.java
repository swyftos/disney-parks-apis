package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h6 extends jg {
    public final z33 a;
    public final String b;

    public h6(z33 z33Var, String str) {
        vc0.j(z33Var, "content");
        this.a = z33Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h6)) {
            return false;
        }
        h6 h6Var = (h6) obj;
        return vc0.f(this.a, h6Var.a) && vc0.f(this.b, h6Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Validation.Failure(\n\turi=");
        sb.append(this.a.a.a);
        sb.append(", \n\texpectedSha256=");
        sb.append(this.a.b);
        sb.append(",\n\tobservedSha256=");
        return ej1.a(sb, this.b, "\n)");
    }
}
