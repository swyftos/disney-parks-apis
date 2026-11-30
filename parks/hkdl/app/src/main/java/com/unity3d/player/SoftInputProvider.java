package com.unity3d.player;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
abstract class SoftInputProvider {
    public static int a() {
        int iNativeGetSoftInputType = nativeGetSoftInputType();
        for (int i : wk0.a.b(3)) {
            if (wk0.d.a(i) == iNativeGetSoftInputType) {
                return i;
            }
        }
        return 1;
    }

    private static final native int nativeGetSoftInputType();
}
