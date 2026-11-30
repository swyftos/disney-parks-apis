package p90;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import com.google.android.material.internal.l;
import i90.e;
import i90.m;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class c {
    public static Rect a(Context context, int i, int i2) {
        TypedArray typedArrayI = l.i(context, null, m.k3, i, i2, new int[0]);
        int dimensionPixelSize = typedArrayI.getDimensionPixelSize(m.n3, context.getResources().getDimensionPixelSize(e.W));
        int dimensionPixelSize2 = typedArrayI.getDimensionPixelSize(m.o3, context.getResources().getDimensionPixelSize(e.X));
        int dimensionPixelSize3 = typedArrayI.getDimensionPixelSize(m.m3, context.getResources().getDimensionPixelSize(e.V));
        int dimensionPixelSize4 = typedArrayI.getDimensionPixelSize(m.l3, context.getResources().getDimensionPixelSize(e.U));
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
