package rd0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class k extends y {
    private final int[] i = new int[4];

    @Override // rd0.y
    protected int l(id0.a aVar, int[] iArr, StringBuilder sb) throws com.google.zxing.m {
        int[] iArr2 = this.i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iK = aVar.k();
        int i = iArr[1];
        for (int i2 = 0; i2 < 4 && i < iK; i2++) {
            sb.append((char) (y.j(aVar, iArr2, i, y.g) + 48));
            for (int i3 : iArr2) {
                i += i3;
            }
        }
        int i4 = y.n(aVar, i, true, y.e)[1];
        for (int i5 = 0; i5 < 4 && i4 < iK; i5++) {
            sb.append((char) (y.j(aVar, iArr2, i4, y.g) + 48));
            for (int i6 : iArr2) {
                i4 += i6;
            }
        }
        return i4;
    }

    @Override // rd0.y
    com.google.zxing.a q() {
        return com.google.zxing.a.EAN_8;
    }
}
