package xa0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import com.google.android.material.internal.l;
import qa0.e;
import qa0.m;

/* JADX INFO: loaded from: classes30.dex */
public class c {
    public static Rect a(Context context, int i, int i2) {
        TypedArray typedArrayI = l.i(context, null, m.MaterialAlertDialog, i, i2, new int[0]);
        int dimensionPixelSize = typedArrayI.getDimensionPixelSize(m.MaterialAlertDialog_backgroundInsetStart, context.getResources().getDimensionPixelSize(e.mtrl_alert_dialog_background_inset_start));
        int dimensionPixelSize2 = typedArrayI.getDimensionPixelSize(m.MaterialAlertDialog_backgroundInsetTop, context.getResources().getDimensionPixelSize(e.mtrl_alert_dialog_background_inset_top));
        int dimensionPixelSize3 = typedArrayI.getDimensionPixelSize(m.MaterialAlertDialog_backgroundInsetEnd, context.getResources().getDimensionPixelSize(e.mtrl_alert_dialog_background_inset_end));
        int dimensionPixelSize4 = typedArrayI.getDimensionPixelSize(m.MaterialAlertDialog_backgroundInsetBottom, context.getResources().getDimensionPixelSize(e.mtrl_alert_dialog_background_inset_bottom));
        typedArrayI.recycle();
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        int i3 = layoutDirection == 1 ? dimensionPixelSize3 : dimensionPixelSize;
        if (layoutDirection != 1) {
            dimensionPixelSize = dimensionPixelSize3;
        }
        return new Rect(i3, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize4);
    }

    public static InsetDrawable b(Drawable drawable, Rect rect) {
        return new InsetDrawable(drawable, rect.left, rect.top, rect.right, rect.bottom);
    }
}
