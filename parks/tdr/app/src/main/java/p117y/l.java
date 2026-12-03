package p117y;

import android.os.Handler;
import android.os.Looper;
import p047j0.g;

/* JADX INFO: compiled from: MainThreadAsyncHandler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile Handler f21461a;

    private l() {
    }

    public static Handler a() {
        if (f21461a != null) {
            return f21461a;
        }
        synchronized (l.class) {
            try {
                if (f21461a == null) {
                    f21461a = g.a(Looper.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f21461a;
    }
}
