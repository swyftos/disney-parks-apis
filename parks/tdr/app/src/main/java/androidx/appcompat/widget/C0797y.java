package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.appcompat.R$styleable;

/* JADX INFO: renamed from: androidx.appcompat.widget.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatSeekBarHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C0797y extends C0792t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SeekBar f7137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f7138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorStateList f7139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f7140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f7141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f7142i;

    C0797y(SeekBar seekBar) {
        super(seekBar);
        this.f7139f = null;
        this.f7140g = null;
        this.f7141h = false;
        this.f7142i = false;
        this.f7137d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f7138e;
        if (drawable != null) {
            if (this.f7141h || this.f7142i) {
                Drawable drawableL = p017d0.a.l(drawable.mutate());
                this.f7138e = drawableL;
                if (this.f7141h) {
                    p017d0.a.i(drawableL, this.f7139f);
                }
                if (this.f7142i) {
                    p017d0.a.j(this.f7138e, this.f7140g);
                }
                if (this.f7138e.isStateful()) {
                    this.f7138e.setState(this.f7137d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.C0792t
    void c(AttributeSet attributeSet, int i5) {
        super.c(attributeSet, i5);
        Y yV = Y.v(this.f7137d.getContext(), attributeSet, R$styleable.AppCompatSeekBar, i5, 0);
        SeekBar seekBar = this.f7137d;
        Ta.Q.i0(seekBar, seekBar.getContext(), R$styleable.AppCompatSeekBar, attributeSet, yV.r(), i5, 0);
        Drawable drawableH = yV.h(R$styleable.AppCompatSeekBar_android_thumb);
        if (drawableH != null) {
            this.f7137d.setThumb(drawableH);
        }
        j(yV.g(R$styleable.AppCompatSeekBar_tickMark));
        if (yV.s(R$styleable.AppCompatSeekBar_tickMarkTintMode)) {
            this.f7140g = G.e(yV.k(R$styleable.AppCompatSeekBar_tickMarkTintMode, -1), this.f7140g);
            this.f7142i = true;
        }
        if (yV.s(R$styleable.AppCompatSeekBar_tickMarkTint)) {
            this.f7139f = yV.c(R$styleable.AppCompatSeekBar_tickMarkTint);
            this.f7141h = true;
        }
        yV.w();
        f();
    }

    void g(Canvas canvas) {
        if (this.f7138e != null) {
            int max = this.f7137d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f7138e.getIntrinsicWidth();
                int intrinsicHeight = this.f7138e.getIntrinsicHeight();
                int i5 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i6 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f7138e.setBounds(-i5, -i6, i5, i6);
                float width = ((this.f7137d.getWidth() - this.f7137d.getPaddingLeft()) - this.f7137d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f7137d.getPaddingLeft(), this.f7137d.getHeight() / 2);
                for (int i7 = 0; i7 <= max; i7++) {
                    this.f7138e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f7138e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f7137d.getDrawableState())) {
            this.f7137d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f7138e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f7138e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f7138e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f7137d);
            p017d0.a.g(drawable, Ta.Q.y(this.f7137d));
            if (drawable.isStateful()) {
                drawable.setState(this.f7137d.getDrawableState());
            }
            f();
        }
        this.f7137d.invalidate();
    }
}
