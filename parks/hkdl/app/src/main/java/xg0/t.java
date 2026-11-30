package xg0;

import android.graphics.Matrix;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class t extends Animation {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public t(float f, float f2, float f3, float f4, boolean z) {
        this.a = f;
        this.b = f2;
        if (z) {
            this.c = (f3 - f4) * 0.5f;
            this.d = (f4 - f3) * 0.5f;
        } else {
            this.c = 0.0f;
            this.d = 0.0f;
        }
        if (z) {
            this.e = f4 * 0.5f;
            this.f = f3 * 0.5f;
        } else {
            this.e = f3 * 0.5f;
            this.f = f4 * 0.5f;
        }
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        transformation.getMatrix().preTranslate(this.c, this.d);
        Matrix matrix = transformation.getMatrix();
        float f2 = this.a;
        matrix.preRotate(((this.b - f2) * f) + f2, this.e, this.f);
    }
}
