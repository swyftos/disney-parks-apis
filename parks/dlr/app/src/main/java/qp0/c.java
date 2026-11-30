package qp0;

import java.io.ByteArrayOutputStream;
import javax.crypto.Mac;
import wp0.e;
import yp0.g;
import yp0.j;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class c {
    private String a;

    public c(String str) {
        this.a = str;
    }

    public byte[] a(byte[] bArr, byte[] bArr2, int i, int i2, String str) throws g {
        Mac macA = zp0.a.a(this.a, new e(bArr), str);
        int macLength = macA.getMacLength();
        if (i2 > 4294967295L) {
            throw new j("derived key too long " + i2);
        }
        int iCeil = (int) Math.ceil(((double) i2) / ((double) macLength));
        int i3 = iCeil - 1;
        int i4 = i2 - (macLength * i3);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i5 = 0;
        while (i5 < iCeil) {
            int i6 = i5 + 1;
            byte[] bArrB = b(bArr2, i, i6, macA);
            if (i5 == i3) {
                bArrB = yp0.a.n(bArrB, 0, i4);
            }
            byteArrayOutputStream.write(bArrB, 0, bArrB.length);
            i5 = i6;
        }
        return byteArrayOutputStream.toByteArray();
    }

    byte[] b(byte[] bArr, int i, int i2, Mac mac) {
        byte[] bArrDoFinal = null;
        byte[] bArrDoFinal2 = null;
        for (int i3 = 1; i3 <= i; i3++) {
            if (i3 == 1) {
                bArrDoFinal = mac.doFinal(yp0.a.d(bArr, yp0.a.f(i2)));
                bArrDoFinal2 = bArrDoFinal;
            } else {
                bArrDoFinal2 = mac.doFinal(bArrDoFinal2);
                for (int i4 = 0; i4 < bArrDoFinal2.length; i4++) {
                    bArrDoFinal[i4] = (byte) (bArrDoFinal2[i4] ^ bArrDoFinal[i4]);
                }
            }
        }
        return bArrDoFinal;
    }
}
