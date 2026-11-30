package ke;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class n implements c {
    private final String a;
    private final je.o<Float, Float> b;

    public n(String str, je.o<Float, Float> oVar) {
        this.a = str;
        this.b = oVar;
    }

    @Override // ke.c
    public de.c a(com.airbnb.lottie.p pVar, be.j jVar, le.b bVar) {
        return new de.q(pVar, bVar, this);
    }

    public je.o<Float, Float> b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }
}
