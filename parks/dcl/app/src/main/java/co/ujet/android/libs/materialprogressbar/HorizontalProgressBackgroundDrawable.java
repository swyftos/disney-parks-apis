package co.ujet.android.libs.materialprogressbar;

import android.content.Context;
import android.graphics.Canvas;

/* JADX INFO: loaded from: classes2.dex */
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
