package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import io.jsonwebtoken.JwtParser;
import java.util.EnumSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q46 implements y95 {
    public final String a;
    public final String b;
    public final zf4 c;
    public final EnumSet d;

    public q46(String str, String str2) {
        vc0.j(str, "studyName");
        vc0.j(str2, "variable");
        this.a = str;
        this.b = str2;
        this.c = new zf4(String.class, Utils.Str.EMPTY_STRING);
        this.d = zz4.READ_ONLY;
    }

    @Override // com.snap.camerakit.internal.y95
    public final EnumSet a() {
        return this.d;
    }

    @Override // com.snap.camerakit.internal.y95
    public final zf4 b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q46)) {
            return false;
        }
        q46 q46Var = (q46) obj;
        return vc0.f(this.a, q46Var.a) && vc0.f(this.b, q46Var.b);
    }

    @Override // com.snap.camerakit.internal.y95
    public final String getName() {
        return this.a + JwtParser.SEPARATOR_CHAR + this.b;
    }

    public final int hashCode() {
        return c21.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CoreDynamicConfigurationKey(studyName=");
        sb.append(this.a);
        sb.append(", variable=");
        return ej1.a(sb, this.b, ", defaultValue=)");
    }
}
