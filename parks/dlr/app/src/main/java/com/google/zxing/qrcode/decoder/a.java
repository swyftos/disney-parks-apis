package com.google.zxing.qrcode.decoder;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class a {
    private final id0.b a;
    private j b;
    private g c;
    private boolean d;

    a(id0.b bVar) throws com.google.zxing.h {
        int i = bVar.i();
        if (i < 21 || (i & 3) != 1) {
            throw com.google.zxing.h.a();
        }
        this.a = bVar;
    }

    private int a(int i, int i2, int i3) {
        boolean z = this.d;
        id0.b bVar = this.a;
        return z ? bVar.f(i2, i) : bVar.f(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    void b() {
        int i = 0;
        while (i < this.a.l()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.a.i(); i3++) {
                if (this.a.f(i, i3) != this.a.f(i3, i)) {
                    this.a.e(i3, i);
                    this.a.e(i, i3);
                }
            }
            i = i2;
        }
    }

    byte[] c() throws com.google.zxing.h {
        g gVarD = d();
        j jVarE = e();
        c cVar = c.values()[gVarD.c()];
        int i = this.a.i();
        cVar.unmaskBitMatrix(this.a, i);
        id0.b bVarA = jVarE.a();
        byte[] bArr = new byte[jVarE.h()];
        int i2 = i - 1;
        boolean z = true;
        int i3 = i2;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i3 > 0) {
            if (i3 == 6) {
                i3--;
            }
            for (int i7 = 0; i7 < i; i7++) {
                int i8 = z ? i2 - i7 : i7;
                for (int i9 = 0; i9 < 2; i9++) {
                    int i10 = i3 - i9;
                    if (!bVarA.f(i10, i8)) {
                        i5++;
                        i6 <<= 1;
                        if (this.a.f(i10, i8)) {
                            i6 |= 1;
                        }
                        if (i5 == 8) {
                            bArr[i4] = (byte) i6;
                            i4++;
                            i5 = 0;
                            i6 = 0;
                        }
                    }
                }
            }
            z = !z;
            i3 -= 2;
        }
        if (i4 == jVarE.h()) {
            return bArr;
        }
        throw com.google.zxing.h.a();
    }

    g d() throws com.google.zxing.h {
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
        int i3 = this.a.i();
        int i4 = i3 - 7;
        for (int i5 = i3 - 1; i5 >= i4; i5--) {
            iA = a(8, i5, iA);
        }
        for (int i6 = i3 - 8; i6 < i3; i6++) {
            iA = a(i6, 8, iA);
        }
        g gVarA = g.a(iA3, iA);
        this.c = gVarA;
        if (gVarA != null) {
            return gVarA;
        }
        throw com.google.zxing.h.a();
    }

    j e() throws com.google.zxing.h {
        j jVar = this.b;
        if (jVar != null) {
            return jVar;
        }
        int i = this.a.i();
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            return j.i(i2);
        }
        int i3 = i - 11;
        int iA = 0;
        int iA2 = 0;
        for (int i4 = 5; i4 >= 0; i4--) {
            for (int i5 = i - 9; i5 >= i3; i5--) {
                iA2 = a(i5, i4, iA2);
            }
        }
        j jVarC = j.c(iA2);
        if (jVarC != null && jVarC.e() == i) {
            this.b = jVarC;
            return jVarC;
        }
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                iA = a(i6, i7, iA);
            }
        }
        j jVarC2 = j.c(iA);
        if (jVarC2 == null || jVarC2.e() != i) {
            throw com.google.zxing.h.a();
        }
        this.b = jVarC2;
        return jVarC2;
    }

    void f() {
        if (this.c == null) {
            return;
        }
        c.values()[this.c.c()].unmaskBitMatrix(this.a, this.a.i());
    }

    void g(boolean z) {
        this.b = null;
        this.c = null;
        this.d = z;
    }
}
