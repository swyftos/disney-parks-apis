package com.snap.camerakit.internal;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class sx {
    public static final void a(AutoCloseable autoCloseable, Throwable th) throws IllegalAccessException, InvocationTargetException {
        if (th == null) {
            androidx.activity.l0.a(autoCloseable);
            return;
        }
        try {
            androidx.activity.l0.a(autoCloseable);
        } catch (Throwable th2) {
            lo4.a(th, th2);
        }
    }
}
