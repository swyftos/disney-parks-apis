package hk0;

import android.os.Looper;
import android.os.Process;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class af extends Thread {
    public final int a;

    public af(long j) {
        super(null, null, "native-network-manager", j);
        this.a = -2;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.myTid();
        Looper.prepare();
        synchronized (this) {
            Looper.myLooper();
            notifyAll();
        }
        Process.setThreadPriority(this.a);
        Looper.loop();
    }
}
