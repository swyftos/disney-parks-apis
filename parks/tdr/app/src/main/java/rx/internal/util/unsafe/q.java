package rx.internal.util.unsafe;

/* JADX INFO: compiled from: SpmcArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
abstract class q<E> extends m<E> {
    protected static final long f = z.a(q.class, "producerIndex");
    private volatile long producerIndex;

    public q(int i) {
        super(i);
    }

    protected final long s() {
        return this.producerIndex;
    }

    protected final void t(long j) {
        z.a.putOrderedLong(this, f, j);
    }
}
