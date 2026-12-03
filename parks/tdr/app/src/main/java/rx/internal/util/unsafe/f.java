package rx.internal.util.unsafe;

/* JADX INFO: compiled from: MpmcArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
abstract class f<E> extends h<E> {
    private static final long j = z.a(f.class, "consumerIndex");
    private volatile long consumerIndex;

    public f(int i) {
        super(i);
    }

    protected final boolean x(long j2, long j3) {
        return z.a.compareAndSwapLong(this, j, j2, j3);
    }

    protected final long y() {
        return this.consumerIndex;
    }
}
