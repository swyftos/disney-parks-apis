package ke;

import android.graphics.PointF;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class k implements c {
    private final String a;
    private final a b;
    private final je.b c;
    private final je.o<PointF, PointF> d;
    private final je.b e;
    private final je.b f;
    private final je.b g;
    private final je.b h;
    private final je.b i;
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

    public k(String str, a aVar, je.b bVar, je.o<PointF, PointF> oVar, je.b bVar2, je.b bVar3, je.b bVar4, je.b bVar5, je.b bVar6, boolean z, boolean z2) {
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

    @Override // ke.c
    public de.c a(com.airbnb.lottie.p pVar, be.j jVar, le.b bVar) {
        return new de.n(pVar, bVar, this);
    }

    public je.b b() {
        return this.f;
    }

    public je.b c() {
        return this.h;
    }

    public String d() {
        return this.a;
    }

    public je.b e() {
        return this.g;
    }

    public je.b f() {
        return this.i;
    }

    public je.b g() {
        return this.c;
    }

    public je.o<PointF, PointF> h() {
        return this.d;
    }

    public je.b i() {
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
