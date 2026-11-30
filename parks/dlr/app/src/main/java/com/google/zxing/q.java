package com.google.zxing;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class q extends Exception {
    protected static boolean a;
    protected static final StackTraceElement[] b;

    static {
        a = System.getProperty("surefire.test.class.path") != null;
        b = new StackTraceElement[0];
    }

    q() {
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }

    q(Throwable th) {
        super(th);
    }
}
