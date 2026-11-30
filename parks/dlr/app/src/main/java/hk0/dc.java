package hk0;

import android.os.Process;
import android.os.SystemClock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dc extends Thread {
    public final /* synthetic */ hd a;
    public final /* synthetic */ Runnable b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc(hd hdVar, Runnable runnable, String str, long j) {
        super(null, null, str, j);
        this.a = hdVar;
        this.b = runnable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long id = getId();
        int iMyTid = Process.myTid();
        hd.d.put(Long.valueOf(id), new rb(iMyTid, SystemClock.elapsedRealtime()));
        Process.setThreadPriority(this.a.b);
        Runnable runnable = this.b;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // java.lang.Thread
    public final synchronized void start() {
        re reVar = xf.b;
        xf.c(new db(this));
    }
}
