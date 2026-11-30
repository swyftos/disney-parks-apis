package z5;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class l0 implements i {
    protected l0() {
    }

    @Override // z5.i
    public long a() {
        return SystemClock.uptimeMillis();
    }

    @Override // z5.i
    public void b() {
    }

    @Override // z5.i
    public r c(Looper looper, Handler.Callback callback) {
        return new m0(new Handler(looper, callback));
    }

    @Override // z5.i
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // z5.i
    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    @Override // z5.i
    public long nanoTime() {
        return System.nanoTime();
    }
}
