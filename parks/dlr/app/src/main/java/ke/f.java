package ke;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class f implements c {
    private final String a;
    private final g b;
    private final je.c c;
    private final je.d d;
    private final je.f e;
    private final je.f f;
    private final je.b g;
    private final s.a h;
    private final s.b i;
    private final float j;
    private final List<je.b> k;
    private final je.b l;
    private final boolean m;

    public f(String str, g gVar, je.c cVar, je.d dVar, je.f fVar, je.f fVar2, je.b bVar, s.a aVar, s.b bVar2, float f, List<je.b> list, je.b bVar3, boolean z) {
        this.a = str;
        this.b = gVar;
        this.c = cVar;
        this.d = dVar;
        this.e = fVar;
        this.f = fVar2;
        this.g = bVar;
        this.h = aVar;
        this.i = bVar2;
        this.j = f;
        this.k = list;
        this.l = bVar3;
        this.m = z;
    }

    @Override // ke.c
    public de.c a(com.airbnb.lottie.p pVar, be.j jVar, le.b bVar) {
        return new de.i(pVar, bVar, this);
    }

    public s.a b() {
        return this.h;
    }

    public je.b c() {
        return this.l;
    }

    public je.f d() {
        return this.f;
    }

    public je.c e() {
        return this.c;
    }

    public g f() {
        return this.b;
    }

    public s.b g() {
        return this.i;
    }

    public List<je.b> h() {
        return this.k;
    }

    public float i() {
        return this.j;
    }

    public String j() {
        return this.a;
    }

    public je.d k() {
        return this.d;
    }

    public je.f l() {
        return this.e;
    }

    public je.b m() {
        return this.g;
    }

    public boolean n() {
        return this.m;
    }
}
