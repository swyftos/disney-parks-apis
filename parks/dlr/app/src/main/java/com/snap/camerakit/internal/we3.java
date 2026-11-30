package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class we3 {
    public Object[] a;
    public int b = 0;

    public we3(int i) {
        this.a = new Object[i * 2];
    }

    public final wf a() {
        int i;
        int i2 = this.b;
        Object[] objArr = this.a;
        if (i2 == 0) {
            return wf.g;
        }
        int[] iArr = null;
        if (i2 == 1) {
            qr3.b(objArr[0], objArr[1]);
            return new wf(null, objArr, 1);
        }
        gt0.g(i2, objArr.length >> 1);
        int iH = xz3.h(i2);
        if (i2 == 1) {
            qr3.b(objArr[0], objArr[1]);
        } else {
            int i3 = iH - 1;
            int[] iArr2 = new int[iH];
            Arrays.fill(iArr2, -1);
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = i4 * 2;
                Object obj = objArr[i5];
                Object obj2 = objArr[i5 + 1];
                qr3.b(obj, obj2);
                int iA = yx3.a(obj.hashCode());
                while (true) {
                    i = iA & i3;
                    int i6 = iArr2[i];
                    if (i6 == -1) {
                        break;
                    }
                    if (objArr[i6].equals(obj)) {
                        throw new IllegalArgumentException("Multiple entries with same key: " + obj + "=" + obj2 + " and " + objArr[i6] + "=" + objArr[i6 ^ 1]);
                    }
                    iA = i + 1;
                }
                iArr2[i] = i5;
            }
            iArr = iArr2;
        }
        return new wf(iArr, objArr, i2);
    }

    public final we3 b(Object obj, Object obj2) {
        c(this.b + 1);
        qr3.b(obj, obj2);
        Object[] objArr = this.a;
        int i = this.b;
        int i2 = i * 2;
        objArr[i2] = obj;
        objArr[i2 + 1] = obj2;
        this.b = i + 1;
        return this;
    }

    public final void c(int i) {
        int i2 = i * 2;
        Object[] objArr = this.a;
        if (i2 > objArr.length) {
            this.a = Arrays.copyOf(objArr, ig1.a(objArr.length, i2));
        }
    }
}
