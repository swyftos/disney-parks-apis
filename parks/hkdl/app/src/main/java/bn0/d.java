package bn0;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class d extends qm0.k {
    private static final f c = new f("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));
    final ThreadFactory b;

    public d() {
        this(c);
    }

    @Override // qm0.k
    public qm0.k.b a() {
        return new e(this.b);
    }

    public d(ThreadFactory threadFactory) {
        this.b = threadFactory;
    }
}
