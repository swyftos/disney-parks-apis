package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.core.view.r0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class m extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SeekBar f1806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f1807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorStateList f1808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f1809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1811i;

    m(SeekBar seekBar) {
        super(seekBar);
        this.f1808f = null;
        this.f1809g = null;
        this.f1810h = false;
        this.f1811i = false;
        this.f1806d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f1807e;
        if (drawable != null) {
            if (this.f1810h || this.f1811i) {
                Drawable drawableR = n4.a.r(drawable.mutate());
                this.f1807e = drawableR;
                if (this.f1810h) {
                    n4.a.o(drawableR, this.f1808f);
                }
                if (this.f1811i) {
                    n4.a.p(this.f1807e, this.f1809g);
                }
                if (this.f1807e.isStateful()) {
                    this.f1807e.setState(this.f1806d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.k
    void c(AttributeSet attributeSet, int i6) {
        super.c(attributeSet, i6);
        h0 h0VarV = h0.v(this.f1806d.getContext(), attributeSet, i.j.T, i6, 0);
        SeekBar seekBar = this.f1806d;
        r0.l0(seekBar, seekBar.getContext(), i.j.T, attributeSet, h0VarV.r(), i6, 0);
        Drawable drawableH = h0VarV.h(i.j.U);
        if (drawableH != null) {
            this.f1806d.setThumb(drawableH);
        }
        j(h0VarV.g(i.j.V));
        if (h0VarV.s(i.j.X)) {
            this.f1809g = s.e(h0VarV.k(i.j.X, -1), this.f1809g);
            this.f1811i = true;
        }
        if (h0VarV.s(i.j.W)) {
            this.f1808f = h0VarV.c(i.j.W);
            this.f1810h = true;
        }
        h0VarV.x();
        f();
    }

    void g(Canvas canvas) {
        if (this.f1807e != null) {
            int max = this.f1806d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f1807e.getIntrinsicWidth();
                int intrinsicHeight = this.f1807e.getIntrinsicHeight();
                int i6 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i7 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f1807e.setBounds(-i6, -i7, i6, i7);
                float width = ((this.f1806d.getWidth() - this.f1806d.getPaddingLeft()) - this.f1806d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f1806d.getPaddingLeft(), this.f1806d.getHeight() / 2);
                for (int i8 = 0; i8 <= max; i8++) {
                    this.f1807e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f1807e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1806d.getDrawableState())) {
            this.f1806d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f1807e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f1807e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1807e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1806d);
            n4.a.m(drawable, this.f1806d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f1806d.getDrawableState());
            }
            f();
        }
        this.f1806d.invalidate();
    }
}
