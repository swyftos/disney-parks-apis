package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: compiled from: BitmapTransformation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class f implements p116x3.l<Bitmap> {
    @Override // p116x3.l
    public final p126z3.c<Bitmap> a(Context context, p126z3.c<Bitmap> cVar, int i5, int i6) {
        if (!R3.l.v(i5, i6)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i5 + " or height: " + i6 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        A3.d dVarG = com.bumptech.glide.c.d(context).g();
        Bitmap bitmap = cVar.get();
        if (i5 == Integer.MIN_VALUE) {
            i5 = bitmap.getWidth();
        }
        if (i6 == Integer.MIN_VALUE) {
            i6 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(dVarG, bitmap, i5, i6);
        return bitmap.equals(bitmapC) ? cVar : e.f(bitmapC, dVarG);
    }

    protected abstract Bitmap c(A3.d dVar, Bitmap bitmap, int i5, int i6);
}
