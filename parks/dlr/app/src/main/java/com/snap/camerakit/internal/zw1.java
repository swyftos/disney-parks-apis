package com.snap.camerakit.internal;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class zw1 {
    public void a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        vc0.j(th, "cause");
        vc0.j(th2, "exception");
        Method method = bn1.a;
        if (method != null) {
            method.invoke(th, th2);
        }
    }
}
