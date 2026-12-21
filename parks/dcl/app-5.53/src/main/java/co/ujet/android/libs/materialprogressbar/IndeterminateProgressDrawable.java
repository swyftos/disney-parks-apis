package co.ujet.android.libs.materialprogressbar;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class IndeterminateProgressDrawable extends BaseIndeterminateProgressDrawable {
    public static final RectF n = new RectF(-21.0f, -21.0f, 21.0f, 21.0f);
    public static final RectF o = new RectF(-24.0f, -24.0f, 24.0f, 24.0f);
    public static final RectF p = new RectF(-19.0f, -19.0f, 19.0f, 19.0f);
    public final int j;
    public final int k;
    public final RingPathTransform l;
    public final RingRotation m;

    public static class RingPathTransform {
        public float a;
        public float b;
        public float c;

        @Keep
        public void setTrimPathEnd(float f) {
            this.b = f;
        }

        @Keep
        public void setTrimPathOffset(float f) {
            this.c = f;
        }

        @Keep
        public void setTrimPathStart(float f) {
            this.a = f;
        }
    }

    public static class RingRotation {
        public float a;

        @Keep
        public void setRotation(float f) {
            this.a = f;
        }
    }

    public IndeterminateProgressDrawable(Context context) {
        super(context);
        RingPathTransform ringPathTransform = new RingPathTransform();
        this.l = ringPathTransform;
        RingRotation ringRotation = new RingRotation();
        this.m = ringRotation;
        float f = context.getResources().getDisplayMetrics().density;
        this.j = Math.round(42.0f * f);
        this.k = Math.round(f * 48.0f);
        this.i = new Animator[]{Animators.a(ringPathTransform), Animators.d(ringRotation)};
    }

    @Override // co.ujet.android.libs.materialprogressbar.BasePaintDrawable
    public final void a(Canvas canvas, int i, int i2, Paint paint) {
        float f = i;
        RectF rectF = this.h ? o : n;
        canvas.scale(f / rectF.width(), i2 / rectF.height());
        canvas.translate(rectF.width() / 2.0f, rectF.height() / 2.0f);
        int iSave = canvas.save();
        canvas.rotate(this.m.a);
        RingPathTransform ringPathTransform = this.l;
        float f2 = ringPathTransform.c;
        float f3 = ringPathTransform.a;
        canvas.drawArc(p, ((f2 + f3) * 360.0f) - 90.0f, (ringPathTransform.b - f3) * 360.0f, false, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // co.ujet.android.libs.materialprogressbar.BaseProgressDrawable, co.ujet.android.libs.materialprogressbar.IntrinsicPaddingDrawable
    public final boolean b() {
        return this.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.h ? this.k : this.j;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.h ? this.k : this.j;
    }

    @Override // co.ujet.android.libs.materialprogressbar.BasePaintDrawable
    public final void a(Paint paint) {
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(4.0f);
        paint.setStrokeCap(Paint.Cap.SQUARE);
        paint.setStrokeJoin(Paint.Join.MITER);
    }
}
