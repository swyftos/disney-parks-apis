package org.chromium.base;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import internal.org.jni_zero.CalledByNative;
import org.chromium.base.task.PostTask;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class ThreadUtils {
    private static final Object a = new Object();
    private static volatile boolean b;
    private static volatile Handler c;
    private static Throwable d;
    private static boolean e;
    private static Thread f;

    public static class a {
        private Thread a;

        public a() {
            c();
        }

        private void b(boolean z) {
            Thread threadCurrentThread;
            if (!ll0.a.a || ThreadUtils.e || (threadCurrentThread = Thread.currentThread()) == this.a) {
                return;
            }
            if (z && threadCurrentThread == ThreadUtils.f) {
                return;
            }
            ThreadUtils.e().getThread();
        }

        public void a() {
            b(false);
        }

        public void c() {
            if (ll0.a.a) {
                this.a = Thread.currentThread();
            }
        }
    }

    public static void c() {
    }

    public static Handler d() {
        if (c != null) {
            return c;
        }
        if (b) {
            throw new RuntimeException("Did not yet override the UI thread");
        }
        i(Looper.getMainLooper());
        return c;
    }

    public static Looper e() {
        return d().getLooper();
    }

    public static void f(Runnable runnable) {
        PostTask.k(7, runnable);
    }

    public static void g(Runnable runnable) {
        PostTask.m(7, runnable);
    }

    public static boolean h() {
        return d().getLooper() == Looper.myLooper();
    }

    public static void i(Looper looper) {
        synchronized (a) {
            try {
                if (c == null) {
                    if (ll0.a.a) {
                        d = new Throwable("This is who set sUiThreadHandler.");
                    }
                    c = new Handler(looper);
                    TraceEvent.M();
                } else if (c.getLooper() != looper) {
                    RuntimeException runtimeException = new RuntimeException("UI thread looper is already set to " + String.valueOf(c.getLooper()) + " (Main thread looper is " + String.valueOf(Looper.getMainLooper()) + "), cannot set to new looper " + String.valueOf(looper));
                    if (!ll0.a.a) {
                        throw runtimeException;
                    }
                    runtimeException.initCause(d);
                    throw runtimeException;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @CalledByNative
    private static boolean isThreadPriorityAudio(int i) {
        return Process.getThreadPriority(i) == -16;
    }

    @CalledByNative
    public static void setThreadPriorityAudio(int i) {
        Process.setThreadPriority(i, -16);
    }
}
