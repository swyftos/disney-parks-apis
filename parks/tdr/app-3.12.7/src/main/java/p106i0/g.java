package p106i0;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: HandlerCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g {

    /* JADX INFO: compiled from: HandlerCompat.java */
    private static class a {
        public static Handler a(Looper looper) {
            return Handler.createAsync(looper);
        }

        public static boolean b(Handler handler, Runnable runnable, Object obj, long j10) {
            return handler.postDelayed(runnable, obj, j10);
        }
    }

    public static Handler a(Looper looper) {
        return a.a(looper);
    }

    public static boolean b(Handler handler, Runnable runnable, Object obj, long j10) {
        return a.b(handler, runnable, obj, j10);
    }
}
