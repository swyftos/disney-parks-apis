package le0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class x {
    private static final int[] c = {1, 1, 2};
    private final v a = new v();
    private final w b = new w();

    x() {
    }

    vd0.q a(int i, ce0.a aVar, int i2) throws vd0.m {
        int[] iArrN = y.n(aVar, i2, false, c);
        try {
            return this.b.b(i, aVar, iArrN);
        } catch (vd0.p unused) {
            return this.a.b(i, aVar, iArrN);
        }
    }
}
