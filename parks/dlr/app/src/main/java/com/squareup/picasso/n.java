package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
class n extends a<ImageView> {
    e m;

    n(v vVar, ImageView imageView, b0 b0Var, int i, int i2, int i3, Drawable drawable, String str, Object obj, e eVar, boolean z) {
        super(vVar, imageView, b0Var, i, i2, i3, drawable, str, obj, z);
        this.m = eVar;
    }

    @Override // com.squareup.picasso.a
    void a() {
        super.a();
        if (this.m != null) {
            this.m = null;
        }
    }

    @Override // com.squareup.picasso.a
    public void b(Bitmap bitmap, v.e eVar) {
        if (bitmap == null) {
            throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", this));
        }
        ImageView imageView = (ImageView) this.c.get();
        if (imageView == null) {
            return;
        }
        v vVar = this.a;
        z.c(imageView, vVar.d, bitmap, eVar, this.d, vVar.l);
        e eVar2 = this.m;
        if (eVar2 != null) {
            eVar2.onSuccess();
        }
    }

    @Override // com.squareup.picasso.a
    public void c(Exception exc) {
        ImageView imageView = (ImageView) this.c.get();
        if (imageView == null) {
            return;
        }
        Object drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        int i = this.g;
        if (i != 0) {
            imageView.setImageResource(i);
        } else {
            Drawable drawable2 = this.h;
            if (drawable2 != null) {
                imageView.setImageDrawable(drawable2);
            }
        }
        e eVar = this.m;
        if (eVar != null) {
            eVar.onError(exc);
        }
    }
}
