package co.ujet.android.libs.materialprogressbar;

import android.content.Context;
import android.graphics.Canvas;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class HorizontalProgressBackgroundDrawable extends BaseSingleHorizontalProgressDrawable implements ShowBackgroundDrawable {
    public boolean m;

    public HorizontalProgressBackgroundDrawable(Context context) {
        super(context);
        this.m = true;
    }

    @Override // co.ujet.android.libs.materialprogressbar.ShowBackgroundDrawable
    public final boolean a() {
        return this.m;
    }

    @Override // co.ujet.android.libs.materialprogressbar.BaseDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.m) {
            super.draw(canvas);
        }
    }

    @Override // co.ujet.android.libs.materialprogressbar.ShowBackgroundDrawable
    public final void a(boolean z) {
        if (this.m != z) {
            this.m = z;
            invalidateSelf();
        }
    }
}
