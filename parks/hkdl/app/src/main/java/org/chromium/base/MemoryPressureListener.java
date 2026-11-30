package org.chromium.base;

import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class MemoryPressureListener {
    private static p<fo0.a> a;

    public static void a(fo0.a aVar) {
        ThreadUtils.c();
        if (a == null) {
            a = new p<>();
        }
        a.g(aVar);
    }

    @CalledByNative
    private static void addNativeCallback() {
        ThreadUtils.c();
        a(new fo0.a() { // from class: org.chromium.base.o
        });
    }
}
