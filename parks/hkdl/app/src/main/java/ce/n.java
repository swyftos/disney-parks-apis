package ce;

import android.graphics.PointF;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class n implements de.c {
    private final e a;
    private final o<PointF, PointF> b;
    private final g c;
    private final b d;
    private final d e;
    private final b f;
    private final b g;
    private final b h;
    private final b i;
    private boolean j;

    public n() {
        this(null, null, null, null, null, null, null, null, null);
    }

    @Override // de.c
    public wd.c a(com.airbnb.lottie.p pVar, ud.j jVar, ee.b bVar) {
        return null;
    }

    public xd.p b() {
        return new xd.p(this);
    }

    public e c() {
        return this.a;
    }

    public b d() {
        return this.i;
    }

    public d e() {
        return this.e;
    }

    public o<PointF, PointF> f() {
        return this.b;
    }

    public b g() {
        return this.d;
    }

    public g h() {
        return this.c;
    }

    public b i() {
        return this.f;
    }

    public b j() {
        return this.g;
    }

    public b k() {
        return this.h;
    }

    public boolean l() {
        return this.j;
    }

    public void m(boolean z) {
        this.j = z;
    }

    public n(e eVar, o<PointF, PointF> oVar, g gVar, b bVar, d dVar, b bVar2, b bVar3, b bVar4, b bVar5) {
        this.j = false;
        this.a = eVar;
        this.b = oVar;
        this.c = gVar;
        this.d = bVar;
        this.e = dVar;
        this.h = bVar2;
        this.i = bVar3;
        this.f = bVar4;
        this.g = bVar5;
    }
}
