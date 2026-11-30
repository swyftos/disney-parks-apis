package h6;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface g {
    public static final g a = new i0();

    p createHandler(Looper looper, Handler.Callback callback);

    long currentTimeMillis();

    long elapsedRealtime();

    long nanoTime();

    void onThreadBlocked();

    long uptimeMillis();
}
