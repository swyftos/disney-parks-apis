package k1;

import ab.BitmapImage;
import ab.DrawableImage;
import ab.v;
import android.content.Context;
import android.graphics.Canvas;
import androidx.compose.ui.graphics.c;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.j;
import g2.f;
import i2.b;
import i2.d;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\"\u001c\u0010\u000e\u001a\u00060\nj\u0002`\u000b*\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lab/n;", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "Landroidx/compose/ui/graphics/t0;", "filterQuality", "Li2/d;", "a", "(Lab/n;Landroid/content/Context;I)Li2/d;", "Landroidx/compose/ui/graphics/c0;", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "c", "(Landroidx/compose/ui/graphics/c0;)Landroid/graphics/Canvas;", "nativeCanvas", "coil-compose-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class n {
    public static final d a(ab.n nVar, Context context, int i) {
        if (nVar instanceof BitmapImage) {
            return b.b(j.c(((BitmapImage) nVar).getBitmap()), 0L, 0L, i, 6, (Object) null);
        }
        return nVar instanceof DrawableImage ? new i90.b(v.a(nVar, context.getResources()).mutate()) : new m(nVar);
    }

    public static /* synthetic */ d b(ab.n nVar, Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = f.s0.b();
        }
        return a(nVar, context, i);
    }

    public static final Canvas c(c0 c0Var) {
        return c.d(c0Var);
    }
}
