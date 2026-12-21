package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: compiled from: BitmapTransformation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class f implements p291w3.l<Bitmap> {
    @Override // p291w3.l
    public final p317y3.c<Bitmap> b(Context context, p317y3.c<Bitmap> cVar, int i10, int i11) {
        if (!Q3.l.v(i10, i11)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i10 + " or height: " + i11 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        p330z3.d dVarG = com.bumptech.glide.c.d(context).g();
        Bitmap bitmap = cVar.get();
        if (i10 == Integer.MIN_VALUE) {
            i10 = bitmap.getWidth();
        }
        if (i11 == Integer.MIN_VALUE) {
            i11 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(dVarG, bitmap, i10, i11);
        return bitmap.equals(bitmapC) ? cVar : e.f(bitmapC, dVarG);
    }

    protected abstract Bitmap c(p330z3.d dVar, Bitmap bitmap, int i10, int i11);
}
