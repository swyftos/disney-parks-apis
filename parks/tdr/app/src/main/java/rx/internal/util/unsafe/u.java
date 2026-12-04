package rx.internal.util.unsafe;

/* JADX INFO: compiled from: SpscArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
abstract class u<E> extends w<E> {
    protected static final long i = z.a(u.class, "consumerIndex");
    protected long consumerIndex;

    public u(int i2) {
        super(i2);
    }
}
