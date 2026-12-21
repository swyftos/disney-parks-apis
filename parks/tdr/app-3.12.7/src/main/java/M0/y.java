package M0;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: compiled from: SystemClock.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class y implements InterfaceC1468c {
    protected y() {
    }

    @Override // M0.InterfaceC1468c
    public long a() {
        return System.currentTimeMillis();
    }

    @Override // M0.InterfaceC1468c
    public long b() {
        return System.nanoTime();
    }

    @Override // M0.InterfaceC1468c
    public long c() {
        return SystemClock.elapsedRealtime();
    }

    @Override // M0.InterfaceC1468c
    public long d() {
        return SystemClock.uptimeMillis();
    }

    @Override // M0.InterfaceC1468c
    public i e(Looper looper, Handler.Callback callback) {
        return new z(new Handler(looper, callback));
    }

    @Override // M0.InterfaceC1468c
    public void f() {
    }
}
