package com.google.common.base;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class c0 {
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

    public static String e(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    @Deprecated
    public static RuntimeException f(Throwable th) {
        k(th);
        throw new RuntimeException(th);
    }

    @Deprecated
    public static <X extends Throwable> void g(Throwable th, Class<X> cls) throws Throwable {
        if (th != null) {
            j(th, cls);
        }
    }

    @Deprecated
    public static void h(Throwable th) {
        if (th != null) {
            k(th);
        }
    }

    @Deprecated
    public static <X extends Throwable> void i(Throwable th, Class<X> cls) throws Throwable {
        g(th, cls);
        h(th);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X extends java.lang.Throwable */
    public static <X extends Throwable> void j(Throwable th, Class<X> cls) throws Throwable {
        s.s(th);
        if (cls.isInstance(th)) {
            throw cls.cast(th);
        }
    }

    public static void k(Throwable th) {
        s.s(th);
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (th instanceof Error) {
            throw ((Error) th);
        }
    }
}
