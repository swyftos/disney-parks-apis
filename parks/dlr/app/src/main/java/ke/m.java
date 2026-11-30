package ke;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class m implements c {
    private final String a;
    private final je.b b;
    private final je.b c;
    private final je.n d;
    private final boolean e;

    public m(String str, je.b bVar, je.b bVar2, je.n nVar, boolean z) {
        this.a = str;
        this.b = bVar;
        this.c = bVar2;
        this.d = nVar;
        this.e = z;
    }

    @Override // ke.c
    public de.c a(com.airbnb.lottie.p pVar, be.j jVar, le.b bVar) {
        return new de.p(pVar, bVar, this);
    }

    public je.b b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public je.b d() {
        return this.c;
    }

    public je.n e() {
        return this.d;
    }

    public boolean f() {
        return this.e;
    }
}
