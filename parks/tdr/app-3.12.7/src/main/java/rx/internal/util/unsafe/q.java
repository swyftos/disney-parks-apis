package rx.internal.util.unsafe;

/* JADX INFO: compiled from: SpmcArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
abstract class q<E> extends m<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final long f51267f = z.a(q.class, "producerIndex");
    private volatile long producerIndex;

    public q(int i10) {
        super(i10);
    }

    protected final long s() {
        return this.producerIndex;
    }

    protected final void t(long j10) {
        z.f51273a.putOrderedLong(this, f51267f, j10);
    }
}
