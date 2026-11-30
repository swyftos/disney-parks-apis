package com.disney.wdpro.ma.support.extensions;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"setColorFilterCompat", "", "Landroid/graphics/drawable/Drawable;", "color", "", "ma-support-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DrawableExtensionsKt {
    @Deprecated(message = "Use DrawableExtensions in ma-core", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.core.support.extensions.setColorFilterCompat", imports = {}))
    public static final void setColorFilterCompat(@NotNull Drawable drawable, int i) {
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        drawable.setColorFilter(new BlendModeColorFilter(i, BlendMode.SRC_IN));
    }
}
