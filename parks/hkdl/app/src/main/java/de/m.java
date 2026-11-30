package de;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class m implements c {
    private final String a;
    private final ce.b b;
    private final ce.b c;
    private final ce.n d;
    private final boolean e;

    public m(String str, ce.b bVar, ce.b bVar2, ce.n nVar, boolean z) {
        this.a = str;
        this.b = bVar;
        this.c = bVar2;
        this.d = nVar;
        this.e = z;
    }

    @Override // de.c
    public wd.c a(com.airbnb.lottie.p pVar, ud.j jVar, ee.b bVar) {
        return new wd.p(pVar, bVar, this);
    }

    public ce.b b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public ce.b d() {
        return this.c;
    }

    public ce.n e() {
        return this.d;
    }

    public boolean f() {
        return this.e;
    }
}
