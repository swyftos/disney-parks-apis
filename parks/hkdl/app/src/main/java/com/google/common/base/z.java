package com.google.common.base;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class z {
    private static final Object a;
    private static final Method b;
    private static final Method c;

    static {
        Object objB = b();
        a = objB;
        b = objB == null ? null : a();
        c = objB != null ? d(objB) : null;
    }

    private static Method a() {
        return c("getStackTraceElement", Throwable.class, Integer.TYPE);
    }

    private static Object b() {
        try {
            return Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", null).invoke(null, null);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method c(String str, Class<?>... clsArr) throws ThreadDeath {
        try {
            return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(str, clsArr);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Object obj) {
        try {
            Method methodC = c("getStackTraceDepth", Throwable.class);
            if (methodC == null) {
                return null;
            }
            methodC.invoke(obj, new Throwable());
            return methodC;
        } catch (IllegalAccessException | UnsupportedOperationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Deprecated
    public static RuntimeException e(Throwable th) {
        j(th);
        throw new RuntimeException(th);
    }

    @Deprecated
    public static <X extends Throwable> void f(Throwable th, Class<X> cls) throws Throwable {
        if (th != null) {
            i(th, cls);
        }
    }

    @Deprecated
    public static void g(Throwable th) {
        if (th != null) {
            j(th);
        }
    }

    @Deprecated
    public static <X extends Throwable> void h(Throwable th, Class<X> cls) throws Throwable {
        f(th, cls);
        g(th);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X extends java.lang.Throwable */
    public static <X extends Throwable> void i(Throwable th, Class<X> cls) throws Throwable {
        p.s(th);
        if (cls.isInstance(th)) {
            throw cls.cast(th);
        }
    }

    public static void j(Throwable th) {
        p.s(th);
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (th instanceof Error) {
            throw ((Error) th);
        }
    }
}
