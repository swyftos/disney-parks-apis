package i4;

import android.graphics.BlendMode;
import android.graphics.Paint;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class f {

    static class a {
        static void a(Paint paint, Object obj) {
            paint.setBlendMode((BlendMode) obj);
        }
    }

    public static boolean a(Paint paint, String str) {
        return paint.hasGlyph(str);
    }

    public static boolean b(Paint paint, i4.a aVar) {
        a.a(paint, aVar != null ? c.a(aVar) : null);
        return true;
    }
}
