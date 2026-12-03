package J3;

/* JADX INFO: compiled from: GifDrawableResource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e extends H3.c<c> implements p126z3.b {
    public e(c cVar) {
        super(cVar);
    }

    @Override // H3.c, p126z3.b
    public void a() {
        ((c) this.f1256a).e().prepareToDraw();
    }

    @Override // p126z3.c
    public void b() {
        ((c) this.f1256a).stop();
        ((c) this.f1256a).k();
    }

    @Override // p126z3.c
    public Class<c> c() {
        return c.class;
    }

    @Override // p126z3.c
    public int d() {
        return ((c) this.f1256a).i();
    }
}
