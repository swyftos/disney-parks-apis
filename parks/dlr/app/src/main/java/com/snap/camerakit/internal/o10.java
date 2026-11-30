package com.snap.camerakit.internal;

import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class o10 {
    public static void a(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            throw new UnsupportedOperationException("Interface can't be instantiated! Interface name: ".concat(cls.getName()));
        }
        if (Modifier.isAbstract(modifiers)) {
            throw new UnsupportedOperationException("Abstract class can't be instantiated! Class name: ".concat(cls.getName()));
        }
    }

    public abstract Object b(Class cls);
}
