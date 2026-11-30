package pe0;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Map;
import te0.e;
import vd0.g;
import vd0.u;
import vd0.v;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class d implements u {
    private static ce0.b b(byte[][] bArr, int i) {
        int i2 = i * 2;
        ce0.b bVar = new ce0.b(bArr[0].length + i2, bArr.length + i2);
        bVar.b();
        int iK = (bVar.k() - i) - 1;
        int i3 = 0;
        while (i3 < bArr.length) {
            byte[] bArr2 = bArr[i3];
            for (int i4 = 0; i4 < bArr[0].length; i4++) {
                if (bArr2[i4] == 1) {
                    bVar.s(i4 + i, iK);
                }
            }
            i3++;
            iK--;
        }
        return bVar;
    }

    private static ce0.b c(e eVar, String str, int i, int i2, int i3, int i4, boolean z) throws v {
        boolean z2;
        eVar.e(str, i, z);
        byte[][] bArrB = eVar.f().b(1, 4);
        if ((i3 > i2) != (bArrB[0].length < bArrB.length)) {
            bArrB = d(bArrB);
            z2 = true;
        } else {
            z2 = false;
        }
        int iMin = Math.min(i2 / bArrB[0].length, i3 / bArrB.length);
        if (iMin <= 1) {
            return b(bArrB, i4);
        }
        byte[][] bArrB2 = eVar.f().b(iMin, iMin * 4);
        if (z2) {
            bArrB2 = d(bArrB2);
        }
        return b(bArrB2, i4);
    }

    private static byte[][] d(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    @Override // vd0.u
    public ce0.b a(String str, vd0.a aVar, int i, int i2, Map<g, ?> map) throws v {
        if (aVar != vd0.a.PDF_417) {
            throw new IllegalArgumentException("Can only encode PDF_417, but got " + aVar);
        }
        e eVar = new e();
        boolean z = false;
        int i3 = 30;
        int i4 = 2;
        if (map != null) {
            g gVar = g.PDF417_COMPACT;
            if (map.containsKey(gVar)) {
                eVar.h(Boolean.parseBoolean(map.get(gVar).toString()));
            }
            g gVar2 = g.PDF417_COMPACTION;
            if (map.containsKey(gVar2)) {
                eVar.i(te0.c.valueOf(map.get(gVar2).toString()));
            }
            g gVar3 = g.PDF417_DIMENSIONS;
            if (map.containsKey(gVar3)) {
                te0.d dVar = (te0.d) map.get(gVar3);
                eVar.j(dVar.a(), dVar.c(), dVar.b(), dVar.d());
            }
            g gVar4 = g.MARGIN;
            i3 = map.containsKey(gVar4) ? Integer.parseInt(map.get(gVar4).toString()) : 30;
            g gVar5 = g.ERROR_CORRECTION;
            i4 = map.containsKey(gVar5) ? Integer.parseInt(map.get(gVar5).toString()) : 2;
            g gVar6 = g.CHARACTER_SET;
            if (map.containsKey(gVar6)) {
                eVar.k(Charset.forName(map.get(gVar6).toString()));
            }
            g gVar7 = g.PDF417_AUTO_ECI;
            if (map.containsKey(gVar7) && Boolean.parseBoolean(map.get(gVar7).toString())) {
                z = true;
            }
        }
        return c(eVar, str, i4, i, i2, i3, z);
    }
}
