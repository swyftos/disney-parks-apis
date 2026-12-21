package co.ujet.android.libs.materialprogressbar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class SingleHorizontalProgressDrawable extends BaseSingleHorizontalProgressDrawable {
    public SingleHorizontalProgressDrawable(Context context) {
        super(context);
    }

    @Override // co.ujet.android.libs.materialprogressbar.BaseSingleHorizontalProgressDrawable
    public final void a(Canvas canvas, Paint paint) {
        int level = getLevel();
        if (level == 0) {
            return;
        }
        int iSave = canvas.save();
        RectF rectF = BaseSingleHorizontalProgressDrawable.k;
        canvas.scale(level / 10000.0f, 1.0f, rectF.left, 0.0f);
        canvas.drawRect(rectF, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        invalidateSelf();
        return true;
    }
}
