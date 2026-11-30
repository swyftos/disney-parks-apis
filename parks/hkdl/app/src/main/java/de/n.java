package de;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class n implements c {
    private final String a;
    private final ce.o<Float, Float> b;

    public n(String str, ce.o<Float, Float> oVar) {
        this.a = str;
        this.b = oVar;
    }

    @Override // de.c
    public wd.c a(com.airbnb.lottie.p pVar, ud.j jVar, ee.b bVar) {
        return new wd.q(pVar, bVar, this);
    }

    public ce.o<Float, Float> b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }
}
