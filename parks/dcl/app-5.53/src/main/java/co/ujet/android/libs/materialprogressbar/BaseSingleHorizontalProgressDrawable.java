package co.ujet.android.libs.materialprogressbar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class BaseSingleHorizontalProgressDrawable extends BaseProgressDrawable {
    public static final RectF k = new RectF(-180.0f, -1.0f, 180.0f, 1.0f);
    public static final RectF l = new RectF(-180.0f, -4.0f, 180.0f, 4.0f);
    public final int i;
    public final int j;

    public BaseSingleHorizontalProgressDrawable(Context context) {
        float f = context.getResources().getDisplayMetrics().density;
        this.i = Math.round(4.0f * f);
        this.j = Math.round(f * 16.0f);
    }

    @Override // co.ujet.android.libs.materialprogressbar.BasePaintDrawable
    public final void a(Canvas canvas, int i, int i2, Paint paint) {
        float f = i;
        RectF rectF = this.h ? l : k;
        canvas.scale(f / rectF.width(), i2 / rectF.height());
        canvas.translate(rectF.width() / 2.0f, rectF.height() / 2.0f);
        a(canvas, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.h ? this.j : this.i;
    }

    public void a(Canvas canvas, Paint paint) {
        canvas.drawRect(k, paint);
    }

    @Override // co.ujet.android.libs.materialprogressbar.BasePaintDrawable
    public final void a(Paint paint) {
        paint.setStyle(Paint.Style.FILL);
    }
}
