package Q0;

/* JADX INFO: compiled from: DecoderOutputBuffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class e extends Q0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3744d;

    /* JADX INFO: compiled from: DecoderOutputBuffer.java */
    public interface a<S extends e> {
        void a(S s5);
    }

    @Override // Q0.a
    public void k() {
        super.k();
        this.f3742b = 0L;
        this.f3743c = 0;
        this.f3744d = false;
    }

    public abstract void s();
}
