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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class C2256j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompoundButton f16440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f16441b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f16442c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f16443d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16444e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f16445f;

    C2256j(CompoundButton compoundButton) {
        this.f16440a = compoundButton;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.c.a(this.f16440a);
        if (drawableA != null) {
            if (this.f16443d || this.f16444e) {
                Drawable drawableMutate = p028c0.a.l(drawableA).mutate();
                if (this.f16443d) {
                    p028c0.a.i(drawableMutate, this.f16441b);
                }
                if (this.f16444e) {
                    p028c0.a.j(drawableMutate, this.f16442c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f16440a.getDrawableState());
                }
                this.f16440a.setButtonDrawable(drawableMutate);
            }
        }
    }

    ColorStateList c() {
        return this.f16441b;
    }

    PorterDuff.Mode d() {
        return this.f16442c;
    }

    void e(AttributeSet attributeSet, int i10) {
        int iN;
        int iN2;
        Y yV = Y.v(this.f16440a.getContext(), attributeSet, R$styleable.CompoundButton, i10, 0);
        CompoundButton compoundButton = this.f16440a;
        p159m0.Q.i0(compoundButton, compoundButton.getContext(), R$styleable.CompoundButton, attributeSet, yV.r(), i10, 0);
        try {
            if (yV.s(R$styleable.CompoundButton_buttonCompat) && (iN2 = yV.n(R$styleable.CompoundButton_buttonCompat, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f16440a;
                    compoundButton2.setButtonDrawable(p053e.a.b(compoundButton2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    if (yV.s(R$styleable.CompoundButton_android_button)) {
                        CompoundButton compoundButton3 = this.f16440a;
                        compoundButton3.setButtonDrawable(p053e.a.b(compoundButton3.getContext(), iN));
                    }
                }
            } else if (yV.s(R$styleable.CompoundButton_android_button) && (iN = yV.n(R$styleable.CompoundButton_android_button, 0)) != 0) {
                CompoundButton compoundButton4 = this.f16440a;
                compoundButton4.setButtonDrawable(p053e.a.b(compoundButton4.getContext(), iN));
            }
            if (yV.s(R$styleable.CompoundButton_buttonTint)) {
                androidx.core.widget.c.c(this.f16440a, yV.c(R$styleable.CompoundButton_buttonTint));
            }
            if (yV.s(R$styleable.CompoundButton_buttonTintMode)) {
                androidx.core.widget.c.d(this.f16440a, G.e(yV.k(R$styleable.CompoundButton_buttonTintMode, -1), null));
            }
        } finally {
            yV.w();
        }
    }

    void f() {
        if (this.f16445f) {
            this.f16445f = false;
        } else {
            this.f16445f = true;
            a();
        }
    }

    void g(ColorStateList colorStateList) {
        this.f16441b = colorStateList;
        this.f16443d = true;
        a();
    }

    void h(PorterDuff.Mode mode) {
        this.f16442c = mode;
        this.f16444e = true;
        a();
    }

    int b(int i10) {
        return i10;
    }
}
