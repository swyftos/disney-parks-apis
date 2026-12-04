package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.R$styleable;

/* JADX INFO: renamed from: androidx.appcompat.widget.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatBackgroundHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C0778e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f7061a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private W f7064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private W f7065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private W f7066f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7063c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0784k f7062b = C0784k.b();

    C0778e(View view) {
        this.f7061a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f7066f == null) {
            this.f7066f = new W();
        }
        W w4 = this.f7066f;
        w4.a();
        ColorStateList colorStateListP = Ta.Q.p(this.f7061a);
        if (colorStateListP != null) {
            w4.f6986d = true;
            w4.f6983a = colorStateListP;
        }
        PorterDuff.Mode modeQ = Ta.Q.q(this.f7061a);
        if (modeQ != null) {
            w4.f6985c = true;
            w4.f6984b = modeQ;
        }
        if (!w4.f6986d && !w4.f6985c) {
            return false;
        }
        C0784k.i(drawable, w4, this.f7061a.getDrawableState());
        return true;
    }

    private boolean k() {
        return this.f7064d != null;
    }

    void b() {
        Drawable background = this.f7061a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            W w4 = this.f7065e;
            if (w4 != null) {
                C0784k.i(background, w4, this.f7061a.getDrawableState());
                return;
            }
            W w5 = this.f7064d;
            if (w5 != null) {
                C0784k.i(background, w5, this.f7061a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        W w4 = this.f7065e;
        if (w4 != null) {
            return w4.f6983a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        W w4 = this.f7065e;
        if (w4 != null) {
            return w4.f6984b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i5) {
        Y yV = Y.v(this.f7061a.getContext(), attributeSet, R$styleable.ViewBackgroundHelper, i5, 0);
        View view = this.f7061a;
        Ta.Q.i0(view, view.getContext(), R$styleable.ViewBackgroundHelper, attributeSet, yV.r(), i5, 0);
        try {
            if (yV.s(R$styleable.ViewBackgroundHelper_android_background)) {
                this.f7063c = yV.n(R$styleable.ViewBackgroundHelper_android_background, -1);
                ColorStateList colorStateListF = this.f7062b.f(this.f7061a.getContext(), this.f7063c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            if (yV.s(R$styleable.ViewBackgroundHelper_backgroundTint)) {
                Ta.Q.p0(this.f7061a, yV.c(R$styleable.ViewBackgroundHelper_backgroundTint));
            }
            if (yV.s(R$styleable.ViewBackgroundHelper_backgroundTintMode)) {
                Ta.Q.q0(this.f7061a, G.e(yV.k(R$styleable.ViewBackgroundHelper_backgroundTintMode, -1), null));
            }
        } finally {
            yV.w();
        }
    }

    void f(Drawable drawable) {
        this.f7063c = -1;
        h(null);
        b();
    }

    void g(int i5) {
        this.f7063c = i5;
        C0784k c0784k = this.f7062b;
        h(c0784k != null ? c0784k.f(this.f7061a.getContext(), i5) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f7064d == null) {
                this.f7064d = new W();
            }
            W w4 = this.f7064d;
            w4.f6983a = colorStateList;
            w4.f6986d = true;
        } else {
            this.f7064d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f7065e == null) {
            this.f7065e = new W();
        }
        W w4 = this.f7065e;
        w4.f6983a = colorStateList;
        w4.f6986d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f7065e == null) {
            this.f7065e = new W();
        }
        W w4 = this.f7065e;
        w4.f6984b = mode;
        w4.f6985c = true;
        b();
    }
}
