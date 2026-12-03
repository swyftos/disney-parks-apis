package rx.internal.util.unsafe;

/* JADX INFO: compiled from: MpmcArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
abstract class i<E> extends g<E> {
    private static final long i = z.a(i.class, "producerIndex");
    private volatile long producerIndex;

    public i(int i2) {
        super(i2);
    }

    protected final boolean v(long j, long j2) {
        return z.a.compareAndSwapLong(this, i, j, j2);
    }

    protected final long w() {
        return this.producerIndex;
    }
}
