package rx.internal.util.unsafe;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: ConcurrentSequencedCircularArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public abstract class c<E> extends a<E> {
    private static final long g;
    private static final int h;
    protected final long[] f;

    static {
        Unsafe unsafe = z.a;
        if (8 != unsafe.arrayIndexScale(long[].class)) {
            throw new IllegalStateException("Unexpected long[] element size");
        }
        int i = a.c;
        int i2 = i + 3;
        h = i2;
        g = unsafe.arrayBaseOffset(long[].class) + (32 << (i2 - i));
    }

    public c(int i) {
        super(i);
        int i2 = (int) (this.a + 1);
        this.f = new long[(i2 << a.c) + 64];
        for (long j = 0; j < i2; j++) {
            u(this.f, s(j), j);
        }
    }

    protected final long s(long j) {
        return g + ((j & this.a) << h);
    }

    protected final long t(long[] jArr, long j) {
        return z.a.getLongVolatile(jArr, j);
    }

    protected final void u(long[] jArr, long j, long j2) {
        z.a.putOrderedLong(jArr, j, j2);
    }
}
