package rx.internal.util.unsafe;

/* JADX INFO: compiled from: SpmcArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
abstract class l<E> extends n<E> {
    protected static final long g = z.a(l.class, "consumerIndex");
    private volatile long consumerIndex;

    public l(int i) {
        super(i);
    }

    protected final boolean u(long j, long j2) {
        return z.a.compareAndSwapLong(this, g, j, j2);
    }

    protected final long v() {
        return this.consumerIndex;
    }
}
