package rg;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j;
import androidx.compose.ui.graphics.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroid/graphics/drawable/Drawable;", "Li2/d;", "a", "(Landroid/graphics/drawable/Drawable;)Li2/d;", "compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class d {
    public static final i2.d a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            Intrinsics.checkNotNullExpressionValue(bitmap, "bitmap");
            return new i2.a(j.c(bitmap), 0L, 0L, 6, (DefaultConstructorMarker) null);
        }
        if (drawable instanceof ColorDrawable) {
            return new i2.c(k0.b(((ColorDrawable) drawable).getColor()), (DefaultConstructorMarker) null);
        }
        if (drawable == null) {
            return new i2.c(i0.b.h(), (DefaultConstructorMarker) null);
        }
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate()");
        return new a(drawableMutate);
    }
}
