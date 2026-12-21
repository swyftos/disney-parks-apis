package rx.internal.util.unsafe;

/* JADX INFO: compiled from: MpmcArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
abstract class i<E> extends g<E> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f51265i = z.a(i.class, "producerIndex");
    private volatile long producerIndex;

    public i(int i10) {
        super(i10);
    }

    protected final boolean v(long j10, long j11) {
        return z.f51273a.compareAndSwapLong(this, f51265i, j10, j11);
    }

    protected final long w() {
        return this.producerIndex;
    }
}
