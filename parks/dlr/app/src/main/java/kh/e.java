package kh;

import zg.r;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class e extends ih.c<c> implements r {
    public e(c cVar) {
        super(cVar);
    }

    @Override // zg.v
    public Class<c> a() {
        return c.class;
    }

    @Override // zg.v
    public void c() {
        ((c) this.a).stop();
        ((c) this.a).k();
    }

    @Override // zg.v
    public int getSize() {
        return ((c) this.a).i();
    }

    @Override // ih.c, zg.r
    public void initialize() {
        ((c) this.a).e().prepareToDraw();
    }
}
