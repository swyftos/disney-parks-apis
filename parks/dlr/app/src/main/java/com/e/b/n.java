package com.e.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class n {
    public int b;
    public int d;
    public int e;

    public static void a(int[] iArr) {
        for (int i = 0; i < iArr.length / 2; i++) {
            int i2 = iArr[i];
            iArr[i] = iArr[(iArr.length - i) - 1];
            iArr[(iArr.length - i) - 1] = i2;
        }
    }

    public static int d(int i) {
        int[][] iArr = e.d.a;
        return ((iArr[0][(i >>> 24) & 255] + iArr[1][(i >>> 16) & 255]) ^ iArr[2][(i >>> 8) & 255]) + iArr[3][i & 255];
    }
}
