package de;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class f implements c {
    private final String a;
    private final g b;
    private final ce.c c;
    private final ce.d d;
    private final ce.f e;
    private final ce.f f;
    private final ce.b g;
    private final s.a h;
    private final s.b i;
    private final float j;
    private final List<ce.b> k;
    private final ce.b l;
    private final boolean m;

    public f(String str, g gVar, ce.c cVar, ce.d dVar, ce.f fVar, ce.f fVar2, ce.b bVar, s.a aVar, s.b bVar2, float f, List<ce.b> list, ce.b bVar3, boolean z) {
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

    @Override // de.c
    public wd.c a(com.airbnb.lottie.p pVar, ud.j jVar, ee.b bVar) {
        return new wd.i(pVar, bVar, this);
    }

    public s.a b() {
        return this.h;
    }

    public ce.b c() {
        return this.l;
    }

    public ce.f d() {
        return this.f;
    }

    public ce.c e() {
        return this.c;
    }

    public g f() {
        return this.b;
    }

    public s.b g() {
        return this.i;
    }

    public List<ce.b> h() {
        return this.k;
    }

    public float i() {
        return this.j;
    }

    public String j() {
        return this.a;
    }

    public ce.d k() {
        return this.d;
    }

    public ce.f l() {
        return this.e;
    }

    public ce.b m() {
        return this.g;
    }

    public boolean n() {
        return this.m;
    }
}
