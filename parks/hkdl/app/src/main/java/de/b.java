package de;

import android.graphics.PointF;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class b implements c {
    private final String a;
    private final ce.o<PointF, PointF> b;
    private final ce.f c;
    private final boolean d;
    private final boolean e;

    public b(String str, ce.o<PointF, PointF> oVar, ce.f fVar, boolean z, boolean z2) {
        this.a = str;
        this.b = oVar;
        this.c = fVar;
        this.d = z;
        this.e = z2;
    }

    @Override // de.c
    public wd.c a(com.airbnb.lottie.p pVar, ud.j jVar, ee.b bVar) {
        return new wd.f(pVar, bVar, this);
    }

    public String b() {
        return this.a;
    }

    public ce.o<PointF, PointF> c() {
        return this.b;
    }

    public ce.f d() {
        return this.c;
    }

    public boolean e() {
        return this.e;
    }

    public boolean f() {
        return this.d;
    }
}
