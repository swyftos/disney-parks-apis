package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qa1 {
    public final tb0 a;
    public final Map b;
    public final r01 c;
    public final gg0 d;
    public final int e;
    public final String f;

    public qa1(tb0 tb0Var, Map map, r01 r01Var, gg0 gg0Var, int i, String str) {
        vc0.j(tb0Var, "id");
        vc0.j(map, Constants.resourcesKey);
        vc0.j(r01Var, "type");
        vc0.j(gg0Var, "requestTiming");
        this.a = tb0Var;
        this.b = map;
        this.c = r01Var;
        this.d = gg0Var;
        this.e = i;
        this.f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qa1)) {
            return false;
        }
        qa1 qa1Var = (qa1) obj;
        return vc0.f(this.a, qa1Var.a) && vc0.f(this.b, qa1Var.b) && this.c == qa1Var.c && this.d == qa1Var.d && this.e == qa1Var.e && vc0.f(this.f, qa1Var.f);
    }

    public final int hashCode() {
        int iA = xn2.a(this.e, (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31)) * 31)) * 31, 31);
        String str = this.f;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AssetsManifestItem(id=");
        sb.append(this.a);
        sb.append(", resources=");
        sb.append(this.b);
        sb.append(", type=");
        sb.append(this.c);
        sb.append(", requestTiming=");
        sb.append(this.d);
        sb.append(", scale=");
        sb.append(this.e);
        sb.append(", originalFilename=");
        return vd5.a(sb, this.f, ')');
    }

    public /* synthetic */ qa1(tb0 tb0Var, Map map, r01 r01Var, gg0 gg0Var, int i) {
        this(tb0Var, (i & 2) != 0 ? bi.a : map, r01Var, (i & 8) != 0 ? gg0.ON_DEMAND : gg0Var, 1, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public qa1(tb0 tb0Var, gr grVar, String str, r01 r01Var, gg0 gg0Var, tj tjVar, int i) {
        gg0 gg0Var2 = (i & 32) != 0 ? gg0.ON_DEMAND : gg0Var;
        Object obj = (i & n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER) != 0 ? gj5.b : tjVar;
        vc0.j(tb0Var, "id");
        vc0.j(r01Var, "type");
        vc0.j(gg0Var2, "requestTiming");
        vc0.j(obj, "resourceFormat");
        this(tb0Var, i45.b(new y56(obj, new g95(grVar, null, str, null))), r01Var, gg0Var2, 1, null);
    }
}
