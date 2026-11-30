package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes30.dex */
public class CircularProgressIndicator extends BaseProgressIndicator<e> {
    public static final int q = qa0.l.Widget_MaterialComponents_CircularProgressIndicator;

    public CircularProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, qa0.c.circularProgressIndicatorStyle);
    }

    private void v() {
        b bVar = new b((e) this.a);
        setIndeterminateDrawable(j.v(getContext(), (e) this.a, bVar));
        setProgressDrawable(f.A(getContext(), (e) this.a, bVar));
    }

    public int getIndeterminateAnimationType() {
        return ((e) this.a).o;
    }

    public int getIndicatorDirection() {
        return ((e) this.a).r;
    }

    public int getIndicatorInset() {
        return ((e) this.a).q;
    }

    public int getIndicatorSize() {
        return ((e) this.a).p;
    }

    public void setIndeterminateAnimationType(int i) {
        if (((e) this.a).o == i) {
            return;
        }
        if (t() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        S s = this.a;
        ((e) s).o = i;
        ((e) s).h();
        getIndeterminateDrawable().A(i == 1 ? new d(getContext(), (e) this.a) : new c((e) this.a));
        p();
        invalidate();
    }

    public void setIndicatorDirection(int i) {
        ((e) this.a).r = i;
        invalidate();
    }

    public void setIndicatorInset(int i) {
        S s = this.a;
        if (((e) s).q != i) {
            ((e) s).q = i;
            invalidate();
        }
    }

    public void setIndicatorSize(int i) {
        int iMax = Math.max(i, getTrackThickness() * 2);
        S s = this.a;
        if (((e) s).p != iMax) {
            ((e) s).p = iMax;
            ((e) s).h();
            requestLayout();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackThickness(int i) {
        super.setTrackThickness(i);
        ((e) this.a).h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public e i(Context context, AttributeSet attributeSet) {
        return new e(context, attributeSet);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, q);
        v();
        this.k = true;
    }
}
