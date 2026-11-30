package de;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class t implements c {
    private final String a;
    private final a b;
    private final ce.b c;
    private final ce.b d;
    private final ce.b e;
    private final boolean f;

    public enum a {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static a forId(int i) {
            if (i == 1) {
                return SIMULTANEOUSLY;
            }
            if (i == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i);
        }
    }

    public t(String str, a aVar, ce.b bVar, ce.b bVar2, ce.b bVar3, boolean z) {
        this.a = str;
        this.b = aVar;
        this.c = bVar;
        this.d = bVar2;
        this.e = bVar3;
        this.f = z;
    }

    @Override // de.c
    public wd.c a(com.airbnb.lottie.p pVar, ud.j jVar, ee.b bVar) {
        return new wd.u(bVar, this);
    }

    public ce.b b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public ce.b d() {
        return this.e;
    }

    public ce.b e() {
        return this.c;
    }

    public a f() {
        return this.b;
    }

    public boolean g() {
        return this.f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.c + ", end: " + this.d + ", offset: " + this.e + "}";
    }
}
