package org.chromium.base;

import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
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
            n.e("JniAndroid", "Handling uncaught Java exception", th);
            Thread.getDefaultUncaughtExceptionHandler().uncaughtException(Thread.currentThread(), new a(str, th));
            n.b("JniAndroid", "Global uncaught exception handler did not terminate the process.");
            return null;
        } catch (OutOfMemoryError unused) {
            return null;
        } catch (Throwable th2) {
            n.e("JniAndroid", "Exception in uncaught exception handler.", th2);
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
                return s.g(n.g(th));
            } catch (Throwable th2) {
                return "Error while getting stack trace: " + n.g(th2);
            }
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }
}
