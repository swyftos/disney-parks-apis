package rx.internal.util.unsafe;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: ConcurrentSequencedCircularArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public abstract class c<E> extends a<E> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f51261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f51262h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final long[] f51263f;

    static {
        Unsafe unsafe = z.f51273a;
        if (8 != unsafe.arrayIndexScale(long[].class)) {
            throw new IllegalStateException("Unexpected long[] element size");
        }
        int i10 = a.f51256c;
        int i11 = i10 + 3;
        f51262h = i11;
        f51261g = unsafe.arrayBaseOffset(long[].class) + (32 << (i11 - i10));
    }

    public c(int i10) {
        super(i10);
        int i11 = (int) (this.f51259a + 1);
        this.f51263f = new long[(i11 << a.f51256c) + 64];
        for (long j10 = 0; j10 < i11; j10++) {
            u(this.f51263f, s(j10), j10);
        }
    }

    protected final long s(long j10) {
        return f51261g + ((j10 & this.f51259a) << f51262h);
    }

    protected final long t(long[] jArr, long j10) {
        return z.f51273a.getLongVolatile(jArr, j10);
    }

    protected final void u(long[] jArr, long j10, long j11) {
        z.f51273a.putOrderedLong(jArr, j10, j11);
    }
}
