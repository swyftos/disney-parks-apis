package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.R$styleable;

/* JADX INFO: renamed from: androidx.appcompat.widget.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatBackgroundHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class C2251e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f16413a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private W f16416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private W f16417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private W f16418f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16415c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2257k f16414b = C2257k.b();

    C2251e(View view) {
        this.f16413a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f16418f == null) {
            this.f16418f = new W();
        }
        W w10 = this.f16418f;
        w10.a();
        ColorStateList colorStateListP = p159m0.Q.p(this.f16413a);
        if (colorStateListP != null) {
            w10.f16338d = true;
            w10.f16335a = colorStateListP;
        }
        PorterDuff.Mode modeQ = p159m0.Q.q(this.f16413a);
        if (modeQ != null) {
            w10.f16337c = true;
            w10.f16336b = modeQ;
        }
        if (!w10.f16338d && !w10.f16337c) {
            return false;
        }
        C2257k.i(drawable, w10, this.f16413a.getDrawableState());
        return true;
    }

    private boolean k() {
        return this.f16416d != null;
    }

    void b() {
        Drawable background = this.f16413a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            W w10 = this.f16417e;
            if (w10 != null) {
                C2257k.i(background, w10, this.f16413a.getDrawableState());
                return;
            }
            W w11 = this.f16416d;
            if (w11 != null) {
                C2257k.i(background, w11, this.f16413a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        W w10 = this.f16417e;
        if (w10 != null) {
            return w10.f16335a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        W w10 = this.f16417e;
        if (w10 != null) {
            return w10.f16336b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i10) {
        Y yV = Y.v(this.f16413a.getContext(), attributeSet, R$styleable.ViewBackgroundHelper, i10, 0);
        View view = this.f16413a;
        p159m0.Q.i0(view, view.getContext(), R$styleable.ViewBackgroundHelper, attributeSet, yV.r(), i10, 0);
        try {
            if (yV.s(R$styleable.ViewBackgroundHelper_android_background)) {
                this.f16415c = yV.n(R$styleable.ViewBackgroundHelper_android_background, -1);
                ColorStateList colorStateListF = this.f16414b.f(this.f16413a.getContext(), this.f16415c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            if (yV.s(R$styleable.ViewBackgroundHelper_backgroundTint)) {
                p159m0.Q.p0(this.f16413a, yV.c(R$styleable.ViewBackgroundHelper_backgroundTint));
            }
            if (yV.s(R$styleable.ViewBackgroundHelper_backgroundTintMode)) {
                p159m0.Q.q0(this.f16413a, G.e(yV.k(R$styleable.ViewBackgroundHelper_backgroundTintMode, -1), null));
            }
        } finally {
            yV.w();
        }
    }

    void f(Drawable drawable) {
        this.f16415c = -1;
        h(null);
        b();
    }

    void g(int i10) {
        this.f16415c = i10;
        C2257k c2257k = this.f16414b;
        h(c2257k != null ? c2257k.f(this.f16413a.getContext(), i10) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f16416d == null) {
                this.f16416d = new W();
            }
            W w10 = this.f16416d;
            w10.f16335a = colorStateList;
            w10.f16338d = true;
        } else {
            this.f16416d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f16417e == null) {
            this.f16417e = new W();
        }
        W w10 = this.f16417e;
        w10.f16335a = colorStateList;
        w10.f16338d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f16417e == null) {
            this.f16417e = new W();
        }
        W w10 = this.f16417e;
        w10.f16336b = mode;
        w10.f16337c = true;
        b();
    }
}
