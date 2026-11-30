package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ch5 extends b16 {
    public final tb0 a;
    public final Map b;
    public final y c;
    public final fr0 d;

    public ch5(tb0 tb0Var, Map map, y yVar, fr0 fr0Var) {
        vc0.j(tb0Var, "lensId");
        vc0.j(map, Constants.resourcesKey);
        vc0.j(yVar, "resourceFormat");
        this.a = tb0Var;
        this.b = map;
        this.c = yVar;
        this.d = fr0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ch5)) {
            return false;
        }
        ch5 ch5Var = (ch5) obj;
        return vc0.f(this.a, ch5Var.a) && vc0.f(this.b, ch5Var.b) && vc0.f(this.c, ch5Var.c) && vc0.f(this.d, ch5Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31)) * 31;
        fr0 fr0Var = this.d;
        return iHashCode + (fr0Var == null ? 0 : fr0Var.hashCode());
    }

    public final String toString() {
        return "FallbackContent(lensId=" + this.a + ", resources=" + this.b + ", resourceFormat=" + this.c + ", lensSource=" + this.d + ')';
    }
}
