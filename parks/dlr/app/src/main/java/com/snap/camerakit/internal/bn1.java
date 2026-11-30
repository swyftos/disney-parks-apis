package com.snap.camerakit.internal;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class bn1 {
    public static final Method a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        vc0.i(methods, "throwableMethods");
        int length = methods.length;
        int i = 0;
        while (true) {
            method = null;
            if (i >= length) {
                break;
            }
            Method method2 = methods[i];
            if (vc0.f(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                vc0.i(parameterTypes, "it.parameterTypes");
                if (vc0.f(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i++;
        }
        a = method;
        int length2 = methods.length;
        for (int i2 = 0; i2 < length2 && !vc0.f(methods[i2].getName(), "getSuppressed"); i2++) {
        }
    }
}
