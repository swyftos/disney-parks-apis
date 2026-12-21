package rx.internal.util.unsafe;

/* JADX INFO: compiled from: MpmcArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
abstract class f<E> extends h<E> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f51264j = z.a(f.class, "consumerIndex");
    private volatile long consumerIndex;

    public f(int i10) {
        super(i10);
    }

    protected final boolean x(long j10, long j11) {
        return z.f51273a.compareAndSwapLong(this, f51264j, j10, j11);
    }

    protected final long y() {
        return this.consumerIndex;
    }
}
