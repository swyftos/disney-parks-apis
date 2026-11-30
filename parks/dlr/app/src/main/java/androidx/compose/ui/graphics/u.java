package androidx.compose.ui.graphics;

import android.graphics.Shader;
import android.os.Build;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/c2;", "Landroid/graphics/Shader$TileMode;", "a", "(I)Landroid/graphics/Shader$TileMode;", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class u {
    @NotNull
    public static final Shader.TileMode a(int i6) {
        c2.Companion companion = c2.INSTANCE;
        if (c2.f(i6, companion.a())) {
            return Shader.TileMode.CLAMP;
        }
        if (c2.f(i6, companion.d())) {
            return Shader.TileMode.REPEAT;
        }
        if (c2.f(i6, companion.c())) {
            return Shader.TileMode.MIRROR;
        }
        if (c2.f(i6, companion.b()) && Build.VERSION.SDK_INT >= 31) {
            return e2.f5127a.a();
        }
        return Shader.TileMode.CLAMP;
    }
}
