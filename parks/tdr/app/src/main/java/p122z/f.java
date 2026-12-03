package p122z;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: MainThreadExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ScheduledExecutorService f21761a;

    private f() {
    }

    static ScheduledExecutorService a() {
        if (f21761a != null) {
            return f21761a;
        }
        synchronized (f.class) {
            try {
                if (f21761a == null) {
                    f21761a = new c(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f21761a;
    }
}
