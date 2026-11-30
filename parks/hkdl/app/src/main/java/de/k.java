package de;

import android.graphics.PointF;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class k implements c {
    private final String a;
    private final a b;
    private final ce.b c;
    private final ce.o<PointF, PointF> d;
    private final ce.b e;
    private final ce.b f;
    private final ce.b g;
    private final ce.b h;
    private final ce.b i;
    private final boolean j;
    private final boolean k;

    public enum a {
        STAR(1),
        POLYGON(2);

        private final int value;

        a(int i) {
            this.value = i;
        }

        public static a forValue(int i) {
            for (a aVar : values()) {
                if (aVar.value == i) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public k(String str, a aVar, ce.b bVar, ce.o<PointF, PointF> oVar, ce.b bVar2, ce.b bVar3, ce.b bVar4, ce.b bVar5, ce.b bVar6, boolean z, boolean z2) {
        this.a = str;
        this.b = aVar;
        this.c = bVar;
        this.d = oVar;
        this.e = bVar2;
        this.f = bVar3;
        this.g = bVar4;
        this.h = bVar5;
        this.i = bVar6;
        this.j = z;
        this.k = z2;
    }

    @Override // de.c
    public wd.c a(com.airbnb.lottie.p pVar, ud.j jVar, ee.b bVar) {
        return new wd.n(pVar, bVar, this);
    }

    public ce.b b() {
        return this.f;
    }

    public ce.b c() {
        return this.h;
    }

    public String d() {
        return this.a;
    }

    public ce.b e() {
        return this.g;
    }

    public ce.b f() {
        return this.i;
    }

    public ce.b g() {
        return this.c;
    }

    public ce.o<PointF, PointF> h() {
        return this.d;
    }

    public ce.b i() {
        return this.e;
    }

    public a j() {
        return this.b;
    }

    public boolean k() {
        return this.j;
    }

    public boolean l() {
        return this.k;
    }
}
