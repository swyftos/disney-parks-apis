package go0;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes31.dex */
public final class d extends xn0.e {
    private static final g c = new g("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));
    final ThreadFactory b;

    public d() {
        this(c);
    }

    @Override // xn0.e
    public xn0.e.b a() {
        return new e(this.b);
    }

    public d(ThreadFactory threadFactory) {
        this.b = threadFactory;
    }
}
