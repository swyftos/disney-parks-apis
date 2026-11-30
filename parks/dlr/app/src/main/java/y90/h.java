package y90;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class h extends g {
    private final float a;

    public h(float f) {
        this.a = f - 0.001f;
    }

    @Override // y90.g
    boolean a() {
        return true;
    }

    @Override // y90.g
    public void b(float f, float f2, float f3, p pVar) {
        float fSqrt = (float) ((((double) this.a) * Math.sqrt(2.0d)) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(this.a, 2.0d) - Math.pow(fSqrt, 2.0d));
        pVar.n(f2 - fSqrt, ((float) (-((((double) this.a) * Math.sqrt(2.0d)) - ((double) this.a)))) + fSqrt2);
        pVar.m(f2, (float) (-((((double) this.a) * Math.sqrt(2.0d)) - ((double) this.a))));
        pVar.m(f2 + fSqrt, ((float) (-((((double) this.a) * Math.sqrt(2.0d)) - ((double) this.a)))) + fSqrt2);
    }
}
