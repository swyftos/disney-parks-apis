package ga0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import com.google.android.material.internal.l;
import z90.e;
import z90.m;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public class c {
    public static Rect a(Context context, int i, int i2) {
        TypedArray typedArrayI = l.i(context, null, m.q3, i, i2, new int[0]);
        int dimensionPixelSize = typedArrayI.getDimensionPixelSize(m.t3, context.getResources().getDimensionPixelSize(e.W));
        int dimensionPixelSize2 = typedArrayI.getDimensionPixelSize(m.u3, context.getResources().getDimensionPixelSize(e.X));
        int dimensionPixelSize3 = typedArrayI.getDimensionPixelSize(m.s3, context.getResources().getDimensionPixelSize(e.V));
        int dimensionPixelSize4 = typedArrayI.getDimensionPixelSize(m.r3, context.getResources().getDimensionPixelSize(e.U));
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
