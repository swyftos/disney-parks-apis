package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ji0 {
    public final ri2 a;
    public final int b;
    public final int[] c;
    public final th4[] d;
    public int e;

    public ji0(ri2 ri2Var, int[] iArr) {
        if (iArr.length <= 0) {
            throw new IllegalStateException();
        }
        ri2Var.getClass();
        this.a = ri2Var;
        int length = iArr.length;
        this.b = length;
        this.d = new th4[length];
        for (int i = 0; i < iArr.length; i++) {
            this.d[i] = ri2Var.b[iArr[i]];
        }
        Arrays.sort(this.d, new Comparator() { // from class: com.snap.camerakit.internal.ci0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ji0.a((th4) obj, (th4) obj2);
            }
        });
        this.c = new int[this.b];
        int i2 = 0;
        while (true) {
            int i3 = this.b;
            if (i2 >= i3) {
                long[] jArr = new long[i3];
                return;
            }
            int[] iArr2 = this.c;
            th4 th4Var = this.d[i2];
            int i4 = 0;
            while (true) {
                th4[] th4VarArr = ri2Var.b;
                if (i4 >= th4VarArr.length) {
                    i4 = -1;
                    break;
                } else if (th4Var == th4VarArr[i4]) {
                    break;
                } else {
                    i4++;
                }
            }
            iArr2[i2] = i4;
            i2++;
        }
    }

    public static /* synthetic */ int a(th4 th4Var, th4 th4Var2) {
        return th4Var2.h - th4Var.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ji0 ji0Var = (ji0) obj;
            if (this.a == ji0Var.a && Arrays.equals(this.c, ji0Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.e == 0) {
            this.e = Arrays.hashCode(this.c) + (System.identityHashCode(this.a) * 31);
        }
        return this.e;
    }
}
