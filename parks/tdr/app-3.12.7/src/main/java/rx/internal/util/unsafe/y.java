package rx.internal.util.unsafe;

/* JADX INFO: compiled from: SpscArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
abstract class y<E> extends v<E> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected static final long f51272h = z.a(y.class, "producerIndex");
    protected long producerIndex;

    public y(int i10) {
        super(i10);
    }
}
