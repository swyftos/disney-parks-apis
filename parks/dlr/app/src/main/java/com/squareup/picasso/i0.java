package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
final class i0 extends a<h0> {
    i0(v vVar, h0 h0Var, b0 b0Var, int i, int i2, Drawable drawable, String str, Object obj, int i3) {
        super(vVar, h0Var, b0Var, i, i2, i3, drawable, str, obj, false);
    }

    @Override // com.squareup.picasso.a
    void b(Bitmap bitmap, v.e eVar) {
        if (bitmap == null) {
            throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", this));
        }
        h0 h0VarK = k();
        if (h0VarK != null) {
            h0VarK.onBitmapLoaded(bitmap, eVar);
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Target callback must not recycle bitmap!");
            }
        }
    }

    @Override // com.squareup.picasso.a
    void c(Exception exc) {
        h0 h0VarK = k();
        if (h0VarK != null) {
            if (this.g != 0) {
                h0VarK.onBitmapFailed(exc, this.a.d.getResources().getDrawable(this.g));
            } else {
                h0VarK.onBitmapFailed(exc, this.h);
            }
        }
    }
}
