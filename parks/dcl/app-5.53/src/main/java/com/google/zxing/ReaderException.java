package com.google.zxing;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class ReaderException extends Exception {
    protected static final boolean isStackTrace;

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return null;
    }

    static {
        isStackTrace = System.getProperty("surefire.test.class.path") != null;
    }

    ReaderException() {
    }

    ReaderException(Throwable th) {
        super(th);
    }
}
