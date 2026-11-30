package de;

import android.graphics.Path;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class p implements c {
    private final boolean a;
    private final Path.FillType b;
    private final String c;
    private final ce.a d;
    private final ce.d e;
    private final boolean f;

    public p(String str, boolean z, Path.FillType fillType, ce.a aVar, ce.d dVar, boolean z2) {
        this.c = str;
        this.a = z;
        this.b = fillType;
        this.d = aVar;
        this.e = dVar;
        this.f = z2;
    }

    @Override // de.c
    public wd.c a(com.airbnb.lottie.p pVar, ud.j jVar, ee.b bVar) {
        return new wd.g(pVar, bVar, this);
    }

    public ce.a b() {
        return this.d;
    }

    public Path.FillType c() {
        return this.b;
    }

    public String d() {
        return this.c;
    }

    public ce.d e() {
        return this.e;
    }

    public boolean f() {
        return this.f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.a + '}';
    }
}
