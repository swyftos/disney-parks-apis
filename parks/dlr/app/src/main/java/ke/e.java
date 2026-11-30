package ke;

import android.graphics.Path;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class e implements c {
    private final g a;
    private final Path.FillType b;
    private final je.c c;
    private final je.d d;
    private final je.f e;
    private final je.f f;
    private final String g;
    private final je.b h;
    private final je.b i;
    private final boolean j;

    public e(String str, g gVar, Path.FillType fillType, je.c cVar, je.d dVar, je.f fVar, je.f fVar2, je.b bVar, je.b bVar2, boolean z) {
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

    @Override // ke.c
    public de.c a(com.airbnb.lottie.p pVar, be.j jVar, le.b bVar) {
        return new de.h(pVar, jVar, bVar, this);
    }

    public je.f b() {
        return this.f;
    }

    public Path.FillType c() {
        return this.b;
    }

    public je.c d() {
        return this.c;
    }

    public g e() {
        return this.a;
    }

    public String f() {
        return this.g;
    }

    public je.d g() {
        return this.d;
    }

    public je.f h() {
        return this.e;
    }

    public boolean i() {
        return this.j;
    }
}
