package kotlin;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Lc1/w6;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/i0;", "a", "(Ln1/m;I)J", "backgroundColor", "b", "primaryActionColor", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class w6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final w6 f10053a = new w6();

    private w6() {
    }

    @JvmName(name = "getBackgroundColor")
    public final long a(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(1630911716, i6, -1, "androidx.compose.material.SnackbarDefaults.<get-backgroundColor> (Snackbar.kt:201)");
        }
        z3 z3Var = z3.f10204a;
        long jG = k0.g(i0.q(z3Var.a(mVar, 6).i(), 0.8f, 0.0f, 0.0f, 0.0f, 14, null), z3Var.a(mVar, 6).n());
        if (w.P()) {
            w.X();
        }
        return jG;
    }

    @JvmName(name = "getPrimaryActionColor")
    public final long b(@Nullable m mVar, int i6) {
        long jK;
        if (w.P()) {
            w.Y(-810329402, i6, -1, "androidx.compose.material.SnackbarDefaults.<get-primaryActionColor> (Snackbar.kt:221)");
        }
        Colors colorsA = z3.f10204a.a(mVar, 6);
        if (colorsA.o()) {
            jK = k0.g(i0.q(colorsA.n(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), colorsA.j());
        } else {
            jK = colorsA.k();
        }
        if (w.P()) {
            w.X();
        }
        return jK;
    }
}
