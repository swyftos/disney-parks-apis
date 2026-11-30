package gb0;

/* JADX INFO: loaded from: classes30.dex */
public final class k extends g {
    private final g a;
    private final float b;

    public k(g gVar, float f) {
        this.a = gVar;
        this.b = f;
    }

    @Override // gb0.g
    boolean a() {
        return this.a.a();
    }

    @Override // gb0.g
    public void b(float f, float f2, float f3, p pVar) {
        this.a.b(f, f2 - this.b, f3, pVar);
    }
}
