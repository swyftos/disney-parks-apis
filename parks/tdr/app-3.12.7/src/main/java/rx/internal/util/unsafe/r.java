package rx.internal.util.unsafe;

/* JADX INFO: compiled from: SpmcArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
abstract class r<E> extends p<E> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile long f51268h;

    public r(int i10) {
        super(i10);
    }

    protected final long w() {
        return this.f51268h;
    }

    protected final void x(long j10) {
        this.f51268h = j10;
    }
}
