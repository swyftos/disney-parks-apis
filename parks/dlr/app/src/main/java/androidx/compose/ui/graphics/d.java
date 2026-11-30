package androidx.compose.ui.graphics;

import android.graphics.ColorFilter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\t\u001a\u00060\u0001j\u0002`\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n*\f\b\u0000\u0010\u000b\"\u00020\u00012\u00020\u0001¨\u0006\f"}, d2 = {"Landroidx/compose/ui/graphics/j0;", "Landroid/graphics/ColorFilter;", "b", "(Landroidx/compose/ui/graphics/j0;)Landroid/graphics/ColorFilter;", "Landroidx/compose/ui/graphics/i0;", "color", "Landroidx/compose/ui/graphics/x;", "blendMode", "Landroidx/compose/ui/graphics/NativeColorFilter;", "a", "(JI)Landroid/graphics/ColorFilter;", "NativeColorFilter", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d {
    @NotNull
    public static final ColorFilter a(long j6, int i6) {
        return z.f5278a.a(j6, i6);
    }

    @NotNull
    public static final ColorFilter b(@NotNull j0 j0Var) {
        return j0Var.getNativeColorFilter();
    }
}
