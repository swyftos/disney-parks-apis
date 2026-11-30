package ue0;

import com.google.zxing.qrcode.decoder.f;
import java.util.Map;
import vd0.u;
import vd0.v;
import we0.c;
import we0.g;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class b implements u {
    private static ce0.b b(g gVar, int i, int i2, int i3) {
        we0.b bVarA = gVar.a();
        if (bVarA == null) {
            throw new IllegalStateException();
        }
        int iE = bVarA.e();
        int iD = bVarA.d();
        int i4 = i3 * 2;
        int i5 = iE + i4;
        int i6 = i4 + iD;
        int iMax = Math.max(i, i5);
        int iMax2 = Math.max(i2, i6);
        int iMin = Math.min(iMax / i5, iMax2 / i6);
        int i7 = (iMax - (iE * iMin)) / 2;
        int i8 = (iMax2 - (iD * iMin)) / 2;
        ce0.b bVar = new ce0.b(iMax, iMax2);
        int i9 = 0;
        while (i9 < iD) {
            int i10 = 0;
            int i11 = i7;
            while (i10 < iE) {
                if (bVarA.b(i10, i9) == 1) {
                    bVar.t(i11, i8, iMin, iMin);
                }
                i10++;
                i11 += iMin;
            }
            i9++;
            i8 += iMin;
        }
        return bVar;
    }

    @Override // vd0.u
    public ce0.b a(String str, vd0.a aVar, int i, int i2, Map<vd0.g, ?> map) throws v {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (aVar != vd0.a.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got " + aVar);
        }
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i + 'x' + i2);
        }
        f fVarValueOf = f.L;
        int i3 = 4;
        if (map != null) {
            vd0.g gVar = vd0.g.ERROR_CORRECTION;
            if (map.containsKey(gVar)) {
                fVarValueOf = f.valueOf(map.get(gVar).toString());
            }
            vd0.g gVar2 = vd0.g.MARGIN;
            if (map.containsKey(gVar2)) {
                i3 = Integer.parseInt(map.get(gVar2).toString());
            }
        }
        return b(c.n(str, fVarValueOf, map), i, i2, i3);
    }
}
