package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yy1 {
    public static final my5 e = new jq();
    public final ri2 a;
    public final int[] b;
    public final int c;
    public final boolean[] d;

    public yy1(ri2 ri2Var, int[] iArr, int i, boolean[] zArr) {
        int i2 = ri2Var.a;
        if (i2 != iArr.length || i2 != zArr.length) {
            throw new IllegalArgumentException();
        }
        this.a = ri2Var;
        this.b = (int[]) iArr.clone();
        this.c = i;
        this.d = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yy1.class == obj.getClass()) {
            yy1 yy1Var = (yy1) obj;
            if (this.c == yy1Var.c && this.a.equals(yy1Var.a) && Arrays.equals(this.b, yy1Var.b) && Arrays.equals(this.d, yy1Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.d) + ((((Arrays.hashCode(this.b) + (this.a.hashCode() * 31)) * 31) + this.c) * 31);
    }
}
