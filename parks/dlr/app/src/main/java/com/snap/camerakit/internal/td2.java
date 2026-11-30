package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class td2 {
    public static final td2 d = new td2(null, null, 7);
    public final float[] a;
    public final Integer b;
    public final Integer c;

    public td2(Integer num, Integer num2, int i) {
        num = (i & 2) != 0 ? null : num;
        num2 = (i & 4) != 0 ? null : num2;
        this.a = null;
        this.b = num;
        this.c = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!td2.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        vc0.g(obj, "null cannot be cast to non-null type com.snap.camerakit.lenses.core.FilterApplicator.RenderInfo");
        td2 td2Var = (td2) obj;
        return Arrays.equals(this.a, td2Var.a) && vc0.f(this.b, td2Var.b) && vc0.f(this.c, td2Var.c);
    }

    public final int hashCode() {
        float[] fArr = this.a;
        int iHashCode = (fArr != null ? Arrays.hashCode(fArr) : 0) * 31;
        Integer num = this.b;
        int iIntValue = (iHashCode + (num != null ? num.intValue() : 0)) * 31;
        Integer num2 = this.c;
        return iIntValue + (num2 != null ? num2.intValue() : 0);
    }

    public final String toString() {
        return "RenderInfo(zoneShape=" + Arrays.toString(this.a) + ", renderOrder=" + this.b + ", chainGroup=" + this.c + ')';
    }
}
