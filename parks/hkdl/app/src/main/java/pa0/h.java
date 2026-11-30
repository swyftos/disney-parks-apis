package pa0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class h extends g {
    private final float a;

    public h(float f) {
        this.a = f - 0.001f;
    }

    @Override // pa0.g
    boolean a() {
        return true;
    }

    @Override // pa0.g
    public void b(float f, float f2, float f3, p pVar) {
        float fSqrt = (float) ((((double) this.a) * Math.sqrt(2.0d)) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(this.a, 2.0d) - Math.pow(fSqrt, 2.0d));
        pVar.n(f2 - fSqrt, ((float) (-((((double) this.a) * Math.sqrt(2.0d)) - ((double) this.a)))) + fSqrt2);
        pVar.m(f2, (float) (-((((double) this.a) * Math.sqrt(2.0d)) - ((double) this.a))));
        pVar.m(f2 + fSqrt, ((float) (-((((double) this.a) * Math.sqrt(2.0d)) - ((double) this.a)))) + fSqrt2);
    }
}
