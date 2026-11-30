package ke;

import android.graphics.Path;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class p implements c {
    private final boolean a;
    private final Path.FillType b;
    private final String c;
    private final je.a d;
    private final je.d e;
    private final boolean f;

    public p(String str, boolean z, Path.FillType fillType, je.a aVar, je.d dVar, boolean z2) {
        this.c = str;
        this.a = z;
        this.b = fillType;
        this.d = aVar;
        this.e = dVar;
        this.f = z2;
    }

    @Override // ke.c
    public de.c a(com.airbnb.lottie.p pVar, be.j jVar, le.b bVar) {
        return new de.g(pVar, bVar, this);
    }

    public je.a b() {
        return this.d;
    }

    public Path.FillType c() {
        return this.b;
    }

    public String d() {
        return this.c;
    }

    public je.d e() {
        return this.e;
    }

    public boolean f() {
        return this.f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.a + '}';
    }
}
