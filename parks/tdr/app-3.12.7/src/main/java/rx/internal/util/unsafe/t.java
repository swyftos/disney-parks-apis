package rx.internal.util.unsafe;

/* JADX INFO: compiled from: SpscArrayQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
abstract class t<E> extends a<E> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Integer f51269g = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final int f51270f;

    public t(int i10) {
        super(i10);
        this.f51270f = Math.min(i10 / 4, f51269g.intValue());
    }
}
