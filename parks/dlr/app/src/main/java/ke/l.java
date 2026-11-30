package ke;

import android.graphics.PointF;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class l implements c {
    private final String a;
    private final je.o<PointF, PointF> b;
    private final je.o<PointF, PointF> c;
    private final je.b d;
    private final boolean e;

    public l(String str, je.o<PointF, PointF> oVar, je.o<PointF, PointF> oVar2, je.b bVar, boolean z) {
        this.a = str;
        this.b = oVar;
        this.c = oVar2;
        this.d = bVar;
        this.e = z;
    }

    @Override // ke.c
    public de.c a(com.airbnb.lottie.p pVar, be.j jVar, le.b bVar) {
        return new de.o(pVar, bVar, this);
    }

    public je.b b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public je.o<PointF, PointF> d() {
        return this.b;
    }

    public je.o<PointF, PointF> e() {
        return this.c;
    }

    public boolean f() {
        return this.e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.b + ", size=" + this.c + '}';
    }
}
