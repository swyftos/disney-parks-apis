package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v0 {
    public int a;
    public final int[] b = new int[10];

    public final void a(int i, int i2) {
        int[] iArr = this.b;
        if (i >= iArr.length) {
            return;
        }
        this.a = (1 << i) | this.a;
        iArr[i] = i2;
    }

    public final boolean b(int i) {
        return (this.a & (1 << i)) != 0;
    }
}
