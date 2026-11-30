package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mf4 implements Cloneable {
    public static final np4 d = new np4();
    public int[] a;
    public np4[] b;
    public int c;

    public mf4(int i) {
        int i2 = i * 4;
        for (int i3 = 4; i3 < 32; i3++) {
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
        }
        int i5 = i2 / 4;
        this.a = new int[i5];
        this.b = new np4[i5];
        this.c = 0;
    }

    public final Object clone() {
        int i = this.c;
        mf4 mf4Var = new mf4(i);
        System.arraycopy(this.a, 0, mf4Var.a, 0, i);
        for (int i2 = 0; i2 < i; i2++) {
            np4 np4Var = this.b[i2];
            if (np4Var != null) {
                mf4Var.b[i2] = np4Var.clone();
            }
        }
        mf4Var.c = i;
        return mf4Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mf4)) {
            return false;
        }
        mf4 mf4Var = (mf4) obj;
        int i = this.c;
        if (i != mf4Var.c) {
            return false;
        }
        int[] iArr = this.a;
        int[] iArr2 = mf4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        np4[] np4VarArr = this.b;
        np4[] np4VarArr2 = mf4Var.b;
        int i3 = this.c;
        for (int i4 = 0; i4 < i3; i4++) {
            if (!np4VarArr[i4].equals(np4VarArr2[i4])) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 17;
        for (int i = 0; i < this.c; i++) {
            iHashCode = (((iHashCode * 31) + this.a[i]) * 31) + this.b[i].hashCode();
        }
        return iHashCode;
    }
}
