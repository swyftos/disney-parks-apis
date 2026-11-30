package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class e72 {
    public static final zw1 a;

    static {
        zw1 zw1Var;
        try {
            Object objNewInstance = n16.class.newInstance();
            vc0.i(objNewInstance, "forName(\"kotlin.internal…entations\").newInstance()");
            try {
                try {
                    zw1Var = (zw1) objNewInstance;
                } catch (ClassCastException e) {
                    ClassLoader classLoader = objNewInstance.getClass().getClassLoader();
                    ClassLoader classLoader2 = zw1.class.getClassLoader();
                    if (vc0.f(classLoader, classLoader2)) {
                        throw e;
                    }
                    throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader + ", base type classloader: " + classLoader2, e);
                }
            } catch (ClassNotFoundException unused) {
                Object objNewInstance2 = lr5.class.newInstance();
                vc0.i(objNewInstance2, "forName(\"kotlin.internal…entations\").newInstance()");
                try {
                    try {
                        zw1Var = (zw1) objNewInstance2;
                    } catch (ClassNotFoundException unused2) {
                        zw1Var = new zw1();
                    }
                } catch (ClassCastException e2) {
                    ClassLoader classLoader3 = objNewInstance2.getClass().getClassLoader();
                    ClassLoader classLoader4 = zw1.class.getClassLoader();
                    if (vc0.f(classLoader3, classLoader4)) {
                        throw e2;
                    }
                    throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader3 + ", base type classloader: " + classLoader4, e2);
                }
            }
        } catch (ClassNotFoundException unused3) {
            Object objNewInstance3 = Class.forName("kotlin.internal.JRE8PlatformImplementations").newInstance();
            vc0.i(objNewInstance3, "forName(\"kotlin.internal…entations\").newInstance()");
            try {
                try {
                    zw1Var = (zw1) objNewInstance3;
                } catch (ClassNotFoundException unused4) {
                    Object objNewInstance4 = Class.forName("kotlin.internal.JRE7PlatformImplementations").newInstance();
                    vc0.i(objNewInstance4, "forName(\"kotlin.internal…entations\").newInstance()");
                    try {
                        zw1Var = (zw1) objNewInstance4;
                    } catch (ClassCastException e3) {
                        ClassLoader classLoader5 = objNewInstance4.getClass().getClassLoader();
                        ClassLoader classLoader6 = zw1.class.getClassLoader();
                        if (vc0.f(classLoader5, classLoader6)) {
                            throw e3;
                        }
                        throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader5 + ", base type classloader: " + classLoader6, e3);
                    }
                }
            } catch (ClassCastException e4) {
                ClassLoader classLoader7 = objNewInstance3.getClass().getClassLoader();
                ClassLoader classLoader8 = zw1.class.getClassLoader();
                if (vc0.f(classLoader7, classLoader8)) {
                    throw e4;
                }
                throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader7 + ", base type classloader: " + classLoader8, e4);
            }
        }
        a = zw1Var;
    }
}
