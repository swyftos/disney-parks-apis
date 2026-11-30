package ke;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class t implements c {
    private final String a;
    private final a b;
    private final je.b c;
    private final je.b d;
    private final je.b e;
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

    public t(String str, a aVar, je.b bVar, je.b bVar2, je.b bVar3, boolean z) {
        this.a = str;
        this.b = aVar;
        this.c = bVar;
        this.d = bVar2;
        this.e = bVar3;
        this.f = z;
    }

    @Override // ke.c
    public de.c a(com.airbnb.lottie.p pVar, be.j jVar, le.b bVar) {
        return new de.u(bVar, this);
    }

    public je.b b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public je.b d() {
        return this.e;
    }

    public je.b e() {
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
