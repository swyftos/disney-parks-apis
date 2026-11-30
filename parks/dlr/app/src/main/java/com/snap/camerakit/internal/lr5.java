package com.snap.camerakit.internal;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class lr5 extends zw1 {
    @Override // com.snap.camerakit.internal.zw1
    public final void a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        vc0.j(th, "cause");
        vc0.j(th2, "exception");
        Integer num = mh5.a;
        if (num == null || num.intValue() >= 19) {
            th.addSuppressed(th2);
        } else {
            super.a(th, th2);
        }
    }
}
