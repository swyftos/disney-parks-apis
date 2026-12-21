package co.ujet.android.libs.materialprogressbar;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.appcompat.widget.TintTypedArray;
import co.ujet.android.libs.materialprogressbar.internal.DrawableCompat;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
public class MaterialProgressBar extends ProgressBar {
    public int a;
    public final TintInfo b;

    public static class TintInfo {
        public ColorStateList a;
        public PorterDuff.Mode b;
        public boolean c;
        public boolean d;
        public ColorStateList e;
        public PorterDuff.Mode f;
        public boolean g;
        public boolean h;
        public ColorStateList i;
        public PorterDuff.Mode j;
        public boolean k;
        public boolean l;
        public ColorStateList m;
        public PorterDuff.Mode n;
        public boolean o;
        public boolean p;
    }

    public MaterialProgressBar(Context context) {
        super(context);
        this.b = new TintInfo();
        a(null, 0, 0);
    }

    public final void a() {
        Drawable indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable == null) {
            return;
        }
        TintInfo tintInfo = this.b;
        if (tintInfo.o || tintInfo.p) {
            indeterminateDrawable.mutate();
            TintInfo tintInfo2 = this.b;
            a(indeterminateDrawable, tintInfo2.m, tintInfo2.o, tintInfo2.n, tintInfo2.p);
        }
    }

    public final void b() {
        Drawable drawableA;
        if (getProgressDrawable() == null) {
            return;
        }
        TintInfo tintInfo = this.b;
        if ((tintInfo.c || tintInfo.d) && (drawableA = a(R.id.progress, true)) != null) {
            TintInfo tintInfo2 = this.b;
            a(drawableA, tintInfo2.a, tintInfo2.c, tintInfo2.b, tintInfo2.d);
        }
    }

    public final void c() {
        Drawable drawableA;
        if (getProgressDrawable() == null) {
            return;
        }
        TintInfo tintInfo = this.b;
        if ((tintInfo.k || tintInfo.l) && (drawableA = a(R.id.background, false)) != null) {
            TintInfo tintInfo2 = this.b;
            a(drawableA, tintInfo2.i, tintInfo2.k, tintInfo2.j, tintInfo2.l);
        }
    }

    public final void d() {
        Drawable drawableA;
        if (getProgressDrawable() == null) {
            return;
        }
        TintInfo tintInfo = this.b;
        if ((tintInfo.g || tintInfo.h) && (drawableA = a(R.id.secondaryProgress, false)) != null) {
            TintInfo tintInfo2 = this.b;
            a(drawableA, tintInfo2.e, tintInfo2.g, tintInfo2.f, tintInfo2.h);
        }
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    @Override // android.widget.ProgressBar
    public ColorStateList getIndeterminateTintList() {
        return this.b.m;
    }

    @Override // android.widget.ProgressBar
    public PorterDuff.Mode getIndeterminateTintMode() {
        return this.b.n;
    }

    @Override // android.widget.ProgressBar
    public ColorStateList getProgressBackgroundTintList() {
        return this.b.i;
    }

    @Override // android.widget.ProgressBar
    public PorterDuff.Mode getProgressBackgroundTintMode() {
        return this.b.j;
    }

    public int getProgressStyle() {
        return this.a;
    }

    @Override // android.widget.ProgressBar
    public ColorStateList getProgressTintList() {
        return this.b.a;
    }

    @Override // android.widget.ProgressBar
    public PorterDuff.Mode getProgressTintMode() {
        return this.b.b;
    }

    @Override // android.widget.ProgressBar
    public ColorStateList getSecondaryProgressTintList() {
        return this.b.e;
    }

    @Override // android.widget.ProgressBar
    public PorterDuff.Mode getSecondaryProgressTintMode() {
        return this.b.f;
    }

    public boolean getShowProgressBackground() {
        Object currentDrawable = getCurrentDrawable();
        if (currentDrawable instanceof ShowBackgroundDrawable) {
            return ((ShowBackgroundDrawable) currentDrawable).a();
        }
        return false;
    }

    public boolean getUseIntrinsicPadding() {
        Object currentDrawable = getCurrentDrawable();
        if (currentDrawable instanceof IntrinsicPaddingDrawable) {
            return ((IntrinsicPaddingDrawable) currentDrawable).b();
        }
        throw new IllegalStateException("Drawable does not implement IntrinsicPaddingDrawable");
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        super.setIndeterminateDrawable(drawable);
        if (this.b != null) {
            a();
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateTintList(ColorStateList colorStateList) {
        TintInfo tintInfo = this.b;
        tintInfo.m = colorStateList;
        tintInfo.o = true;
        a();
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateTintMode(PorterDuff.Mode mode) {
        TintInfo tintInfo = this.b;
        tintInfo.n = mode;
        tintInfo.p = true;
        a();
    }

    @Override // android.widget.ProgressBar
    public void setProgressBackgroundTintList(ColorStateList colorStateList) {
        TintInfo tintInfo = this.b;
        tintInfo.i = colorStateList;
        tintInfo.k = true;
        c();
    }

    @Override // android.widget.ProgressBar
    public void setProgressBackgroundTintMode(PorterDuff.Mode mode) {
        TintInfo tintInfo = this.b;
        tintInfo.j = mode;
        tintInfo.l = true;
        c();
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        super.setProgressDrawable(drawable);
        if (this.b == null || getProgressDrawable() == null) {
            return;
        }
        b();
        c();
        d();
    }

    @Override // android.widget.ProgressBar
    public void setProgressTintList(ColorStateList colorStateList) {
        TintInfo tintInfo = this.b;
        tintInfo.a = colorStateList;
        tintInfo.c = true;
        b();
    }

    @Override // android.widget.ProgressBar
    public void setProgressTintMode(PorterDuff.Mode mode) {
        TintInfo tintInfo = this.b;
        tintInfo.b = mode;
        tintInfo.d = true;
        b();
    }

    @Override // android.widget.ProgressBar
    public void setSecondaryProgressTintList(ColorStateList colorStateList) {
        TintInfo tintInfo = this.b;
        tintInfo.e = colorStateList;
        tintInfo.g = true;
        d();
    }

    @Override // android.widget.ProgressBar
    public void setSecondaryProgressTintMode(PorterDuff.Mode mode) {
        TintInfo tintInfo = this.b;
        tintInfo.f = mode;
        tintInfo.h = true;
        d();
    }

    public void setShowProgressBackground(boolean z) {
        Object currentDrawable = getCurrentDrawable();
        if (currentDrawable instanceof ShowBackgroundDrawable) {
            ((ShowBackgroundDrawable) currentDrawable).a(z);
        }
        Object indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable instanceof ShowBackgroundDrawable) {
            ((ShowBackgroundDrawable) indeterminateDrawable).a(z);
        }
    }

    public void setUseIntrinsicPadding(boolean z) {
        Object currentDrawable = getCurrentDrawable();
        if (currentDrawable instanceof IntrinsicPaddingDrawable) {
            ((IntrinsicPaddingDrawable) currentDrawable).b(z);
        }
        Object indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable instanceof IntrinsicPaddingDrawable) {
            ((IntrinsicPaddingDrawable) indeterminateDrawable).b(z);
        }
    }

    public MaterialProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new TintInfo();
        a(attributeSet, 0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Drawable drawable, ColorStateList colorStateList, boolean z, PorterDuff.Mode mode, boolean z2) {
        if (z || z2) {
            if (z) {
                if (drawable instanceof TintableDrawable) {
                    ((TintableDrawable) drawable).setTintList(colorStateList);
                } else {
                    LogInstrumentation.w("MaterialProgressBar", "Drawable did not implement TintableDrawable, it won't be tinted below Lollipop");
                    drawable.setTintList(colorStateList);
                }
            }
            if (z2) {
                if (drawable instanceof TintableDrawable) {
                    ((TintableDrawable) drawable).setTintMode(mode);
                } else {
                    LogInstrumentation.w("MaterialProgressBar", "Drawable did not implement TintableDrawable, it won't be tinted below Lollipop");
                    drawable.setTintMode(mode);
                }
            }
            if (drawable.isStateful()) {
                drawable.setState(getDrawableState());
            }
        }
    }

    public MaterialProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new TintInfo();
        a(attributeSet, i, 0);
    }

    public final Drawable a(int i, boolean z) {
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable == null) {
            return null;
        }
        progressDrawable.mutate();
        Drawable drawableFindDrawableByLayerId = progressDrawable instanceof LayerDrawable ? ((LayerDrawable) progressDrawable).findDrawableByLayerId(i) : null;
        return (drawableFindDrawableByLayerId == null && z) ? progressDrawable : drawableFindDrawableByLayerId;
    }

    public MaterialProgressBar(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.b = new TintInfo();
        a(attributeSet, i, i2);
    }

    public final void a(AttributeSet attributeSet, int i, int i2) {
        Context context = getContext();
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, co.ujet.android.R.styleable.UjetMaterialProgressBar, i, i2);
        this.a = tintTypedArrayObtainStyledAttributes.getInt(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_progressStyle, 0);
        boolean z = tintTypedArrayObtainStyledAttributes.getBoolean(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_setBothDrawables, false);
        boolean z2 = tintTypedArrayObtainStyledAttributes.getBoolean(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_useIntrinsicPadding, true);
        boolean z3 = tintTypedArrayObtainStyledAttributes.getBoolean(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_showProgressBackground, this.a == 1);
        if (tintTypedArrayObtainStyledAttributes.hasValue(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_progressTint)) {
            this.b.a = tintTypedArrayObtainStyledAttributes.getColorStateList(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_progressTint);
            this.b.c = true;
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_progressTintMode)) {
            this.b.b = DrawableCompat.a(tintTypedArrayObtainStyledAttributes.getInt(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_progressTintMode, -1));
            this.b.d = true;
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_secondaryProgressTint)) {
            this.b.e = tintTypedArrayObtainStyledAttributes.getColorStateList(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_secondaryProgressTint);
            this.b.g = true;
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_secondaryProgressTintMode)) {
            this.b.f = DrawableCompat.a(tintTypedArrayObtainStyledAttributes.getInt(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_secondaryProgressTintMode, -1));
            this.b.h = true;
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_progressBackgroundTint)) {
            this.b.i = tintTypedArrayObtainStyledAttributes.getColorStateList(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_progressBackgroundTint);
            this.b.k = true;
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_progressBackgroundTintMode)) {
            this.b.j = DrawableCompat.a(tintTypedArrayObtainStyledAttributes.getInt(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_progressBackgroundTintMode, -1));
            this.b.l = true;
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_indeterminateTint)) {
            this.b.m = tintTypedArrayObtainStyledAttributes.getColorStateList(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_indeterminateTint);
            this.b.o = true;
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_indeterminateTintMode)) {
            this.b.n = DrawableCompat.a(tintTypedArrayObtainStyledAttributes.getInt(co.ujet.android.R.styleable.UjetMaterialProgressBar_ujet_mpb_indeterminateTintMode, -1));
            this.b.p = true;
        }
        tintTypedArrayObtainStyledAttributes.recycle();
        int i3 = this.a;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalArgumentException("Unknown progress style: " + this.a);
            }
            if ((isIndeterminate() || z) && !isInEditMode()) {
                setIndeterminateDrawable(new IndeterminateHorizontalProgressDrawable(context));
            }
            if (!isIndeterminate() || z) {
                setProgressDrawable(new HorizontalProgressDrawable(context));
            }
        } else {
            if (!isIndeterminate() || z) {
                throw new UnsupportedOperationException("Determinate circular drawable is not yet supported");
            }
            if (!isInEditMode()) {
                setIndeterminateDrawable(new IndeterminateProgressDrawable(context));
            }
        }
        setUseIntrinsicPadding(z2);
        setShowProgressBackground(z3);
    }
}
