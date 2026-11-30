package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a7\u0010\r\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u000f\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0007H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0014\u001a\u00020\u0007*\u00020\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroid/graphics/Bitmap;", "Landroidx/compose/ui/graphics/z0;", "c", "(Landroid/graphics/Bitmap;)Landroidx/compose/ui/graphics/z0;", "", "width", "height", "Landroidx/compose/ui/graphics/a1;", "config", "", "hasAlpha", "Li2/c;", "colorSpace", "a", "(IIIZLi2/c;)Landroidx/compose/ui/graphics/z0;", "b", "(Landroidx/compose/ui/graphics/z0;)Landroid/graphics/Bitmap;", "Landroid/graphics/Bitmap$Config;", "d", "(I)Landroid/graphics/Bitmap$Config;", "e", "(Landroid/graphics/Bitmap$Config;)I", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class j {
    @NotNull
    public static final z0 a(int i6, int i7, int i8, boolean z5, @NotNull i2.c cVar) {
        d(i8);
        return new i(v.a(i6, i7, i8, z5, cVar));
    }

    @NotNull
    public static final Bitmap b(@NotNull z0 z0Var) {
        if (z0Var instanceof i) {
            return ((i) z0Var).getBitmap();
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    @NotNull
    public static final z0 c(@NotNull Bitmap bitmap) {
        return new i(bitmap);
    }

    @NotNull
    public static final Bitmap.Config d(int i6) {
        a1.Companion companion = a1.INSTANCE;
        if (a1.i(i6, companion.b())) {
            return Bitmap.Config.ARGB_8888;
        }
        if (a1.i(i6, companion.a())) {
            return Bitmap.Config.ALPHA_8;
        }
        if (a1.i(i6, companion.e())) {
            return Bitmap.Config.RGB_565;
        }
        if (a1.i(i6, companion.c())) {
            return Bitmap.Config.RGBA_F16;
        }
        return a1.i(i6, companion.d()) ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    public static final int e(@NotNull Bitmap.Config config) {
        if (config == Bitmap.Config.ALPHA_8) {
            return a1.INSTANCE.a();
        }
        if (config == Bitmap.Config.RGB_565) {
            return a1.INSTANCE.e();
        }
        if (config == Bitmap.Config.ARGB_4444) {
            return a1.INSTANCE.b();
        }
        if (config == Bitmap.Config.RGBA_F16) {
            return a1.INSTANCE.c();
        }
        return config == Bitmap.Config.HARDWARE ? a1.INSTANCE.d() : a1.INSTANCE.b();
    }
}
