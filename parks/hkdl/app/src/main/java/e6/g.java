package e6;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class g extends e6.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f12213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f12215d;

    public interface a<S extends g> {
        void a(S s6);
    }

    @Override // e6.a
    public void g() {
        super.g();
        this.f12213b = 0L;
        this.f12214c = 0;
        this.f12215d = false;
    }

    public abstract void r();
}
