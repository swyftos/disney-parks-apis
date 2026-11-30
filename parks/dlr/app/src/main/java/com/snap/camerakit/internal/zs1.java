package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zs1 {
    public final ox2 a;
    public final ox2 b;

    public zs1(ox2 ox2Var, ox2 ox2Var2) {
        this.a = ox2Var;
        this.b = ox2Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zs1.class == obj.getClass()) {
            zs1 zs1Var = (zs1) obj;
            if (this.a.equals(zs1Var.a) && this.b.equals(zs1Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.a);
        if (this.a.equals(this.b)) {
            str = Utils.Str.EMPTY_STRING;
        } else {
            str = ", " + this.b;
        }
        return ej1.a(sb, str, "]");
    }
}
