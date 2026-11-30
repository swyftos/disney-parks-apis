package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/graphics/v;", "", "<init>", "()V", "", "width", "height", "Landroidx/compose/ui/graphics/a1;", "bitmapConfig", "", "hasAlpha", "Li2/c;", "colorSpace", "Landroid/graphics/Bitmap;", "a", "(IIIZLi2/c;)Landroid/graphics/Bitmap;", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final v f5242a = new v();

    private v() {
    }

    @JvmStatic
    @NotNull
    public static final Bitmap a(int width, int height, int bitmapConfig, boolean hasAlpha, @NotNull i2.c colorSpace) {
        return Bitmap.createBitmap((DisplayMetrics) null, width, height, j.d(bitmapConfig), hasAlpha, e.a(colorSpace));
    }
}
