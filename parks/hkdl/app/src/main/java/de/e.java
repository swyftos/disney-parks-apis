package de;

import android.graphics.Path;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class e implements c {
    private final g a;
    private final Path.FillType b;
    private final ce.c c;
    private final ce.d d;
    private final ce.f e;
    private final ce.f f;
    private final String g;
    private final ce.b h;
    private final ce.b i;
    private final boolean j;

    public e(String str, g gVar, Path.FillType fillType, ce.c cVar, ce.d dVar, ce.f fVar, ce.f fVar2, ce.b bVar, ce.b bVar2, boolean z) {
        this.a = gVar;
        this.b = fillType;
        this.c = cVar;
        this.d = dVar;
        this.e = fVar;
        this.f = fVar2;
        this.g = str;
        this.h = bVar;
        this.i = bVar2;
        this.j = z;
    }

    @Override // de.c
    public wd.c a(com.airbnb.lottie.p pVar, ud.j jVar, ee.b bVar) {
        return new wd.h(pVar, jVar, bVar, this);
    }

    public ce.f b() {
        return this.f;
    }

    public Path.FillType c() {
        return this.b;
    }

    public ce.c d() {
        return this.c;
    }

    public g e() {
        return this.a;
    }

    public String f() {
        return this.g;
    }

    public ce.d g() {
        return this.d;
    }

    public ce.f h() {
        return this.e;
    }

    public boolean i() {
        return this.j;
    }
}
