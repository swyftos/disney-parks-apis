package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e91 {
    public final gp0 a;
    public final Map b;
    public final String c;
    public final boolean d;

    public e91(gp0 gp0Var, Map map, String str, boolean z) {
        this.a = gp0Var;
        this.b = map;
        this.c = str;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e91)) {
            return false;
        }
        e91 e91Var = (e91) obj;
        return vc0.f(this.a, e91Var.a) && vc0.f(this.b, e91Var.b) && vc0.f(this.c, e91Var.c) && this.d == e91Var.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final int hashCode() {
        int iA = c21.a(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
        boolean z = this.d;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        return iA + r3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LensAdjustmentProperties(lens=");
        sb.append(this.a);
        sb.append(", converters=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", renderAboveLens=");
        return t42.a(sb, this.d, ')');
    }
}
