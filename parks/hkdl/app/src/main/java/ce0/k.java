package ce0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class k extends vd0.b {
    private static final byte[] d = new byte[0];
    private byte[] b;
    private final int[] c;

    public k(vd0.j jVar) {
        super(jVar);
        this.b = d;
        this.c = new int[32];
    }

    private static int g(int[] iArr) throws vd0.m {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            if (i5 > i) {
                i3 = i4;
                i = i5;
            }
            if (i5 > i2) {
                i2 = i5;
            }
        }
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = i8 - i3;
            int i10 = iArr[i8] * i9 * i9;
            if (i10 > i7) {
                i6 = i8;
                i7 = i10;
            }
        }
        if (i3 <= i6) {
            int i11 = i3;
            i3 = i6;
            i6 = i11;
        }
        if (i3 - i6 <= length / 16) {
            throw vd0.m.a();
        }
        int i12 = i3 - 1;
        int i13 = -1;
        int i14 = i12;
        while (i12 > i6) {
            int i15 = i12 - i6;
            int i16 = i15 * i15 * (i3 - i12) * (i2 - iArr[i12]);
            if (i16 > i13) {
                i14 = i12;
                i13 = i16;
            }
            i12--;
        }
        return i14 << 3;
    }

    private void h(int i) {
        if (this.b.length < i) {
            this.b = new byte[i];
        }
        for (int i2 = 0; i2 < 32; i2++) {
            this.c[i2] = 0;
        }
    }

    @Override // vd0.b
    public b b() throws vd0.m {
        vd0.j jVarE = e();
        int iD = jVarE.d();
        int iA = jVarE.a();
        b bVar = new b(iD, iA);
        h(iD);
        int[] iArr = this.c;
        for (int i = 1; i < 5; i++) {
            byte[] bArrC = jVarE.c((iA * i) / 5, this.b);
            int i2 = (iD * 4) / 5;
            for (int i3 = iD / 5; i3 < i2; i3++) {
                int i4 = (bArrC[i3] & 255) >> 3;
                iArr[i4] = iArr[i4] + 1;
            }
        }
        int iG = g(iArr);
        byte[] bArrB = jVarE.b();
        for (int i5 = 0; i5 < iA; i5++) {
            int i6 = i5 * iD;
            for (int i7 = 0; i7 < iD; i7++) {
                if ((bArrB[i6 + i7] & 255) < iG) {
                    bVar.s(i7, i5);
                }
            }
        }
        return bVar;
    }

    @Override // vd0.b
    public a c(int i, a aVar) throws vd0.m {
        vd0.j jVarE = e();
        int iD = jVarE.d();
        if (aVar == null || aVar.m() < iD) {
            aVar = new a(iD);
        } else {
            aVar.d();
        }
        h(iD);
        byte[] bArrC = jVarE.c(i, this.b);
        int[] iArr = this.c;
        for (int i2 = 0; i2 < iD; i2++) {
            int i3 = (bArrC[i2] & 255) >> 3;
            iArr[i3] = iArr[i3] + 1;
        }
        int iG = g(iArr);
        if (iD < 3) {
            for (int i4 = 0; i4 < iD; i4++) {
                if ((bArrC[i4] & 255) < iG) {
                    aVar.s(i4);
                }
            }
        } else {
            int i5 = bArrC[0] & 255;
            int i6 = bArrC[1] & 255;
            int i7 = 1;
            while (i7 < iD - 1) {
                int i8 = i7 + 1;
                int i9 = bArrC[i8] & 255;
                if ((((i6 * 4) - i5) - i9) / 2 < iG) {
                    aVar.s(i7);
                }
                i5 = i6;
                i7 = i8;
                i6 = i9;
            }
        }
        return aVar;
    }
}
