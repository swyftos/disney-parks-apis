package net.cachapa.expandablelayout;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class ExpandableLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f49183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f49184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f49185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f49186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f49187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Interpolator f49188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ValueAnimator f49189g;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ExpandableLayout.this.setExpansion(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public interface c {
    }

    public ExpandableLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f49183a = 300;
        this.f49188f = new p208pb.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ExpandableLayout);
            this.f49183a = typedArrayObtainStyledAttributes.getInt(R$styleable.ExpandableLayout_el_duration, 300);
            this.f49185c = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ExpandableLayout_el_expanded, false) ? 1.0f : 0.0f;
            this.f49186d = typedArrayObtainStyledAttributes.getInt(R$styleable.ExpandableLayout_android_orientation, 1);
            this.f49184b = typedArrayObtainStyledAttributes.getFloat(R$styleable.ExpandableLayout_el_parallax, 1.0f);
            typedArrayObtainStyledAttributes.recycle();
            this.f49187e = this.f49185c != 0.0f ? 3 : 0;
            setParallax(this.f49184b);
        }
    }

    private void b(int i10) {
        ValueAnimator valueAnimator = this.f49189g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f49189g = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f49185c, i10);
        this.f49189g = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(this.f49188f);
        this.f49189g.setDuration(this.f49183a);
        this.f49189g.addUpdateListener(new a());
        this.f49189g.addListener(new b(i10));
        this.f49189g.start();
    }

    public void c() {
        d(true);
    }

    public void d(boolean z10) {
        h(false, z10);
    }

    public void e() {
        f(true);
    }

    public void f(boolean z10) {
        h(true, z10);
    }

    public boolean g() {
        int i10 = this.f49187e;
        return i10 == 2 || i10 == 3;
    }

    public int getDuration() {
        return this.f49183a;
    }

    public float getExpansion() {
        return this.f49185c;
    }

    public int getOrientation() {
        return this.f49186d;
    }

    public float getParallax() {
        return this.f49184b;
    }

    public int getState() {
        return this.f49187e;
    }

    public void h(boolean z10, boolean z11) {
        if (z10 == g()) {
            return;
        }
        if (z11) {
            b(z10 ? 1 : 0);
        } else {
            setExpansion(z10 ? 1.0f : 0.0f);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        ValueAnimator valueAnimator = this.f49189g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int i12 = this.f49186d == 0 ? measuredWidth : measuredHeight;
        setVisibility((this.f49185c == 0.0f && i12 == 0) ? 8 : 0);
        int iRound = i12 - Math.round(i12 * this.f49185c);
        float f10 = this.f49184b;
        if (f10 > 0.0f) {
            float f11 = iRound * f10;
            for (int i13 = 0; i13 < getChildCount(); i13++) {
                View childAt = getChildAt(i13);
                if (this.f49186d == 0) {
                    childAt.setTranslationX((getLayoutDirection() != 1 ? -1 : 1) * f11);
                } else {
                    childAt.setTranslationY(-f11);
                }
            }
        }
        if (this.f49186d == 0) {
            setMeasuredDimension(measuredWidth - iRound, measuredHeight);
        } else {
            setMeasuredDimension(measuredWidth, measuredHeight - iRound);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = (Bundle) parcelable;
        float f10 = bundle.getFloat("expansion");
        this.f49185c = f10;
        this.f49187e = f10 == 1.0f ? 3 : 0;
        super.onRestoreInstanceState(bundle.getParcelable("super_state"));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        float f10 = g() ? 1.0f : 0.0f;
        this.f49185c = f10;
        bundle.putFloat("expansion", f10);
        bundle.putParcelable("super_state", parcelableOnSaveInstanceState);
        return bundle;
    }

    public void setDuration(int i10) {
        this.f49183a = i10;
    }

    public void setExpanded(boolean z10) {
        h(z10, true);
    }

    public void setExpansion(float f10) {
        float f11 = this.f49185c;
        if (f11 == f10) {
            return;
        }
        float f12 = f10 - f11;
        if (f10 == 0.0f) {
            this.f49187e = 0;
        } else if (f10 == 1.0f) {
            this.f49187e = 3;
        } else if (f12 < 0.0f) {
            this.f49187e = 1;
        } else if (f12 > 0.0f) {
            this.f49187e = 2;
        }
        setVisibility(this.f49187e == 0 ? 8 : 0);
        this.f49185c = f10;
        requestLayout();
    }

    public void setInterpolator(Interpolator interpolator) {
        this.f49188f = interpolator;
    }

    public void setOrientation(int i10) {
        if (i10 < 0 || i10 > 1) {
            throw new IllegalArgumentException("Orientation must be either 0 (horizontal) or 1 (vertical)");
        }
        this.f49186d = i10;
    }

    public void setParallax(float f10) {
        this.f49184b = Math.min(1.0f, Math.max(0.0f, f10));
    }

    private class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f49191a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f49192b;

        public b(int i10) {
            this.f49191a = i10;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f49192b = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f49192b) {
                return;
            }
            ExpandableLayout.this.f49187e = this.f49191a == 0 ? 0 : 3;
            ExpandableLayout.this.setExpansion(this.f49191a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ExpandableLayout.this.f49187e = this.f49191a == 0 ? 1 : 2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    public void setOnExpansionUpdateListener(c cVar) {
    }
}
