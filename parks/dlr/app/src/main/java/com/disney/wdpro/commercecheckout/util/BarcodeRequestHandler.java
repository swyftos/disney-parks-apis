package com.disney.wdpro.commercecheckout.util;

import android.graphics.Bitmap;
import android.net.Uri;
import com.google.zxing.g;
import com.google.zxing.v;
import com.google.zxing.w;
import com.squareup.picasso.b0;
import com.squareup.picasso.d0;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class BarcodeRequestHandler extends d0 {
    private static final int BARCODE_MIN_HEIGHT = 1;
    private static final int BARCODE_MIN_WIDTH = 1;
    private static final String SCHEME_BARCODE = "barcode-pdf417";
    private final Map<g, Integer> hints;
    private final v pdf417Writer;

    public BarcodeRequestHandler(v vVar) {
        this.pdf417Writer = vVar;
        HashMap map = new HashMap();
        this.hints = map;
        map.put(g.MARGIN, 2);
    }

    private Bitmap generateBarcodeImage(String str) {
        Bitmap bitmapCreateBitmap = null;
        try {
            id0.b bVarA = this.pdf417Writer.a(str, com.google.zxing.a.PDF_417, 1, 1, this.hints);
            int i = bVarA.i();
            int iL = bVarA.l();
            bitmapCreateBitmap = Bitmap.createBitmap(iL, i, Bitmap.Config.ARGB_8888);
            for (int i2 = 0; i2 < iL; i2++) {
                for (int i3 = 0; i3 < i; i3++) {
                    bitmapCreateBitmap.setPixel(i2, i3, bVarA.f(i2, i3) ? -16777216 : -1);
                }
            }
            return bitmapCreateBitmap;
        } catch (w e) {
            e.printStackTrace();
            return bitmapCreateBitmap;
        }
    }

    public static Uri toUri(String str) {
        return new Uri.Builder().path(str).scheme(SCHEME_BARCODE).build();
    }

    public boolean canHandleRequest(b0 b0Var) {
        return SCHEME_BARCODE.equals(b0Var.d.getScheme());
    }

    public d0.a load(b0 b0Var, int i) throws IOException {
        String path = b0Var.d.getPath();
        if (path != null && path.charAt(0) == '/') {
            path = path.substring(1);
        }
        Bitmap bitmapGenerateBarcodeImage = generateBarcodeImage(path);
        if (bitmapGenerateBarcodeImage != null) {
            return new d0.a(bitmapGenerateBarcodeImage, com.squareup.picasso.v.e.MEMORY);
        }
        return null;
    }
}
