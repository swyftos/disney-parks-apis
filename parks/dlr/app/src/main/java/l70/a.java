package l70;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.google.zxing.g;
import com.google.zxing.w;
import com.squareup.picasso.b0;
import com.squareup.picasso.c0;
import com.squareup.picasso.d0;
import com.squareup.picasso.v;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import vd0.d;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class a {
    private v picasso;

    /* JADX INFO: renamed from: l70.a$a, reason: collision with other inner class name */
    private static class C0025a extends d0 {
        private static final int BARCODE_MIN_HEIGHT = 1;
        private static final int BARCODE_MIN_WIDTH = 1;
        private static final String SCHEME_BARCODE = "barcode-pdf417";
        private final Map<g, Integer> hints;
        private final com.google.zxing.v pdf417Writer;

        public C0025a(com.google.zxing.v vVar) {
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
                e.getMessage();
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
                return new d0.a(bitmapGenerateBarcodeImage, v.e.MEMORY);
            }
            return null;
        }
    }

    public a(Context context) {
        this.picasso = new v.b(context).a(new C0025a(new d())).b();
    }

    public c0 a(String str) {
        return this.picasso.k(C0025a.toUri(str));
    }
}
