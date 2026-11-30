package y90;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class k extends g {
    private final g a;
    private final float b;

    public k(g gVar, float f) {
        this.a = gVar;
        this.b = f;
    }

    @Override // y90.g
    boolean a() {
        return this.a.a();
    }

    @Override // y90.g
    public void b(float f, float f2, float f3, p pVar) {
        this.a.b(f, f2 - this.b, f3, pVar);
    }
}
