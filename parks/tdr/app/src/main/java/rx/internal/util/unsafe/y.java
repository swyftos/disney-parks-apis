package rx.internal.util.unsafe;

/* JADX INFO: compiled from: SpscArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
abstract class y<E> extends v<E> {
    protected static final long h = z.a(y.class, "producerIndex");
    protected long producerIndex;

    public y(int i) {
        super(i);
    }
}
