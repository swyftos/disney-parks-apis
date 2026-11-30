package org.chromium.base;

import android.os.Handler;
import android.os.HandlerThread;
import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class JavaHandlerThread {
    private final HandlerThread a;
    private Throwable b;

    class a implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ long b;
        final /* synthetic */ JavaHandlerThread c;

        a(JavaHandlerThread javaHandlerThread, long j, long j2) {
            this.a = j;
            this.b = j2;
            this.c = javaHandlerThread;
        }

        @Override // java.lang.Runnable
        public void run() {
            k.c().a(this.a, this.b);
        }
    }

    class b implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ JavaHandlerThread b;

        b(JavaHandlerThread javaHandlerThread, long j) {
            this.a = j;
            this.b = javaHandlerThread;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.a.quit();
            k.c().b(this.a);
        }
    }

    class c implements Thread.UncaughtExceptionHandler {
        c() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            JavaHandlerThread.this.b = th;
        }
    }

    interface d {
        void a(long j, long j2);

        void b(long j);
    }

    public JavaHandlerThread(String str, int i) {
        this.a = new HandlerThread(str, i);
    }

    private boolean c() {
        return this.a.getState() != Thread.State.NEW;
    }

    @CalledByNative
    private static JavaHandlerThread create(String str, int i) {
        return new JavaHandlerThread(str, i);
    }

    @CalledByNative
    private Throwable getUncaughtExceptionIfAny() {
        return this.b;
    }

    @CalledByNative
    private boolean isAlive() {
        return this.a.isAlive();
    }

    @CalledByNative
    private void joinThread() {
        boolean z = false;
        while (!z) {
            try {
                this.a.join();
                z = true;
            } catch (InterruptedException unused) {
            }
        }
    }

    @CalledByNative
    private void listenForUncaughtExceptionsForTesting() {
        this.a.setUncaughtExceptionHandler(new c());
    }

    @CalledByNative
    private void quitThreadSafely(long j) {
        new Handler(this.a.getLooper()).post(new b(this, j));
        this.a.getLooper().quitSafely();
    }

    @CalledByNative
    private void startAndInitialize(long j, long j2) {
        d();
        new Handler(this.a.getLooper()).post(new a(this, j, j2));
    }

    public void d() {
        if (c()) {
            return;
        }
        this.a.start();
    }
}
