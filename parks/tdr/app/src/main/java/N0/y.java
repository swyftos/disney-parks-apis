package N0;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: compiled from: SystemClock.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class y implements InterfaceC0576c {
    protected y() {
    }

    @Override // N0.InterfaceC0576c
    public long a() {
        return System.currentTimeMillis();
    }

    @Override // N0.InterfaceC0576c
    public long b() {
        return System.nanoTime();
    }

    @Override // N0.InterfaceC0576c
    public long c() {
        return SystemClock.elapsedRealtime();
    }

    @Override // N0.InterfaceC0576c
    public long d() {
        return SystemClock.uptimeMillis();
    }

    @Override // N0.InterfaceC0576c
    public i e(Looper looper, Handler.Callback callback) {
        return new z(new Handler(looper, callback));
    }

    @Override // N0.InterfaceC0576c
    public void f() {
    }
}
