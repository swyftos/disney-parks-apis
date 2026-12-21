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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class C2270y extends C2265t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SeekBar f16489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f16490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorStateList f16491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f16492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f16493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f16494i;

    C2270y(SeekBar seekBar) {
        super(seekBar);
        this.f16491f = null;
        this.f16492g = null;
        this.f16493h = false;
        this.f16494i = false;
        this.f16489d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f16490e;
        if (drawable != null) {
            if (this.f16493h || this.f16494i) {
                Drawable drawableL = p028c0.a.l(drawable.mutate());
                this.f16490e = drawableL;
                if (this.f16493h) {
                    p028c0.a.i(drawableL, this.f16491f);
                }
                if (this.f16494i) {
                    p028c0.a.j(this.f16490e, this.f16492g);
                }
                if (this.f16490e.isStateful()) {
                    this.f16490e.setState(this.f16489d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.C2265t
    void c(AttributeSet attributeSet, int i10) {
        super.c(attributeSet, i10);
        Y yV = Y.v(this.f16489d.getContext(), attributeSet, R$styleable.AppCompatSeekBar, i10, 0);
        SeekBar seekBar = this.f16489d;
        p159m0.Q.i0(seekBar, seekBar.getContext(), R$styleable.AppCompatSeekBar, attributeSet, yV.r(), i10, 0);
        Drawable drawableH = yV.h(R$styleable.AppCompatSeekBar_android_thumb);
        if (drawableH != null) {
            this.f16489d.setThumb(drawableH);
        }
        j(yV.g(R$styleable.AppCompatSeekBar_tickMark));
        if (yV.s(R$styleable.AppCompatSeekBar_tickMarkTintMode)) {
            this.f16492g = G.e(yV.k(R$styleable.AppCompatSeekBar_tickMarkTintMode, -1), this.f16492g);
            this.f16494i = true;
        }
        if (yV.s(R$styleable.AppCompatSeekBar_tickMarkTint)) {
            this.f16491f = yV.c(R$styleable.AppCompatSeekBar_tickMarkTint);
            this.f16493h = true;
        }
        yV.w();
        f();
    }

    void g(Canvas canvas) {
        if (this.f16490e != null) {
            int max = this.f16489d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f16490e.getIntrinsicWidth();
                int intrinsicHeight = this.f16490e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f16490e.setBounds(-i10, -i11, i10, i11);
                float width = ((this.f16489d.getWidth() - this.f16489d.getPaddingLeft()) - this.f16489d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f16489d.getPaddingLeft(), this.f16489d.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f16490e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f16490e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f16489d.getDrawableState())) {
            this.f16489d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f16490e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f16490e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f16490e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f16489d);
            p028c0.a.g(drawable, p159m0.Q.y(this.f16489d));
            if (drawable.isStateful()) {
                drawable.setState(this.f16489d.getDrawableState());
            }
            f();
        }
        this.f16489d.invalidate();
    }
}
