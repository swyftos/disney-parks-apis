package rx.internal.util.unsafe;

/* JADX INFO: compiled from: SpmcArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
abstract class l<E> extends n<E> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected static final long f51266g = z.a(l.class, "consumerIndex");
    private volatile long consumerIndex;

    public l(int i10) {
        super(i10);
    }

    protected final boolean u(long j10, long j11) {
        return z.f51273a.compareAndSwapLong(this, f51266g, j10, j11);
    }

    protected final long v() {
        return this.consumerIndex;
    }
}
