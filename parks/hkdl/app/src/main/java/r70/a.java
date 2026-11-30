package r70;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.squareup.picasso.b0;
import com.squareup.picasso.c0;
import com.squareup.picasso.d0;
import com.squareup.picasso.v;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import pe0.d;
import vd0.g;
import vd0.u;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class a {
    private v picasso;

    /* JADX INFO: renamed from: r70.a$a, reason: collision with other inner class name */
    private static class C0051a extends d0 {
        private final Map<g, Integer> hints;
        private final u pdf417Writer;

        public C0051a(u uVar) {
            this.pdf417Writer = uVar;
            HashMap map = new HashMap();
            this.hints = map;
            map.put(g.MARGIN, 2);
        }

        private Bitmap j(String str) {
            Bitmap bitmapCreateBitmap = null;
            try {
                ce0.b bVarA = this.pdf417Writer.a(str, vd0.a.PDF_417, 1, 1, this.hints);
                int iK = bVarA.k();
                int iN = bVarA.n();
                bitmapCreateBitmap = Bitmap.createBitmap(iN, iK, Bitmap.Config.ARGB_8888);
                for (int i = 0; i < iN; i++) {
                    for (int i2 = 0; i2 < iK; i2++) {
                        bitmapCreateBitmap.setPixel(i, i2, bVarA.g(i, i2) ? -16777216 : -1);
                    }
                }
                return bitmapCreateBitmap;
            } catch (vd0.v e) {
                e.getMessage();
                return bitmapCreateBitmap;
            }
        }

        public static Uri k(String str) {
            return new Uri.Builder().path(str).scheme("barcode-pdf417").build();
        }

        public boolean c(b0 b0Var) {
            return "barcode-pdf417".equals(b0Var.d.getScheme());
        }

        public d0.a f(b0 b0Var, int i) throws IOException {
            String path = b0Var.d.getPath();
            if (path != null && path.charAt(0) == '/') {
                path = path.substring(1);
            }
            Bitmap bitmapJ = j(path);
            if (bitmapJ != null) {
                return new d0.a(bitmapJ, v.e.MEMORY);
            }
            return null;
        }
    }

    public a(Context context) {
        this.picasso = new v.b(context).a(new C0051a(new d())).b();
    }

    public c0 a(String str) {
        return this.picasso.k(C0051a.k(str));
    }
}
