package hk0;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y1 extends AtomicLong implements ThreadFactory {
    public final String a;
    public final int b;
    public final boolean c;

    public y1(String str) {
        this(str, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.a + '-' + incrementAndGet();
        Thread z0Var = this.c ? new z0(runnable, str) : new Thread(runnable, str);
        z0Var.setPriority(this.b);
        z0Var.setDaemon(true);
        return z0Var;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return "RxThreadFactory[" + this.a + "]";
    }

    public y1(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }
}
