package ge0;

import vd0.h;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class d {
    private final ee0.c a = new ee0.c(ee0.a.m);

    private int a(byte[] bArr, int i) throws vd0.d {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            int iA = this.a.a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
            return iA;
        } catch (ee0.e unused) {
            throw vd0.d.a();
        }
    }

    public ce0.e b(ce0.b bVar) throws h, vd0.d {
        a aVar = new a(bVar);
        b[] bVarArrB = b.b(aVar.c(), aVar.b());
        int iC = 0;
        for (b bVar2 : bVarArrB) {
            iC += bVar2.c();
        }
        byte[] bArr = new byte[iC];
        int length = bVarArrB.length;
        int iA = 0;
        for (int i = 0; i < length; i++) {
            b bVar3 = bVarArrB[i];
            byte[] bArrA = bVar3.a();
            int iC2 = bVar3.c();
            iA += a(bArrA, iC2);
            for (int i2 = 0; i2 < iC2; i2++) {
                bArr[(i2 * length) + i] = bArrA[i2];
            }
        }
        ce0.e eVarA = c.a(bArr);
        eVarA.n(Integer.valueOf(iA));
        return eVarA;
    }
}
