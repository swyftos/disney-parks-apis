package hk0;

import android.os.Looper;
import android.os.Process;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oh extends Thread {
    public final int a;
    public final Object b;
    public volatile Looper c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh(String threadName, int i) {
        super(null, null, threadName, xf.l());
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        this.a = i;
        this.b = new Object();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.myTid();
        Looper.prepare();
        synchronized (this.b) {
            this.c = Looper.myLooper();
            this.b.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
        Process.setThreadPriority(this.a);
        Looper.loop();
    }

    @Override // java.lang.Thread
    public final synchronized void start() {
        re reVar = xf.b;
        xf.c(new qg(this));
    }
}
