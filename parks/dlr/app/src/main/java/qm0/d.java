package qm0;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d extends hm0.e {
    private static final g c = new g("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));
    final ThreadFactory b;

    public d() {
        this(c);
    }

    @Override // hm0.e
    public hm0.e.b a() {
        return new e(this.b);
    }

    public d(ThreadFactory threadFactory) {
        this.b = threadFactory;
    }
}
