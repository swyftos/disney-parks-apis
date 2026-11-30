package qd0;

import com.google.zxing.d;
import com.google.zxing.h;
import java.util.Map;
import kd0.e;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class c {
    private final kd0.c a = new kd0.c(kd0.a.o);

    private int a(byte[] bArr, int i, int i2, int i3, int i4) throws d {
        int i5 = i2 + i3;
        int i6 = i4 == 0 ? 1 : 2;
        int[] iArr = new int[i5 / i6];
        for (int i7 = 0; i7 < i5; i7++) {
            if (i4 == 0 || i7 % 2 == i4 - 1) {
                iArr[i7 / i6] = bArr[i7 + i] & 255;
            }
        }
        try {
            int iA = this.a.a(iArr, i3 / i6);
            for (int i8 = 0; i8 < i2; i8++) {
                if (i4 == 0 || i8 % 2 == i4 - 1) {
                    bArr[i8 + i] = (byte) iArr[i8 / i6];
                }
            }
            return iA;
        } catch (e unused) {
            throw d.a();
        }
    }

    public id0.e b(id0.b bVar, Map<com.google.zxing.e, ?> map) throws d, h {
        int iA;
        byte[] bArr;
        byte[] bArrA = new a(bVar).a();
        int iA2 = a(bArrA, 0, 10, 10, 0);
        int i = bArrA[0] & 15;
        if (i == 2 || i == 3 || i == 4) {
            iA = iA2 + a(bArrA, 20, 84, 40, 1) + a(bArrA, 20, 84, 40, 2);
            bArr = new byte[94];
        } else {
            if (i != 5) {
                throw h.a();
            }
            iA = iA2 + a(bArrA, 20, 68, 56, 1) + a(bArrA, 20, 68, 56, 2);
            bArr = new byte[78];
        }
        System.arraycopy(bArrA, 0, bArr, 0, 10);
        System.arraycopy(bArrA, 20, bArr, 10, bArr.length - 10);
        id0.e eVarA = b.a(bArr, i);
        eVarA.n(Integer.valueOf(iA));
        return eVarA;
    }
}
