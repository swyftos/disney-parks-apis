package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wo5 extends u86 {
    public final tb0 a;
    public final String b;
    public final boolean c;

    public /* synthetic */ wo5(tb0 tb0Var, boolean z, int i) {
        this(tb0Var, Utils.Str.EMPTY_STRING, (i & 4) != 0 ? false : z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wo5)) {
            return false;
        }
        wo5 wo5Var = (wo5) obj;
        return vc0.f(this.a, wo5Var.a) && vc0.f(this.b, wo5Var.b) && this.c == wo5Var.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final int hashCode() {
        int iA = c21.a(this.b, this.a.a.hashCode() * 31, 31);
        boolean z = this.c;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        return iA + r3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Displayed(hintId=");
        sb.append(this.a);
        sb.append(", hintTranslation=");
        sb.append(this.b);
        sb.append(", autoHide=");
        return t42.a(sb, this.c, ')');
    }

    public wo5(tb0 tb0Var, String str, boolean z) {
        vc0.j(tb0Var, "hintId");
        vc0.j(str, "hintTranslation");
        this.a = tb0Var;
        this.b = str;
        this.c = z;
    }
}
