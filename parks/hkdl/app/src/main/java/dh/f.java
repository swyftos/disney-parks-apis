package dh;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class f implements ug.m<Bitmap> {
    @Override // ug.m
    public final wg.v<Bitmap> b(Context context, wg.v<Bitmap> vVar, int i, int i2) {
        if (!ph.l.u(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        xg.d dVarF = com.bumptech.glide.b.c(context).f();
        Bitmap bitmap = vVar.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(dVarF, bitmap, i, i2);
        return bitmap.equals(bitmapC) ? vVar : e.d(bitmapC, dVarF);
    }

    protected abstract Bitmap c(xg.d dVar, Bitmap bitmap, int i, int i2);
}
