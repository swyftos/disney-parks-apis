package I3;

/* JADX INFO: compiled from: GifDrawableResource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e extends G3.c<c> implements p317y3.b {
    public e(c cVar) {
        super(cVar);
    }

    @Override // G3.c, p317y3.b
    public void a() {
        ((c) this.f2320a).e().prepareToDraw();
    }

    @Override // p317y3.c
    public void b() {
        ((c) this.f2320a).stop();
        ((c) this.f2320a).k();
    }

    @Override // p317y3.c
    public Class<c> c() {
        return c.class;
    }

    @Override // p317y3.c
    public int d() {
        return ((c) this.f2320a).i();
    }
}
