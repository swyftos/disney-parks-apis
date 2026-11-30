package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class vc0 {
    public static int a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    public static String b(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = vc0.class.getName();
        int i = 0;
        while (!stackTrace[i].getClassName().equals(name)) {
            i++;
        }
        while (stackTrace[i].getClassName().equals(name)) {
            i++;
        }
        StackTraceElement stackTraceElement = stackTrace[i];
        return "Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str;
    }

    public static Throwable c(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
        return runtimeException;
    }

    public static void d(Object obj) {
        if (obj == null) {
            throw ((NullPointerException) c(new NullPointerException(), vc0.class.getName()));
        }
    }

    public static void e(Object obj, String str) {
        if (obj == null) {
            throw ((IllegalStateException) c(new IllegalStateException(str.concat(" must not be null")), vc0.class.getName()));
        }
    }

    public static boolean f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static void g(Object obj, String str) {
        if (obj == null) {
            throw ((NullPointerException) c(new NullPointerException(str), vc0.class.getName()));
        }
    }

    public static void h(String str) {
        throw ((rz1) c(new rz1(t74.a("lateinit property ", str, " has not been initialized")), vc0.class.getName()));
    }

    public static void i(Object obj, String str) {
        if (obj == null) {
            throw ((NullPointerException) c(new NullPointerException(str.concat(" must not be null")), vc0.class.getName()));
        }
    }

    public static void j(Object obj, String str) {
        if (obj == null) {
            throw ((NullPointerException) c(new NullPointerException(b(str)), vc0.class.getName()));
        }
    }

    public static void k(Object obj, String str) {
        if (obj == null) {
            throw ((IllegalArgumentException) c(new IllegalArgumentException(b(str)), vc0.class.getName()));
        }
    }
}
