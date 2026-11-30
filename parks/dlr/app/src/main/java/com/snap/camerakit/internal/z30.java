package com.snap.camerakit.internal;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z30 {
    public final String a;
    public final String b;
    public final boolean c;
    public volatile Throwable d;

    public z30(String str, String str2, boolean z) {
        vc0.j(str2, "closeMethodName");
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = new Throwable();
    }

    public static final void b(RuntimeException runtimeException) {
        vc0.j(runtimeException, "$fatalException");
        throw runtimeException;
    }

    public final void a() {
        this.d = null;
    }

    public final void c() {
        Throwable th = this.d;
        if (th == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("Resource was acquired in \"");
        sb.append(this.a);
        sb.append("\" but \"");
        String strA = ej1.a(sb, this.b, "\" was never called to release it. Acquisition call site identified in the attached stack trace:");
        if (this.c) {
            fu0.a.d("CloseGuard", th, strA, new Object[0]);
            return;
        }
        final RuntimeException runtimeException = new RuntimeException(strA, th);
        Thread threadCurrentThread = Thread.currentThread();
        if (!threadCurrentThread.isDaemon()) {
            throw runtimeException;
        }
        StackTraceElement[] stackTrace = threadCurrentThread.getStackTrace();
        vc0.i(stackTrace, "stackTrace");
        int length = stackTrace.length;
        for (int i = 0; i < length; i++) {
            StackTraceElement stackTraceElement = stackTrace[i];
            if ("finalize".equals(stackTraceElement != null ? stackTraceElement.getMethodName() : null)) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.snap.camerakit.internal.y30
                    @Override // java.lang.Runnable
                    public final void run() {
                        z30.b(runtimeException);
                    }
                });
                return;
            }
        }
        throw runtimeException;
    }
}
