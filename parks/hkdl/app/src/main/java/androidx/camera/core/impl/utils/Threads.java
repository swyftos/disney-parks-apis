package androidx.camera.core.impl.utils;

import android.os.Looper;
import t4.j;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class Threads {
    private Threads() {
    }

    public static void checkBackgroundThread() {
        j.m(isBackgroundThread(), "In application's main thread");
    }

    public static void checkMainThread() {
        j.m(isMainThread(), "Not in application's main thread");
    }

    public static boolean isBackgroundThread() {
        return !isMainThread();
    }

    public static boolean isMainThread() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
