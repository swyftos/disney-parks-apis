package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zd1 {
    public long[] a = new long[10];
    public Object[] b = new Object[10];
    public int c;
    public int d;

    public final synchronized void a() {
        this.c = 0;
        this.d = 0;
        Arrays.fill(this.b, (Object) null);
    }

    public final synchronized Object b() {
        Object obj;
        int i = this.d;
        obj = null;
        if (i != 0) {
            if (i <= 0) {
                throw new IllegalStateException();
            }
            Object[] objArr = this.b;
            int i2 = this.c;
            Object obj2 = objArr[i2];
            objArr[i2] = null;
            this.c = (i2 + 1) % objArr.length;
            this.d = i - 1;
            obj = obj2;
        }
        return obj;
    }
}
