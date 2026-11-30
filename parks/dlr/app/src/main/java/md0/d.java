package md0;

import com.google.zxing.h;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class d {
    private final kd0.c a = new kd0.c(kd0.a.m);

    private int a(byte[] bArr, int i) throws com.google.zxing.d {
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
        } catch (kd0.e unused) {
            throw com.google.zxing.d.a();
        }
    }

    public id0.e b(id0.b bVar) throws com.google.zxing.d, h {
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
        id0.e eVarA = c.a(bArr);
        eVarA.n(Integer.valueOf(iA));
        return eVarA;
    }
}
