package ke;

import android.graphics.PointF;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class b implements c {
    private final String a;
    private final je.o<PointF, PointF> b;
    private final je.f c;
    private final boolean d;
    private final boolean e;

    public b(String str, je.o<PointF, PointF> oVar, je.f fVar, boolean z, boolean z2) {
        this.a = str;
        this.b = oVar;
        this.c = fVar;
        this.d = z;
        this.e = z2;
    }

    @Override // ke.c
    public de.c a(com.airbnb.lottie.p pVar, be.j jVar, le.b bVar) {
        return new de.f(pVar, bVar, this);
    }

    public String b() {
        return this.a;
    }

    public je.o<PointF, PointF> c() {
        return this.b;
    }

    public je.f d() {
        return this.c;
    }

    public boolean e() {
        return this.e;
    }

    public boolean f() {
        return this.d;
    }
}
