package h6;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class i0 implements g {
    protected i0() {
    }

    @Override // h6.g
    public p createHandler(Looper looper, Handler.Callback callback) {
        return new j0(new Handler(looper, callback));
    }

    @Override // h6.g
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // h6.g
    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    @Override // h6.g
    public long nanoTime() {
        return System.nanoTime();
    }

    @Override // h6.g
    public void onThreadBlocked() {
    }

    @Override // h6.g
    public long uptimeMillis() {
        return SystemClock.uptimeMillis();
    }
}
