package ke;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class r implements c {
    private final String a;
    private final int b;
    private final je.h c;
    private final boolean d;

    public r(String str, int i, je.h hVar, boolean z) {
        this.a = str;
        this.b = i;
        this.c = hVar;
        this.d = z;
    }

    @Override // ke.c
    public de.c a(com.airbnb.lottie.p pVar, be.j jVar, le.b bVar) {
        return new de.r(pVar, bVar, this);
    }

    public String b() {
        return this.a;
    }

    public je.h c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public String toString() {
        return "ShapePath{name=" + this.a + ", index=" + this.b + '}';
    }
}
