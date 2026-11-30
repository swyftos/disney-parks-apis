package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sj2 extends bu2 {
    public final tb0 a;
    public final kw0 b;
    public final List c;
    public final boolean d;

    public /* synthetic */ sj2(tb0 tb0Var, ArrayList arrayList, boolean z, int i) {
        this(tb0Var, sl0.a, (i & 4) != 0 ? y7.a : arrayList, (i & 8) != 0 ? false : z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sj2)) {
            return false;
        }
        sj2 sj2Var = (sj2) obj;
        return vc0.f(this.a, sj2Var.a) && vc0.f(this.b, sj2Var.b) && vc0.f(this.c, sj2Var.c) && this.d == sj2Var.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31)) * 31;
        boolean z = this.d;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return iHashCode + r2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shown(lensId=");
        sb.append(this.a);
        sb.append(", selectedMediaId=");
        sb.append(this.b);
        sb.append(", medias=");
        sb.append(this.c);
        sb.append(", allMediasFetched=");
        return t42.a(sb, this.d, ')');
    }

    public sj2(tb0 tb0Var, kw0 kw0Var, List list, boolean z) {
        vc0.j(tb0Var, "lensId");
        vc0.j(kw0Var, "selectedMediaId");
        vc0.j(list, "medias");
        this.a = tb0Var;
        this.b = kw0Var;
        this.c = list;
        this.d = z;
    }
}
