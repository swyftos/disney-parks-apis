package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.core.view.q0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class m extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SeekBar f1864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f1865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorStateList f1866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f1867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1868h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1869i;

    m(SeekBar seekBar) {
        super(seekBar);
        this.f1866f = null;
        this.f1867g = null;
        this.f1868h = false;
        this.f1869i = false;
        this.f1864d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f1865e;
        if (drawable != null) {
            if (this.f1868h || this.f1869i) {
                Drawable drawableR = j4.a.r(drawable.mutate());
                this.f1865e = drawableR;
                if (this.f1868h) {
                    j4.a.o(drawableR, this.f1866f);
                }
                if (this.f1869i) {
                    j4.a.p(this.f1865e, this.f1867g);
                }
                if (this.f1865e.isStateful()) {
                    this.f1865e.setState(this.f1864d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.k
    void c(AttributeSet attributeSet, int i6) {
        super.c(attributeSet, i6);
        h0 h0VarV = h0.v(this.f1864d.getContext(), attributeSet, i.j.T, i6, 0);
        SeekBar seekBar = this.f1864d;
        q0.j0(seekBar, seekBar.getContext(), i.j.T, attributeSet, h0VarV.r(), i6, 0);
        Drawable drawableH = h0VarV.h(i.j.U);
        if (drawableH != null) {
            this.f1864d.setThumb(drawableH);
        }
        j(h0VarV.g(i.j.V));
        if (h0VarV.s(i.j.X)) {
            this.f1867g = s.e(h0VarV.k(i.j.X, -1), this.f1867g);
            this.f1869i = true;
        }
        if (h0VarV.s(i.j.W)) {
            this.f1866f = h0VarV.c(i.j.W);
            this.f1868h = true;
        }
        h0VarV.x();
        f();
    }

    void g(Canvas canvas) {
        if (this.f1865e != null) {
            int max = this.f1864d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f1865e.getIntrinsicWidth();
                int intrinsicHeight = this.f1865e.getIntrinsicHeight();
                int i6 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i7 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f1865e.setBounds(-i6, -i7, i6, i7);
                float width = ((this.f1864d.getWidth() - this.f1864d.getPaddingLeft()) - this.f1864d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f1864d.getPaddingLeft(), this.f1864d.getHeight() / 2);
                for (int i8 = 0; i8 <= max; i8++) {
                    this.f1865e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f1865e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1864d.getDrawableState())) {
            this.f1864d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f1865e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f1865e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1865e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1864d);
            j4.a.m(drawable, this.f1864d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f1864d.getDrawableState());
            }
            f();
        }
        this.f1864d.invalidate();
    }
}
