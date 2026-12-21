package co.ujet.android.libs.materialprogressbar;

import android.R;
import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class IndeterminateHorizontalProgressDrawable extends BaseIndeterminateProgressDrawable implements ShowBackgroundDrawable {
    public static final RectF p = new RectF(-180.0f, -1.0f, 180.0f, 1.0f);
    public static final RectF q = new RectF(-180.0f, -4.0f, 180.0f, 4.0f);
    public static final RectF r = new RectF(-144.0f, -1.0f, 144.0f, 1.0f);
    public static final RectTransformX s = new RectTransformX(-522.6f);
    public static final RectTransformX t = new RectTransformX(-197.6f);
    public final int j;
    public final int k;
    public boolean l;
    public final float m;
    public final RectTransformX n;
    public final RectTransformX o;

    public static class RectTransformX {
        public float a;
        public float b;

        public RectTransformX(float f) {
            this.a = f;
            this.b = 0.1f;
        }

        @Keep
        public void setScaleX(float f) {
            this.b = f;
        }

        @Keep
        public void setTranslateX(float f) {
            this.a = f;
        }

        public RectTransformX(RectTransformX rectTransformX) {
            this.a = rectTransformX.a;
            this.b = rectTransformX.b;
        }
    }

    public IndeterminateHorizontalProgressDrawable(Context context) {
        super(context);
        this.l = true;
        RectTransformX rectTransformX = new RectTransformX(s);
        this.n = rectTransformX;
        RectTransformX rectTransformX2 = new RectTransformX(t);
        this.o = rectTransformX2;
        float f = context.getResources().getDisplayMetrics().density;
        this.j = Math.round(4.0f * f);
        this.k = Math.round(f * 16.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        try {
            float f2 = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            this.m = f2;
            this.i = new Animator[]{Animators.b(rectTransformX), Animators.c(rectTransformX2)};
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // co.ujet.android.libs.materialprogressbar.ShowBackgroundDrawable
    public final boolean a() {
        return this.l;
    }

    @Override // co.ujet.android.libs.materialprogressbar.BaseProgressDrawable, co.ujet.android.libs.materialprogressbar.IntrinsicPaddingDrawable
    public final boolean b() {
        return this.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.h ? this.k : this.j;
    }

    @Override // co.ujet.android.libs.materialprogressbar.BasePaintDrawable
    public final void a(Canvas canvas, int i, int i2, Paint paint) {
        float f = i;
        RectF rectF = this.h ? q : p;
        canvas.scale(f / rectF.width(), i2 / rectF.height());
        canvas.translate(rectF.width() / 2.0f, rectF.height() / 2.0f);
        if (this.l) {
            paint.setAlpha(Math.round(this.a * this.m));
            canvas.drawRect(p, paint);
            paint.setAlpha(this.a);
        }
        RectTransformX rectTransformX = this.o;
        int iSave = canvas.save();
        canvas.translate(rectTransformX.a, 0.0f);
        canvas.scale(rectTransformX.b, 1.0f);
        RectF rectF2 = r;
        canvas.drawRect(rectF2, paint);
        canvas.restoreToCount(iSave);
        RectTransformX rectTransformX2 = this.n;
        int iSave2 = canvas.save();
        canvas.translate(rectTransformX2.a, 0.0f);
        canvas.scale(rectTransformX2.b, 1.0f);
        canvas.drawRect(rectF2, paint);
        canvas.restoreToCount(iSave2);
    }

    @Override // co.ujet.android.libs.materialprogressbar.BasePaintDrawable
    public final void a(Paint paint) {
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // co.ujet.android.libs.materialprogressbar.ShowBackgroundDrawable
    public final void a(boolean z) {
        if (this.l != z) {
            this.l = z;
            invalidateSelf();
        }
    }
}
