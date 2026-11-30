package if0;

import com.disney.wdpro.eservices_ui.commons.dto.Constants;
import com.google.zxing.qrcode.decoder.f;
import com.google.zxing.v;
import com.google.zxing.w;
import java.util.Map;
import kf0.c;
import kf0.g;

/* JADX INFO: loaded from: classes36.dex */
public final class b implements v {
    private static qe0.b b(g gVar, int i, int i2, int i3) {
        kf0.b bVarA = gVar.a();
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
        qe0.b bVar = new qe0.b(iMax, iMax2);
        int i9 = 0;
        while (i9 < iD) {
            int i10 = 0;
            int i11 = i7;
            while (i10 < iE) {
                if (bVarA.b(i10, i9) == 1) {
                    bVar.s(i11, i8, iMin, iMin);
                }
                i10++;
                i11 += iMin;
            }
            i9++;
            i8 += iMin;
        }
        return bVar;
    }

    @Override // com.google.zxing.v
    public qe0.b a(String str, com.google.zxing.a aVar, int i, int i2, Map<com.google.zxing.g, ?> map) throws w {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (aVar != com.google.zxing.a.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got " + aVar);
        }
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i + Constants.X_CHARACTER + i2);
        }
        f fVarValueOf = f.L;
        int i3 = 4;
        if (map != null) {
            com.google.zxing.g gVar = com.google.zxing.g.ERROR_CORRECTION;
            if (map.containsKey(gVar)) {
                fVarValueOf = f.valueOf(map.get(gVar).toString());
            }
            com.google.zxing.g gVar2 = com.google.zxing.g.MARGIN;
            if (map.containsKey(gVar2)) {
                i3 = Integer.parseInt(map.get(gVar2).toString());
            }
        }
        return b(c.n(str, fVarValueOf, map), i, i2, i3);
    }
}
