package co.ujet.android.libs.materialprogressbar;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public abstract class BasePaintDrawable extends BaseDrawable {
    public Paint g;

    @Override // co.ujet.android.libs.materialprogressbar.BaseDrawable
    public final void a(Canvas canvas, int i, int i2) {
        if (this.g == null) {
            Paint paint = new Paint();
            this.g = paint;
            paint.setAntiAlias(true);
            this.g.setColor(-16777216);
            a(this.g);
        }
        this.g.setAlpha(this.a);
        Paint paint2 = this.g;
        ColorFilter colorFilter = this.b;
        if (colorFilter == null) {
            colorFilter = this.e;
        }
        paint2.setColorFilter(colorFilter);
        a(canvas, i, i2, this.g);
    }

    public abstract void a(Canvas canvas, int i, int i2, Paint paint);

    public abstract void a(Paint paint);

    @Override // co.ujet.android.libs.materialprogressbar.BaseDrawable, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.a;
    }

    @Override // co.ujet.android.libs.materialprogressbar.BaseDrawable, android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.b;
    }

    @Override // co.ujet.android.libs.materialprogressbar.BaseDrawable, android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f;
    }

    @Override // co.ujet.android.libs.materialprogressbar.BaseDrawable, android.graphics.drawable.Drawable
    public final /* bridge */ /* synthetic */ int getOpacity() {
        return -3;
    }

    @Override // co.ujet.android.libs.materialprogressbar.BaseDrawable, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b = colorFilter;
        invalidateSelf();
    }

    @Override // co.ujet.android.libs.materialprogressbar.BaseDrawable, android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }
}
