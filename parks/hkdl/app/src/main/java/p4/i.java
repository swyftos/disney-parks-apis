package p4;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class i {

    private static class a {
        public static Handler a(Looper looper) {
            return Handler.createAsync(looper);
        }

        public static boolean b(Handler handler, Runnable runnable, Object obj, long j6) {
            return handler.postDelayed(runnable, obj, j6);
        }
    }

    public static Handler a(Looper looper) {
        return a.a(looper);
    }

    public static boolean b(Handler handler, Runnable runnable, Object obj, long j6) {
        return a.b(handler, runnable, obj, j6);
    }
}
