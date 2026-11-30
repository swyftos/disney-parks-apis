package com.snap.camerakit.internal;

import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j03 {
    public final t70 a = new t70(8);
    public int b;

    public final long a(h23 h23Var) {
        int i = 0;
        h23Var.g(this.a.a, 0, 1, false);
        int i2 = this.a.a[0] & UByte.MAX_VALUE;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        h23Var.g(this.a.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (this.a.a[i] & UByte.MAX_VALUE) + (i5 << 8);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }
}
