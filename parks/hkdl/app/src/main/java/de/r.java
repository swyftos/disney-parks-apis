package de;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class r implements c {
    private final String a;
    private final int b;
    private final ce.h c;
    private final boolean d;

    public r(String str, int i, ce.h hVar, boolean z) {
        this.a = str;
        this.b = i;
        this.c = hVar;
        this.d = z;
    }

    @Override // de.c
    public wd.c a(com.airbnb.lottie.p pVar, ud.j jVar, ee.b bVar) {
        return new wd.r(pVar, bVar, this);
    }

    public String b() {
        return this.a;
    }

    public ce.h c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public String toString() {
        return "ShapePath{name=" + this.a + ", index=" + this.b + '}';
    }
}
