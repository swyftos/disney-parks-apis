package de;

import android.graphics.PointF;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class l implements c {
    private final String a;
    private final ce.o<PointF, PointF> b;
    private final ce.o<PointF, PointF> c;
    private final ce.b d;
    private final boolean e;

    public l(String str, ce.o<PointF, PointF> oVar, ce.o<PointF, PointF> oVar2, ce.b bVar, boolean z) {
        this.a = str;
        this.b = oVar;
        this.c = oVar2;
        this.d = bVar;
        this.e = z;
    }

    @Override // de.c
    public wd.c a(com.airbnb.lottie.p pVar, ud.j jVar, ee.b bVar) {
        return new wd.o(pVar, bVar, this);
    }

    public ce.b b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public ce.o<PointF, PointF> d() {
        return this.b;
    }

    public ce.o<PointF, PointF> e() {
        return this.c;
    }

    public boolean f() {
        return this.e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.b + ", size=" + this.c + '}';
    }
}
