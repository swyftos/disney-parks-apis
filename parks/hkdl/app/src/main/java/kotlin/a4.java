package kotlin;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import kotlin.jvm.JvmName;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Lb1/a4;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/i0;", "a", "(Landroidx/compose/runtime/Composer;I)J", "backgroundColor", "b", "primaryActionColor", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a4 f8989a = new a4();

    private a4() {
    }

    @JvmName(name = "getBackgroundColor")
    public final long a(Composer composer, int i6) {
        if (d.P()) {
            d.Y(1630911716, i6, -1, "androidx.compose.material.SnackbarDefaults.<get-backgroundColor> (Snackbar.kt:201)");
        }
        s2 s2Var = s2.f9692a;
        long jH = k0.h(i0.p(s2Var.a(composer, 6).i(), 0.8f, 0.0f, 0.0f, 0.0f, 14, null), s2Var.a(composer, 6).n());
        if (d.P()) {
            d.X();
        }
        return jH;
    }

    @JvmName(name = "getPrimaryActionColor")
    public final long b(Composer composer, int i6) {
        long jK;
        if (d.P()) {
            d.Y(-810329402, i6, -1, "androidx.compose.material.SnackbarDefaults.<get-primaryActionColor> (Snackbar.kt:221)");
        }
        Colors colorsA = s2.f9692a.a(composer, 6);
        if (colorsA.o()) {
            jK = k0.h(i0.p(colorsA.n(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), colorsA.j());
        } else {
            jK = colorsA.k();
        }
        if (d.P()) {
            d.X();
        }
        return jK;
    }
}
