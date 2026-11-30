package com.google.common.primitives;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class a {
    public static int a(boolean z, boolean z2) {
        return Boolean.compare(z, z2);
    }

    public static boolean b(boolean[] zArr, boolean z) {
        for (boolean z2 : zArr) {
            if (z2 == z) {
                return true;
            }
        }
        return false;
    }
}
