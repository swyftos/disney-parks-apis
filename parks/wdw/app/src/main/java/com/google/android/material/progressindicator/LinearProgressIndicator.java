package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes30.dex */
public class LinearProgressIndicator extends BaseProgressIndicator<n> {
    public static final int q = qa0.l.Widget_MaterialComponents_LinearProgressIndicator;

    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, qa0.c.linearProgressIndicatorStyle);
    }

    private void v() {
        k kVar = new k((n) this.a);
        setIndeterminateDrawable(j.w(getContext(), (n) this.a, kVar));
        setProgressDrawable(f.B(getContext(), (n) this.a, kVar));
    }

    public int getIndeterminateAnimationType() {
        return ((n) this.a).o;
    }

    public int getIndicatorDirection() {
        return ((n) this.a).p;
    }

    public int getTrackInnerCornerRadius() {
        return ((n) this.a).t;
    }

    public Integer getTrackStopIndicatorPadding() {
        return ((n) this.a).s;
    }

    public int getTrackStopIndicatorSize() {
        return ((n) this.a).r;
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        S s = this.a;
        n nVar = (n) s;
        boolean z2 = true;
        if (((n) s).p != 1 && ((getLayoutDirection() != 1 || ((n) this.a).p != 2) && (getLayoutDirection() != 0 || ((n) this.a).p != 3))) {
            z2 = false;
        }
        nVar.q = z2;
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        int paddingLeft = i - (getPaddingLeft() + getPaddingRight());
        int paddingTop = i2 - (getPaddingTop() + getPaddingBottom());
        j<n> indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
        f<n> progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void q(int i, boolean z) {
        S s = this.a;
        if (s != 0 && ((n) s).o == 0 && isIndeterminate()) {
            return;
        }
        super.q(i, z);
    }

    public void setIndeterminateAnimationType(int i) {
        if (((n) this.a).o == i) {
            return;
        }
        if (t() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        S s = this.a;
        ((n) s).o = i;
        ((n) s).h();
        if (i == 0) {
            getIndeterminateDrawable().A(new l((n) this.a));
        } else {
            getIndeterminateDrawable().A(new m(getContext(), (n) this.a));
        }
        p();
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(int... iArr) {
        super.setIndicatorColor(iArr);
        ((n) this.a).h();
    }

    public void setIndicatorDirection(int i) {
        S s = this.a;
        ((n) s).p = i;
        n nVar = (n) s;
        boolean z = true;
        if (i != 1 && ((getLayoutDirection() != 1 || ((n) this.a).p != 2) && (getLayoutDirection() != 0 || i != 3))) {
            z = false;
        }
        nVar.q = z;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int i) {
        super.setTrackCornerRadius(i);
        ((n) this.a).h();
        invalidate();
    }

    public void setTrackInnerCornerRadius(int i) {
        S s = this.a;
        if (((n) s).t != i) {
            ((n) s).t = Math.round(Math.min(i, ((n) s).a / 2.0f));
            S s2 = this.a;
            ((n) s2).v = false;
            ((n) s2).w = true;
            ((n) s2).h();
            invalidate();
        }
    }

    public void setTrackInnerCornerRadiusFraction(float f) {
        S s = this.a;
        if (((n) s).u != f) {
            ((n) s).u = Math.min(f, 0.5f);
            S s2 = this.a;
            ((n) s2).v = true;
            ((n) s2).w = true;
            ((n) s2).h();
            invalidate();
        }
    }

    public void setTrackStopIndicatorPadding(Integer num) {
        if (Objects.equals(((n) this.a).s, num)) {
            return;
        }
        ((n) this.a).s = num;
        invalidate();
    }

    public void setTrackStopIndicatorSize(int i) {
        S s = this.a;
        if (((n) s).r != i) {
            ((n) s).r = Math.min(i, ((n) s).a);
            ((n) this.a).h();
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public n i(Context context, AttributeSet attributeSet) {
        return new n(context, attributeSet);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, q);
        v();
        this.k = true;
    }
}
