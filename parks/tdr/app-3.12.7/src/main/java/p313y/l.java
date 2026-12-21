package p313y;

import android.os.Handler;
import android.os.Looper;
import p106i0.g;

/* JADX INFO: compiled from: MainThreadAsyncHandler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile Handler f60791a;

    private l() {
    }

    public static Handler a() {
        if (f60791a != null) {
            return f60791a;
        }
        synchronized (l.class) {
            try {
                if (f60791a == null) {
                    f60791a = g.a(Looper.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f60791a;
    }
}
