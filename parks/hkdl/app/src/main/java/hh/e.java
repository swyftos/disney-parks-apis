package hh;

import wg.r;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class e extends fh.c<c> implements r {
    public e(c cVar) {
        super(cVar);
    }

    @Override // wg.v
    public void a() {
        ((c) this.a).stop();
        ((c) this.a).k();
    }

    @Override // wg.v
    public Class<c> b() {
        return c.class;
    }

    @Override // wg.v
    public int getSize() {
        return ((c) this.a).i();
    }

    @Override // fh.c, wg.r
    public void initialize() {
        ((c) this.a).e().prepareToDraw();
    }
}
