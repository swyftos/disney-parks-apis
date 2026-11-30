package org.chromium.base;

import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: classes10.dex */
public class MemoryPressureListener {
    private static o<yp0.a> a;

    public static void a(yp0.a aVar) {
        ThreadUtils.c();
        if (a == null) {
            a = new o<>();
        }
        a.h(aVar);
    }

    @CalledByNative
    private static void addNativeCallback() {
        ThreadUtils.c();
        a(new yp0.a() { // from class: org.chromium.base.n
        });
    }
}
