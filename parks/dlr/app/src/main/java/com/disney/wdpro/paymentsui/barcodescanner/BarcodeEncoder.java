package com.disney.wdpro.paymentsui.barcodescanner;

import android.graphics.Bitmap;
import com.google.zxing.g;
import com.google.zxing.l;
import com.google.zxing.w;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class BarcodeEncoder {
    private static final int BLACK = -16777216;
    private static final int WHITE = -1;

    public Bitmap createBitmap(id0.b bVar) {
        int iL = bVar.l();
        int i = bVar.i();
        int[] iArr = new int[iL * i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * iL;
            for (int i4 = 0; i4 < iL; i4++) {
                iArr[i3 + i4] = bVar.f(i4, i2) ? BLACK : -1;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iL, i, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr, 0, iL, 0, 0, iL, i);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.zxing.w */
    public id0.b encode(String str, com.google.zxing.a aVar, int i, int i2) throws w {
        try {
            return new l().b(str, aVar, i, i2);
        } catch (Exception e) {
            throw new w(e);
        } catch (w e2) {
            throw e2;
        }
    }

    public Bitmap encodeBitmap(String str, com.google.zxing.a aVar, int i, int i2) throws w {
        return createBitmap(encode(str, aVar, i, i2));
    }

    public Bitmap encodeBitmap(String str, com.google.zxing.a aVar, int i, int i2, Map<g, ?> map) throws w {
        return createBitmap(encode(str, aVar, i, i2, map));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.zxing.w */
    public id0.b encode(String str, com.google.zxing.a aVar, int i, int i2, Map<g, ?> map) throws w {
        try {
            return new l().a(str, aVar, i, i2, map);
        } catch (Exception e) {
            throw new w(e);
        } catch (w e2) {
            throw e2;
        }
    }
}
