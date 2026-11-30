package n1;

import android.content.Context;
import android.graphics.Canvas;
import androidx.compose.ui.graphics.c;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.j;
import apptentive.com.android.feedback.Apptentive;
import hb.BitmapImage;
import hb.DrawableImage;
import hb.v;
import j2.f;
import kotlin.Metadata;
import l2.b;
import l2.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\"\u001c\u0010\u000e\u001a\u00060\nj\u0002`\u000b*\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lhb/n;", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "Landroidx/compose/ui/graphics/t0;", "filterQuality", "Ll2/d;", "a", "(Lhb/n;Landroid/content/Context;I)Ll2/d;", "Landroidx/compose/ui/graphics/c0;", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "c", "(Landroidx/compose/ui/graphics/c0;)Landroid/graphics/Canvas;", "nativeCanvas", "coil-compose-core_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class n {
    @NotNull
    public static final d a(@NotNull hb.n nVar, @NotNull Context context, int i) {
        if (nVar instanceof BitmapImage) {
            return b.b(j.c(((BitmapImage) nVar).getBitmap()), 0L, 0L, i, 6, (Object) null);
        }
        return nVar instanceof DrawableImage ? new q80.b(v.a(nVar, context.getResources()).mutate()) : new m(nVar);
    }

    public static /* synthetic */ d b(hb.n nVar, Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = f.c0.b();
        }
        return a(nVar, context, i);
    }

    @NotNull
    public static final Canvas c(@NotNull c0 c0Var) {
        return c.d(c0Var);
    }
}
