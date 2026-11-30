package wd0;

import java.nio.charset.Charset;
import java.util.Map;
import vd0.g;
import vd0.u;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class c implements u {
    private static ce0.b b(String str, vd0.a aVar, int i, int i2, Charset charset, int i3, int i4) {
        if (aVar == vd0.a.AZTEC) {
            return c(zd0.c.d(str, i3, i4, charset), i, i2);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got " + aVar);
    }

    private static ce0.b c(zd0.a aVar, int i, int i2) {
        ce0.b bVarA = aVar.a();
        if (bVarA == null) {
            throw new IllegalStateException();
        }
        int iN = bVarA.n();
        int iK = bVarA.k();
        int iMax = Math.max(i, iN);
        int iMax2 = Math.max(i2, iK);
        int iMin = Math.min(iMax / iN, iMax2 / iK);
        int i3 = (iMax - (iN * iMin)) / 2;
        int i4 = (iMax2 - (iK * iMin)) / 2;
        ce0.b bVar = new ce0.b(iMax, iMax2);
        int i5 = 0;
        while (i5 < iK) {
            int i6 = 0;
            int i7 = i3;
            while (i6 < iN) {
                if (bVarA.g(i6, i5)) {
                    bVar.t(i7, i4, iMin, iMin);
                }
                i6++;
                i7 += iMin;
            }
            i5++;
            i4 += iMin;
        }
        return bVar;
    }

    @Override // vd0.u
    public ce0.b a(String str, vd0.a aVar, int i, int i2, Map<g, ?> map) {
        Charset charsetForName = null;
        int i3 = 33;
        int i4 = 0;
        if (map != null) {
            g gVar = g.CHARACTER_SET;
            charsetForName = map.containsKey(gVar) ? Charset.forName(map.get(gVar).toString()) : null;
            g gVar2 = g.ERROR_CORRECTION;
            i3 = map.containsKey(gVar2) ? Integer.parseInt(map.get(gVar2).toString()) : 33;
            g gVar3 = g.AZTEC_LAYERS;
            if (map.containsKey(gVar3)) {
                i4 = Integer.parseInt(map.get(gVar3).toString());
            }
        }
        return b(str, aVar, i, i2, charsetForName, i3, i4);
    }
}
