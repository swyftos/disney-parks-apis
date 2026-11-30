package org.chromium.base;

import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class MemoryPressureListener {
    private static o<io0.a> a;

    public static void a(io0.a aVar) {
        ThreadUtils.c();
        if (a == null) {
            a = new o<>();
        }
        a.h(aVar);
    }

    @CalledByNative
    private static void addNativeCallback() {
        ThreadUtils.c();
        a(new io0.a() { // from class: org.chromium.base.n
        });
    }
}
