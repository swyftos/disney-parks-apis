package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xz5 extends p96 {
    public final z33 a;

    public xz5(z33 z33Var) {
        vc0.j(z33Var, "content");
        this.a = z33Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xz5) && vc0.f(this.a, ((xz5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Download.Start(\n\turi=");
        sb.append(this.a.a.a);
        sb.append(", \n\tsha256=");
        return ej1.a(sb, this.a.b, "\n)");
    }
}
