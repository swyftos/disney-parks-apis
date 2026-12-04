package rx.internal.util.unsafe;

/* JADX INFO: compiled from: SpmcArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
abstract class r<E> extends p<E> {
    private volatile long h;

    public r(int i) {
        super(i);
    }

    protected final long w() {
        return this.h;
    }

    protected final void x(long j) {
        this.h = j;
    }
}
