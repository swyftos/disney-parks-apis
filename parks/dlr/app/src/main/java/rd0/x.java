package rd0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class x {
    private static final int[] c = {1, 1, 2};
    private final v a = new v();
    private final w b = new w();

    x() {
    }

    com.google.zxing.r a(int i, id0.a aVar, int i2) throws com.google.zxing.m {
        int[] iArrN = y.n(aVar, i2, false, c);
        try {
            return this.b.b(i, aVar, iArrN);
        } catch (com.google.zxing.q unused) {
            return this.a.b(i, aVar, iArrN);
        }
    }
}
