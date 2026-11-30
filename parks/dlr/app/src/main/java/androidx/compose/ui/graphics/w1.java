package androidx.compose.ui.graphics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/graphics/v1;", "start", "stop", "", "fraction", "a", "(Landroidx/compose/ui/graphics/v1;Landroidx/compose/ui/graphics/v1;F)Landroidx/compose/ui/graphics/v1;", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class w1 {
    @NotNull
    public static final Shadow a(@NotNull Shadow shadow, @NotNull Shadow shadow2, float f6) {
        return new Shadow(k0.h(shadow.getColor(), shadow2.getColor(), f6), h2.f.b(shadow.getOffset(), shadow2.getOffset(), f6), z3.c.b(shadow.getBlurRadius(), shadow2.getBlurRadius(), f6), null);
    }
}
