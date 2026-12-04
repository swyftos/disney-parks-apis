package p117y;

import android.os.Handler;
import android.os.Looper;
import p062m0.h;

/* JADX INFO: compiled from: Threads.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class p {
    public static void a() {
        h.j(c(), "Not in application's main thread");
    }

    private static Handler b() {
        return new Handler(Looper.getMainLooper());
    }

    public static boolean c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static void d(Runnable runnable) {
        if (c()) {
            runnable.run();
        } else {
            h.j(b().post(runnable), "Unable to post to main thread");
        }
    }
}
