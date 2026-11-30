package com.snap.camerakit.internal;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class cf5 {
    public static final Logger a = Logger.getLogger(cf5.class.getName());
    public static final byte[] b = "-bin".getBytes(ox0.a);

    public static boolean a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length - bArr2.length;
        if (length < 0) {
            return false;
        }
        for (int i = length; i < bArr.length; i++) {
            if (bArr[i] != bArr2[i - length]) {
                return false;
            }
        }
        return true;
    }

    public static byte[][] b(jg1 jg1Var) {
        Charset charset = yq1.a;
        int i = jg1Var.b * 2;
        byte[][] bArr = new byte[i][];
        Object[] objArr = jg1Var.a;
        if (objArr instanceof byte[][]) {
            System.arraycopy(objArr, 0, bArr, 0, i);
        } else {
            for (int i2 = 0; i2 < jg1Var.b; i2++) {
                int i3 = i2 * 2;
                Object[] objArr2 = jg1Var.a;
                bArr[i3] = (byte[]) objArr2[i3];
                int i4 = i3 + 1;
                Object obj = objArr2[i4];
                if (!(obj instanceof byte[])) {
                    lr3.a(obj);
                    throw null;
                }
                bArr[i4] = (byte[]) obj;
            }
        }
        int i5 = 0;
        for (int i6 = 0; i6 < i; i6 += 2) {
            byte[] bArr2 = bArr[i6];
            byte[] bArr3 = bArr[i6 + 1];
            if (a(bArr2, b)) {
                bArr[i5] = bArr2;
                bArr[i5 + 1] = yq1.b.c(bArr3).getBytes(ox0.a);
            } else {
                int length = bArr3.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        bArr[i5] = bArr2;
                        bArr[i5 + 1] = bArr3;
                    } else {
                        byte b2 = bArr3[i7];
                        if (b2 < 32 || b2 > 126) {
                            String str = new String(bArr2, ox0.a);
                            a.warning("Metadata key=" + str + ", value=" + Arrays.toString(bArr3) + " contains invalid ASCII characters");
                        } else {
                            i7++;
                        }
                    }
                }
            }
            i5 += 2;
        }
        return i5 == i ? bArr : (byte[][]) Arrays.copyOfRange(bArr, 0, i5);
    }

    public static byte[][] c(byte[][] bArr) {
        int i = 0;
        while (i < bArr.length) {
            byte[] bArr2 = bArr[i];
            int i2 = i + 1;
            byte[] bArr3 = bArr[i2];
            if (a(bArr2, b)) {
                for (byte b2 : bArr3) {
                    if (b2 == 44) {
                        ArrayList arrayList = new ArrayList(bArr.length + 10);
                        for (int i3 = 0; i3 < i; i3++) {
                            arrayList.add(bArr[i3]);
                        }
                        while (i < bArr.length) {
                            byte[] bArr4 = bArr[i];
                            byte[] bArr5 = bArr[i + 1];
                            if (a(bArr4, b)) {
                                int i4 = 0;
                                for (int i5 = 0; i5 <= bArr5.length; i5++) {
                                    if (i5 == bArr5.length || bArr5[i5] == 44) {
                                        byte[] bArrF = fd.c.f(new String(bArr5, i4, i5 - i4, ox0.a));
                                        arrayList.add(bArr4);
                                        arrayList.add(bArrF);
                                        i4 = i5 + 1;
                                    }
                                }
                            } else {
                                arrayList.add(bArr4);
                                arrayList.add(bArr5);
                            }
                            i += 2;
                        }
                        return (byte[][]) arrayList.toArray(new byte[0][]);
                    }
                }
                bArr[i2] = fd.c.f(new String(bArr3, ox0.a));
            }
            i += 2;
        }
        return bArr;
    }
}
