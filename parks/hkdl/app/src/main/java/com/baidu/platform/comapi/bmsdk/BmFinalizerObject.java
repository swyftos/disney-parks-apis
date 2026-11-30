package com.baidu.platform.comapi.bmsdk;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class BmFinalizerObject {
    private BmFinalizerObject() {
    }

    public static void a(long j) {
        if (j != 0) {
            nativeFinalizer(j);
        }
    }

    private static native void nativeFinalizer(long j);
}
