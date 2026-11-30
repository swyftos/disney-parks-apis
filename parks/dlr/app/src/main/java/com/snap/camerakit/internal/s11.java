package com.snap.camerakit.internal;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s11 {
    public final Class a;
    public final String b;
    public final Class[] c;

    public s11(Class cls, String str, Class... clsArr) {
        this.a = cls;
        this.b = str;
        this.c = clsArr;
    }

    public static Method c(Class cls, String str, Class[] clsArr) {
        if (cls == null) {
            return null;
        }
        try {
            if ((cls.getModifiers() & 1) == 0) {
                return c(cls.getSuperclass(), str, clsArr);
            }
            Method method = cls.getMethod(str, clsArr);
            try {
                if ((method.getModifiers() & 1) == 0) {
                    return null;
                }
                return method;
            } catch (NoSuchMethodException unused) {
                return method;
            }
        } catch (NoSuchMethodException unused2) {
            return null;
        }
    }

    public final Object a(SSLSocket sSLSocket, Object... objArr) {
        Method methodB = b(sSLSocket.getClass());
        if (methodB == null) {
            throw new AssertionError("Method " + this.b + " not supported for object " + sSLSocket);
        }
        try {
            return methodB.invoke(sSLSocket, objArr);
        } catch (IllegalAccessException e) {
            AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + methodB);
            assertionError.initCause(e);
            throw assertionError;
        }
    }

    public final Method b(Class cls) {
        Class cls2;
        Method methodC = c(cls, this.b, this.c);
        if (methodC == null || (cls2 = this.a) == null || cls2.isAssignableFrom(methodC.getReturnType())) {
            return methodC;
        }
        return null;
    }

    public final void d(SSLSocket sSLSocket, Object... objArr) {
        try {
            Method methodB = b(sSLSocket.getClass());
            if (methodB == null) {
                return;
            }
            try {
                methodB.invoke(sSLSocket, objArr);
            } catch (IllegalAccessException unused) {
            }
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public final Object e(SSLSocket sSLSocket, Object... objArr) {
        try {
            return a(sSLSocket, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }
}
