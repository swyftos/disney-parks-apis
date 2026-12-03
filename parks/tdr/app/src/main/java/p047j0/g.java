package p047j0;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: HandlerCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g {

    /* JADX INFO: compiled from: HandlerCompat.java */
    private static class a {
        public static Handler a(Looper looper) {
            return Handler.createAsync(looper);
        }

        public static boolean b(Handler handler, Runnable runnable, Object obj, long j5) {
            return handler.postDelayed(runnable, obj, j5);
        }
    }

    public static Handler a(Looper looper) {
        return a.a(looper);
    }

    public static boolean b(Handler handler, Runnable runnable, Object obj, long j5) {
        return a.b(handler, runnable, obj, j5);
    }
}
