package org.chromium.base;

import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class JniAndroid {
    static boolean a;

    public static class a extends RuntimeException {
        public a(String str, Throwable th) {
            super("Native stack trace:" + System.lineSeparator() + str, th);
        }
    }

    private JniAndroid() {
    }

    @CalledByNative
    private static Throwable handleException(Throwable th, String str) {
        try {
            m.e("JniAndroid", "Handling uncaught Java exception", th);
            Thread.getDefaultUncaughtExceptionHandler().uncaughtException(Thread.currentThread(), new a(str, th));
            m.b("JniAndroid", "Global uncaught exception handler did not terminate the process.");
            return null;
        } catch (OutOfMemoryError unused) {
            return null;
        } catch (Throwable th2) {
            m.e("JniAndroid", "Exception in uncaught exception handler.", th2);
            return th2;
        }
    }

    @CalledByNative
    private static String sanitizedStacktraceForUnhandledException(Throwable th) {
        try {
            if (a) {
                return null;
            }
            try {
                return r.g(m.g(th));
            } catch (Throwable th2) {
                return "Error while getting stack trace: " + m.g(th2);
            }
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }
}
