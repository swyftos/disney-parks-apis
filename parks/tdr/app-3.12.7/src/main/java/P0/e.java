package P0;

/* JADX INFO: compiled from: DecoderOutputBuffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class e extends P0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f9681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9683d;

    /* JADX INFO: compiled from: DecoderOutputBuffer.java */
    public interface a<S extends e> {
        void a(S s10);
    }

    @Override // P0.a
    public void k() {
        super.k();
        this.f9681b = 0L;
        this.f9682c = 0;
        this.f9683d = false;
    }

    public abstract void s();
}
