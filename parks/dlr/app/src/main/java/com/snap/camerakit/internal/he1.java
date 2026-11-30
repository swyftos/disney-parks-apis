package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class he1 extends c5 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final rt2 f;
    public final long g;

    public he1(String str, String str2, String str3, int i, int i2, rt2 rt2Var, long j) {
        vc0.j(str, "lensId");
        vc0.j(str2, "interactionName");
        vc0.j(str3, "interactionValue");
        vc0.j(rt2Var, "cameraType");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = i2;
        this.f = rt2Var;
        this.g = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof he1)) {
            return false;
        }
        he1 he1Var = (he1) obj;
        return vc0.f(this.a, he1Var.a) && vc0.f(this.b, he1Var.b) && vc0.f(this.c, he1Var.c) && this.d == he1Var.d && this.e == he1Var.e && this.f == he1Var.f && this.g == he1Var.g;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + ((this.f.hashCode() + xn2.a(this.e, xn2.a(this.d, c21.a(this.c, c21.a(this.b, this.a.hashCode() * 31, 31), 31), 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LensAnalytics(lensId=");
        sb.append(this.a);
        sb.append(", interactionName=");
        sb.append(this.b);
        sb.append(", interactionValue=");
        sb.append(this.c);
        sb.append(", sessionTotalCount=");
        sb.append(this.d);
        sb.append(", actionSequenceCount=");
        sb.append(this.e);
        sb.append(", cameraType=");
        sb.append(this.f);
        sb.append(", timestamp=");
        return w95.a(sb, this.g, ')');
    }
}
