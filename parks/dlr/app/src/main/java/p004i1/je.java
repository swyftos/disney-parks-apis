package p004i1;

import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import m1.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\r\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0011\u0010\u000f\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0011\u0010\u0011\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0011\u0010\u0013\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\n¨\u0006\u0014"}, d2 = {"Li1/je;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/x1;", "f", "(Ln1/m;I)Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "c", "(Ln1/m;I)J", "color", "d", "contentColor", "a", "actionColor", "b", "actionContentColor", "e", "dismissActionContentColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class je {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final je f13960a = new je();

    private je() {
    }

    @JvmName(name = "getActionColor")
    public final long a(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(743425465, i6, -1, "androidx.compose.material3.SnackbarDefaults.<get-actionColor> (Snackbar.kt:425)");
        }
        long jN = h2.n(r0.f18703a.a(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return jN;
    }

    @JvmName(name = "getActionContentColor")
    public final long b(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-1313141593, i6, -1, "androidx.compose.material3.SnackbarDefaults.<get-actionContentColor> (Snackbar.kt:429)");
        }
        long jN = h2.n(r0.f18703a.a(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return jN;
    }

    @JvmName(name = "getColor")
    public final long c(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(987938253, i6, -1, "androidx.compose.material3.SnackbarDefaults.<get-color> (Snackbar.kt:417)");
        }
        long jN = h2.n(r0.f18703a.c(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return jN;
    }

    @JvmName(name = "getContentColor")
    public final long d(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(1021310823, i6, -1, "androidx.compose.material3.SnackbarDefaults.<get-contentColor> (Snackbar.kt:421)");
        }
        long jN = h2.n(r0.f18703a.h(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return jN;
    }

    @JvmName(name = "getDismissActionContentColor")
    public final long e(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-528602817, i6, -1, "androidx.compose.material3.SnackbarDefaults.<get-dismissActionContentColor> (Snackbar.kt:433)");
        }
        long jN = h2.n(r0.f18703a.f(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return jN;
    }

    @JvmName(name = "getShape")
    @NotNull
    public final x1 f(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-551629101, i6, -1, "androidx.compose.material3.SnackbarDefaults.<get-shape> (Snackbar.kt:413)");
        }
        x1 x1VarI = vc.i(r0.f18703a.e(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return x1VarI;
    }
}
