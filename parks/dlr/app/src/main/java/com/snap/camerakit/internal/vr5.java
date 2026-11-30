package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class vr5 {
    public static final int[] a = new int[0];
    public static final String[] b = new String[0];
    public static final byte[] c = new byte[0];

    public static final int a(sw2 sw2Var, int i) {
        int i2 = sw2Var.d;
        sw2Var.i(i);
        int i3 = 1;
        while (sw2Var.p() == i) {
            sw2Var.i(i);
            i3++;
        }
        sw2Var.f(i2);
        return i3;
    }
}
