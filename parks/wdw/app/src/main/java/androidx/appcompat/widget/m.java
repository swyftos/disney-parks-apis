package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.core.view.r0;

/* JADX INFO: loaded from: classes.dex */
class m extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SeekBar f1803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f1804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorStateList f1805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f1806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1808i;

    m(SeekBar seekBar) {
        super(seekBar);
        this.f1805f = null;
        this.f1806g = null;
        this.f1807h = false;
        this.f1808i = false;
        this.f1803d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f1804e;
        if (drawable != null) {
            if (this.f1807h || this.f1808i) {
                Drawable drawableR = n4.a.r(drawable.mutate());
                this.f1804e = drawableR;
                if (this.f1807h) {
                    n4.a.o(drawableR, this.f1805f);
                }
                if (this.f1808i) {
                    n4.a.p(this.f1804e, this.f1806g);
                }
                if (this.f1804e.isStateful()) {
                    this.f1804e.setState(this.f1803d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.k
    void c(AttributeSet attributeSet, int i6) {
        super.c(attributeSet, i6);
        h0 h0VarV = h0.v(this.f1803d.getContext(), attributeSet, i.j.AppCompatSeekBar, i6, 0);
        SeekBar seekBar = this.f1803d;
        r0.l0(seekBar, seekBar.getContext(), i.j.AppCompatSeekBar, attributeSet, h0VarV.r(), i6, 0);
        Drawable drawableH = h0VarV.h(i.j.AppCompatSeekBar_android_thumb);
        if (drawableH != null) {
            this.f1803d.setThumb(drawableH);
        }
        j(h0VarV.g(i.j.AppCompatSeekBar_tickMark));
        if (h0VarV.s(i.j.AppCompatSeekBar_tickMarkTintMode)) {
            this.f1806g = s.e(h0VarV.k(i.j.AppCompatSeekBar_tickMarkTintMode, -1), this.f1806g);
            this.f1808i = true;
        }
        if (h0VarV.s(i.j.AppCompatSeekBar_tickMarkTint)) {
            this.f1805f = h0VarV.c(i.j.AppCompatSeekBar_tickMarkTint);
            this.f1807h = true;
        }
        h0VarV.x();
        f();
    }

    void g(Canvas canvas) {
        if (this.f1804e != null) {
            int max = this.f1803d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f1804e.getIntrinsicWidth();
                int intrinsicHeight = this.f1804e.getIntrinsicHeight();
                int i6 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i7 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f1804e.setBounds(-i6, -i7, i6, i7);
                float width = ((this.f1803d.getWidth() - this.f1803d.getPaddingLeft()) - this.f1803d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f1803d.getPaddingLeft(), this.f1803d.getHeight() / 2);
                for (int i8 = 0; i8 <= max; i8++) {
                    this.f1804e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f1804e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1803d.getDrawableState())) {
            this.f1803d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f1804e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f1804e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1804e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1803d);
            n4.a.m(drawable, this.f1803d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f1803d.getDrawableState());
            }
            f();
        }
        this.f1803d.invalidate();
    }
}
