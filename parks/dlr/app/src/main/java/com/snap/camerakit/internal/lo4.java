package com.snap.camerakit.internal;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class lo4 {
    public static void a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        vc0.j(th, "<this>");
        vc0.j(th2, "exception");
        if (th != th2) {
            e72.a.a(th, th2);
        }
    }
}
