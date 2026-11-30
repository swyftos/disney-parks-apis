package com.google.zxing.qrcode.decoder;

import java.util.Map;

/* JADX INFO: loaded from: classes36.dex */
public final class e {
    private final se0.c a = new se0.c(se0.a.l);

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
        } catch (se0.e unused) {
            throw com.google.zxing.d.a();
        }
    }

    private qe0.e b(a aVar, Map<com.google.zxing.e, ?> map) throws com.google.zxing.d, com.google.zxing.h {
        j jVarE = aVar.e();
        f fVarD = aVar.d().d();
        b[] bVarArrB = b.b(aVar.c(), jVarE, fVarD);
        int iC = 0;
        for (b bVar : bVarArrB) {
            iC += bVar.c();
        }
        byte[] bArr = new byte[iC];
        int iA = 0;
        int i = 0;
        for (b bVar2 : bVarArrB) {
            byte[] bArrA = bVar2.a();
            int iC2 = bVar2.c();
            iA += a(bArrA, iC2);
            int i2 = 0;
            while (i2 < iC2) {
                bArr[i] = bArrA[i2];
                i2++;
                i++;
            }
        }
        qe0.e eVarA = d.a(bArr, jVarE, fVarD, map);
        eVarA.n(Integer.valueOf(iA));
        return eVarA;
    }

    public qe0.e c(qe0.b bVar, Map<com.google.zxing.e, ?> map) throws com.google.zxing.d, com.google.zxing.h {
        com.google.zxing.d e;
        a aVar = new a(bVar);
        com.google.zxing.h hVar = null;
        try {
            return b(aVar, map);
        } catch (com.google.zxing.d e2) {
            e = e2;
            try {
                aVar.f();
                aVar.g(true);
                aVar.e();
                aVar.d();
                aVar.b();
                qe0.e eVarB = b(aVar, map);
                eVarB.p(new i(true));
                return eVarB;
            } catch (com.google.zxing.d | com.google.zxing.h unused) {
                if (hVar != null) {
                    throw hVar;
                }
                throw e;
            }
        } catch (com.google.zxing.h e3) {
            e = null;
            hVar = e3;
            aVar.f();
            aVar.g(true);
            aVar.e();
            aVar.d();
            aVar.b();
            qe0.e eVarB2 = b(aVar, map);
            eVarB2.p(new i(true));
            return eVarB2;
        }
    }
}
