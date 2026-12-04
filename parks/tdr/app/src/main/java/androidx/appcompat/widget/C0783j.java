package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.R$styleable;

/* JADX INFO: renamed from: androidx.appcompat.widget.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatCompoundButtonHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C0783j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompoundButton f7088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f7089b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f7090c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7091d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7092e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7093f;

    C0783j(CompoundButton compoundButton) {
        this.f7088a = compoundButton;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.c.a(this.f7088a);
        if (drawableA != null) {
            if (this.f7091d || this.f7092e) {
                Drawable drawableMutate = p017d0.a.l(drawableA).mutate();
                if (this.f7091d) {
                    p017d0.a.i(drawableMutate, this.f7089b);
                }
                if (this.f7092e) {
                    p017d0.a.j(drawableMutate, this.f7090c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f7088a.getDrawableState());
                }
                this.f7088a.setButtonDrawable(drawableMutate);
            }
        }
    }

    ColorStateList c() {
        return this.f7089b;
    }

    PorterDuff.Mode d() {
        return this.f7090c;
    }

    void e(AttributeSet attributeSet, int i5) {
        int iN;
        int iN2;
        Y yV = Y.v(this.f7088a.getContext(), attributeSet, R$styleable.CompoundButton, i5, 0);
        CompoundButton compoundButton = this.f7088a;
        Ta.Q.i0(compoundButton, compoundButton.getContext(), R$styleable.CompoundButton, attributeSet, yV.r(), i5, 0);
        try {
            if (yV.s(R$styleable.CompoundButton_buttonCompat) && (iN2 = yV.n(R$styleable.CompoundButton_buttonCompat, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f7088a;
                    compoundButton2.setButtonDrawable(p021e.a.b(compoundButton2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    if (yV.s(R$styleable.CompoundButton_android_button)) {
                        CompoundButton compoundButton3 = this.f7088a;
                        compoundButton3.setButtonDrawable(p021e.a.b(compoundButton3.getContext(), iN));
                    }
                }
            } else if (yV.s(R$styleable.CompoundButton_android_button) && (iN = yV.n(R$styleable.CompoundButton_android_button, 0)) != 0) {
                CompoundButton compoundButton4 = this.f7088a;
                compoundButton4.setButtonDrawable(p021e.a.b(compoundButton4.getContext(), iN));
            }
            if (yV.s(R$styleable.CompoundButton_buttonTint)) {
                androidx.core.widget.c.c(this.f7088a, yV.c(R$styleable.CompoundButton_buttonTint));
            }
            if (yV.s(R$styleable.CompoundButton_buttonTintMode)) {
                androidx.core.widget.c.d(this.f7088a, G.e(yV.k(R$styleable.CompoundButton_buttonTintMode, -1), null));
            }
        } finally {
            yV.w();
        }
    }

    void f() {
        if (this.f7093f) {
            this.f7093f = false;
        } else {
            this.f7093f = true;
            a();
        }
    }

    void g(ColorStateList colorStateList) {
        this.f7089b = colorStateList;
        this.f7091d = true;
        a();
    }

    void h(PorterDuff.Mode mode) {
        this.f7090c = mode;
        this.f7092e = true;
        a();
    }

    int b(int i5) {
        return i5;
    }
}
