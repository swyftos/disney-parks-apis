package gh;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class f implements xg.l<Bitmap> {
    @Override // xg.l
    public final zg.v<Bitmap> b(Context context, zg.v<Bitmap> vVar, int i, int i2) {
        if (!sh.l.t(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        ah.d dVarF = com.bumptech.glide.b.c(context).f();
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

    protected abstract Bitmap c(ah.d dVar, Bitmap bitmap, int i, int i2);
}
