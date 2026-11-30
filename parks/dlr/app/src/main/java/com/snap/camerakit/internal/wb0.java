package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wb0 {
    public final tb0 a;
    public final kw0 b;
    public final String c;
    public final byte[] d;
    public final String e;
    public final String f;
    public final Map g;
    public final boolean h;
    public final boolean i;

    public wb0(tb0 tb0Var, kw0 kw0Var, String str, byte[] bArr, String str2, String str3, Map map, boolean z, boolean z2) {
        vc0.j(map, "metadata");
        this.a = tb0Var;
        this.b = kw0Var;
        this.c = str;
        this.d = bArr;
        this.e = str2;
        this.f = str3;
        this.g = map;
        this.h = z;
        this.i = z2;
    }

    public final String a() {
        return this.f;
    }

    public final byte[] b() {
        return this.d;
    }

    public final tb0 c() {
        return this.a;
    }

    public final Map d() {
        return this.g;
    }

    public final String e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!wb0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        vc0.g(obj, "null cannot be cast to non-null type com.snap.camerakit.lenses.core.UriDataHandler.Request");
        wb0 wb0Var = (wb0) obj;
        return vc0.f(this.a, wb0Var.a) && vc0.f(this.b, wb0Var.b) && vc0.f(this.c, wb0Var.c) && Arrays.equals(this.d, wb0Var.d) && vc0.f(this.e, wb0Var.e) && vc0.f(this.f, wb0Var.f) && vc0.f(this.g, wb0Var.g) && this.h == wb0Var.h && this.i == wb0Var.i;
    }

    public final String f() {
        return this.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + ((Boolean.hashCode(this.h) + ((this.g.hashCode() + c21.a(this.f, c21.a(this.e, (Arrays.hashCode(this.d) + c21.a(this.c, (this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31, 31)) * 31, 31), 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request(id=");
        sb.append(this.a);
        sb.append(", lensId=");
        sb.append(this.b);
        sb.append(", uri=");
        sb.append(this.c);
        sb.append(", data=");
        sb.append(Arrays.toString(this.d));
        sb.append(", method=");
        sb.append(this.e);
        sb.append(", contentType=");
        sb.append(this.f);
        sb.append(", metadata=");
        sb.append(this.g);
        sb.append(", isUnary=");
        sb.append(this.h);
        sb.append(", hasRequestedCancellation=");
        return t42.a(sb, this.i, ')');
    }
}
