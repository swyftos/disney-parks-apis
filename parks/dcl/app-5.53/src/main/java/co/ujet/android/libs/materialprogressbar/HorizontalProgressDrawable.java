package co.ujet.android.libs.materialprogressbar;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.core.graphics.ColorUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
public class HorizontalProgressDrawable extends LayerDrawable implements IntrinsicPaddingDrawable, ShowBackgroundDrawable, TintableDrawable {
    public final float a;
    public final HorizontalProgressBackgroundDrawable b;
    public final SingleHorizontalProgressDrawable c;
    public final SingleHorizontalProgressDrawable d;
    public boolean e;
    public ColorStateList f;
    public boolean g;
    public int h;

    public HorizontalProgressDrawable(Context context) {
        super(new Drawable[]{new HorizontalProgressBackgroundDrawable(context), new SingleHorizontalProgressDrawable(context), new SingleHorizontalProgressDrawable(context)});
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        try {
            float f = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            this.a = f;
            setId(0, R.id.background);
            this.b = (HorizontalProgressBackgroundDrawable) getDrawable(0);
            setId(1, R.id.secondaryProgress);
            this.c = (SingleHorizontalProgressDrawable) getDrawable(1);
            setId(2, R.id.progress);
            this.d = (SingleHorizontalProgressDrawable) getDrawable(2);
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(new int[]{androidx.appcompat.R.attr.colorControlActivated});
            try {
                int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
                typedArrayObtainStyledAttributes2.recycle();
                setTint(color);
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes2.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // co.ujet.android.libs.materialprogressbar.ShowBackgroundDrawable
    public final boolean a() {
        return this.b.m;
    }

    @Override // co.ujet.android.libs.materialprogressbar.IntrinsicPaddingDrawable
    public final boolean b() {
        return this.b.h;
    }

    public final void c() {
        if (this.g) {
            int alphaComponent = this.h;
            if (!this.b.m) {
                float fAlpha = Color.alpha(alphaComponent) / 255.0f;
                alphaComponent = ColorUtils.setAlphaComponent(alphaComponent, Math.round((((1.0f - fAlpha) * fAlpha) + fAlpha) * 255.0f));
            }
            SingleHorizontalProgressDrawable singleHorizontalProgressDrawable = this.c;
            singleHorizontalProgressDrawable.getClass();
            singleHorizontalProgressDrawable.setTintList(ColorStateList.valueOf(alphaComponent));
            return;
        }
        if (this.e) {
            ColorStateList colorStateListWithAlpha = this.f;
            if (!this.b.m) {
                float f = this.a;
                colorStateListWithAlpha = colorStateListWithAlpha.withAlpha(Math.round((((1.0f - f) * f) + f) * 255.0f));
            }
            this.c.setTintList(colorStateListWithAlpha);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        int alphaComponent = ColorUtils.setAlphaComponent(i, Math.round(Color.alpha(i) * this.a));
        HorizontalProgressBackgroundDrawable horizontalProgressBackgroundDrawable = this.b;
        horizontalProgressBackgroundDrawable.getClass();
        horizontalProgressBackgroundDrawable.setTintList(ColorStateList.valueOf(alphaComponent));
        this.g = true;
        this.h = alphaComponent;
        this.e = false;
        c();
        SingleHorizontalProgressDrawable singleHorizontalProgressDrawable = this.d;
        singleHorizontalProgressDrawable.getClass();
        singleHorizontalProgressDrawable.setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable, co.ujet.android.libs.materialprogressbar.TintableDrawable
    public final void setTintList(ColorStateList colorStateList) {
        ColorStateList colorStateListWithAlpha;
        if (colorStateList != null) {
            if (!colorStateList.isOpaque()) {
                LogInstrumentation.w("HorizontalProgressDrawable", "setTintList() called with a non-opaque ColorStateList, its original alpha will be discarded");
            }
            colorStateListWithAlpha = colorStateList.withAlpha(Math.round(this.a * 255.0f));
        } else {
            colorStateListWithAlpha = null;
        }
        this.b.setTintList(colorStateListWithAlpha);
        this.g = false;
        this.e = true;
        this.f = colorStateListWithAlpha;
        c();
        this.d.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable, co.ujet.android.libs.materialprogressbar.TintableDrawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.b.setTintMode(mode);
        this.c.setTintMode(mode);
        this.d.setTintMode(mode);
    }

    @Override // co.ujet.android.libs.materialprogressbar.ShowBackgroundDrawable
    public final void a(boolean z) {
        HorizontalProgressBackgroundDrawable horizontalProgressBackgroundDrawable = this.b;
        if (horizontalProgressBackgroundDrawable.m != z) {
            horizontalProgressBackgroundDrawable.a(z);
            c();
        }
    }

    @Override // co.ujet.android.libs.materialprogressbar.IntrinsicPaddingDrawable
    public final void b(boolean z) {
        this.b.b(z);
        this.c.b(z);
        this.d.b(z);
    }
}
