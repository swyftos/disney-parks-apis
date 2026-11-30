package com.google.zxing.qrcode.decoder;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class e {
    private final ee0.c a = new ee0.c(ee0.a.l);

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

    private ce0.e c(a aVar, Map<vd0.e, ?> map) throws vd0.h, vd0.d {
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
        ce0.e eVarA = d.a(bArr, jVarE, fVarD, map);
        eVarA.n(Integer.valueOf(iA));
        return eVarA;
    }

    public ce0.e b(ce0.b bVar, Map<vd0.e, ?> map) throws vd0.h, vd0.d {
        vd0.d e;
        a aVar = new a(bVar);
        vd0.h hVar = null;
        try {
            return c(aVar, map);
        } catch (vd0.d e2) {
            e = e2;
            try {
                aVar.f();
                aVar.g(true);
                aVar.e();
                aVar.d();
                aVar.b();
                ce0.e eVarC = c(aVar, map);
                eVarC.p(new i(true));
                return eVarC;
            } catch (vd0.d | vd0.h unused) {
                if (hVar != null) {
                    throw hVar;
                }
                throw e;
            }
        } catch (vd0.h e3) {
            e = null;
            hVar = e3;
            aVar.f();
            aVar.g(true);
            aVar.e();
            aVar.d();
            aVar.b();
            ce0.e eVarC2 = c(aVar, map);
            eVarC2.p(new i(true));
            return eVarC2;
        }
    }
}
