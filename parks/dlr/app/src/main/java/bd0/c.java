package bd0;

import com.google.zxing.g;
import com.google.zxing.v;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements v {
    private static id0.b b(String str, com.google.zxing.a aVar, int i, int i2, Charset charset, int i3, int i4) {
        if (aVar == com.google.zxing.a.AZTEC) {
            return c(ed0.c.d(str, i3, i4, charset), i, i2);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got " + aVar);
    }

    private static id0.b c(ed0.a aVar, int i, int i2) {
        id0.b bVarA = aVar.a();
        if (bVarA == null) {
            throw new IllegalStateException();
        }
        int iL = bVarA.l();
        int i3 = bVarA.i();
        int iMax = Math.max(i, iL);
        int iMax2 = Math.max(i2, i3);
        int iMin = Math.min(iMax / iL, iMax2 / i3);
        int i4 = (iMax - (iL * iMin)) / 2;
        int i5 = (iMax2 - (i3 * iMin)) / 2;
        id0.b bVar = new id0.b(iMax, iMax2);
        int i6 = 0;
        while (i6 < i3) {
            int i7 = 0;
            int i8 = i4;
            while (i7 < iL) {
                if (bVarA.f(i7, i6)) {
                    bVar.s(i8, i5, iMin, iMin);
                }
                i7++;
                i8 += iMin;
            }
            i6++;
            i5 += iMin;
        }
        return bVar;
    }

    @Override // com.google.zxing.v
    public id0.b a(String str, com.google.zxing.a aVar, int i, int i2, Map<g, ?> map) {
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
