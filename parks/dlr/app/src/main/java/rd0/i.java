package rd0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class i extends y {
    static final int[] j = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};
    private final int[] i = new int[4];

    private static void s(StringBuilder sb, int i) throws com.google.zxing.m {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == j[i2]) {
                sb.insert(0, (char) (i2 + 48));
                return;
            }
        }
        throw com.google.zxing.m.a();
    }

    @Override // rd0.y
    protected int l(id0.a aVar, int[] iArr, StringBuilder sb) throws com.google.zxing.m {
        int[] iArr2 = this.i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iK = aVar.k();
        int i = iArr[1];
        int i2 = 0;
        for (int i3 = 0; i3 < 6 && i < iK; i3++) {
            int iJ = y.j(aVar, iArr2, i, y.h);
            sb.append((char) ((iJ % 10) + 48));
            for (int i4 : iArr2) {
                i += i4;
            }
            if (iJ >= 10) {
                i2 |= 1 << (5 - i3);
            }
        }
        s(sb, i2);
        int i5 = y.n(aVar, i, true, y.e)[1];
        for (int i6 = 0; i6 < 6 && i5 < iK; i6++) {
            sb.append((char) (y.j(aVar, iArr2, i5, y.g) + 48));
            for (int i7 : iArr2) {
                i5 += i7;
            }
        }
        return i5;
    }

    @Override // rd0.y
    com.google.zxing.a q() {
        return com.google.zxing.a.EAN_13;
    }
}
