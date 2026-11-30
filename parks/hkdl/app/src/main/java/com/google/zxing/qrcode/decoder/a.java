package com.google.zxing.qrcode.decoder;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class a {
    private final ce0.b a;
    private j b;
    private g c;
    private boolean d;

    a(ce0.b bVar) throws vd0.h {
        int iK = bVar.k();
        if (iK < 21 || (iK & 3) != 1) {
            throw vd0.h.a();
        }
        this.a = bVar;
    }

    private int a(int i, int i2, int i3) {
        boolean z = this.d;
        ce0.b bVar = this.a;
        return z ? bVar.g(i2, i) : bVar.g(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    void b() {
        int i = 0;
        while (i < this.a.n()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.a.k(); i3++) {
                if (this.a.g(i, i3) != this.a.g(i3, i)) {
                    this.a.e(i3, i);
                    this.a.e(i, i3);
                }
            }
            i = i2;
        }
    }

    byte[] c() throws vd0.h {
        g gVarD = d();
        j jVarE = e();
        c cVar = c.values()[gVarD.c()];
        int iK = this.a.k();
        cVar.unmaskBitMatrix(this.a, iK);
        ce0.b bVarA = jVarE.a();
        byte[] bArr = new byte[jVarE.h()];
        int i = iK - 1;
        boolean z = true;
        int i2 = i;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 > 0) {
            if (i2 == 6) {
                i2--;
            }
            for (int i6 = 0; i6 < iK; i6++) {
                int i7 = z ? i - i6 : i6;
                for (int i8 = 0; i8 < 2; i8++) {
                    int i9 = i2 - i8;
                    if (!bVarA.g(i9, i7)) {
                        i4++;
                        i5 <<= 1;
                        if (this.a.g(i9, i7)) {
                            i5 |= 1;
                        }
                        if (i4 == 8) {
                            bArr[i3] = (byte) i5;
                            i3++;
                            i4 = 0;
                            i5 = 0;
                        }
                    }
                }
            }
            z = !z;
            i2 -= 2;
        }
        if (i3 == jVarE.h()) {
            return bArr;
        }
        throw vd0.h.a();
    }

    g d() throws vd0.h {
        g gVar = this.c;
        if (gVar != null) {
            return gVar;
        }
        int iA = 0;
        int iA2 = 0;
        for (int i = 0; i < 6; i++) {
            iA2 = a(i, 8, iA2);
        }
        int iA3 = a(8, 7, a(8, 8, a(7, 8, iA2)));
        for (int i2 = 5; i2 >= 0; i2--) {
            iA3 = a(8, i2, iA3);
        }
        int iK = this.a.k();
        int i3 = iK - 7;
        for (int i4 = iK - 1; i4 >= i3; i4--) {
            iA = a(8, i4, iA);
        }
        for (int i5 = iK - 8; i5 < iK; i5++) {
            iA = a(i5, 8, iA);
        }
        g gVarA = g.a(iA3, iA);
        this.c = gVarA;
        if (gVarA != null) {
            return gVarA;
        }
        throw vd0.h.a();
    }

    j e() throws vd0.h {
        j jVar = this.b;
        if (jVar != null) {
            return jVar;
        }
        int iK = this.a.k();
        int i = (iK - 17) / 4;
        if (i <= 6) {
            return j.i(i);
        }
        int i2 = iK - 11;
        int iA = 0;
        int iA2 = 0;
        for (int i3 = 5; i3 >= 0; i3--) {
            for (int i4 = iK - 9; i4 >= i2; i4--) {
                iA2 = a(i4, i3, iA2);
            }
        }
        j jVarC = j.c(iA2);
        if (jVarC != null && jVarC.e() == iK) {
            this.b = jVarC;
            return jVarC;
        }
        for (int i5 = 5; i5 >= 0; i5--) {
            for (int i6 = iK - 9; i6 >= i2; i6--) {
                iA = a(i5, i6, iA);
            }
        }
        j jVarC2 = j.c(iA);
        if (jVarC2 == null || jVarC2.e() != iK) {
            throw vd0.h.a();
        }
        this.b = jVarC2;
        return jVarC2;
    }

    void f() {
        if (this.c == null) {
            return;
        }
        c.values()[this.c.c()].unmaskBitMatrix(this.a, this.a.k());
    }

    void g(boolean z) {
        this.b = null;
        this.c = null;
        this.d = z;
    }
}
