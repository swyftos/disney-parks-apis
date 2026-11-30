package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dr extends sb0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final long g;

    public dr(String str, String str2, String str3, String str4, String str5, String str6, long j) {
        vc0.j(str, Constants.versionKey);
        vc0.j(str2, "renderer");
        vc0.j(str3, "vendor");
        vc0.j(str4, "shaderVersion");
        vc0.j(str5, "shadingLanguageVersion");
        vc0.j(str6, "extensions");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dr)) {
            return false;
        }
        dr drVar = (dr) obj;
        return vc0.f(this.a, drVar.a) && vc0.f(this.b, drVar.b) && vc0.f(this.c, drVar.c) && vc0.f(this.d, drVar.d) && vc0.f(this.e, drVar.e) && vc0.f(this.f, drVar.f) && this.g == drVar.g;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + c21.a(this.f, c21.a(this.e, c21.a(this.d, c21.a(this.c, c21.a(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpenGlInfo(version=");
        sb.append(this.a);
        sb.append(", renderer=");
        sb.append(this.b);
        sb.append(", vendor=");
        sb.append(this.c);
        sb.append(", shaderVersion=");
        sb.append(this.d);
        sb.append(", shadingLanguageVersion=");
        sb.append(this.e);
        sb.append(", extensions=");
        sb.append(this.f);
        sb.append(", timestamp=");
        return w95.a(sb, this.g, ')');
    }
}
