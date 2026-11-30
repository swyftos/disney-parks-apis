package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.r0;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f1696a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f0 f1699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f0 f1700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f0 f1701f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1698c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f1697b = e.b();

    b(View view) {
        this.f1696a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f1701f == null) {
            this.f1701f = new f0();
        }
        f0 f0Var = this.f1701f;
        f0Var.a();
        ColorStateList colorStateListR = r0.r(this.f1696a);
        if (colorStateListR != null) {
            f0Var.f1761d = true;
            f0Var.f1758a = colorStateListR;
        }
        PorterDuff.Mode modeS = r0.s(this.f1696a);
        if (modeS != null) {
            f0Var.f1760c = true;
            f0Var.f1759b = modeS;
        }
        if (!f0Var.f1761d && !f0Var.f1760c) {
            return false;
        }
        e.i(drawable, f0Var, this.f1696a.getDrawableState());
        return true;
    }

    private boolean k() {
        return this.f1699d != null;
    }

    void b() {
        Drawable background = this.f1696a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            f0 f0Var = this.f1700e;
            if (f0Var != null) {
                e.i(background, f0Var, this.f1696a.getDrawableState());
                return;
            }
            f0 f0Var2 = this.f1699d;
            if (f0Var2 != null) {
                e.i(background, f0Var2, this.f1696a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        f0 f0Var = this.f1700e;
        if (f0Var != null) {
            return f0Var.f1758a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        f0 f0Var = this.f1700e;
        if (f0Var != null) {
            return f0Var.f1759b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i6) {
        h0 h0VarV = h0.v(this.f1696a.getContext(), attributeSet, i.j.ViewBackgroundHelper, i6, 0);
        View view = this.f1696a;
        r0.l0(view, view.getContext(), i.j.ViewBackgroundHelper, attributeSet, h0VarV.r(), i6, 0);
        try {
            if (h0VarV.s(i.j.ViewBackgroundHelper_android_background)) {
                this.f1698c = h0VarV.n(i.j.ViewBackgroundHelper_android_background, -1);
                ColorStateList colorStateListF = this.f1697b.f(this.f1696a.getContext(), this.f1698c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            if (h0VarV.s(i.j.ViewBackgroundHelper_backgroundTint)) {
                r0.s0(this.f1696a, h0VarV.c(i.j.ViewBackgroundHelper_backgroundTint));
            }
            if (h0VarV.s(i.j.ViewBackgroundHelper_backgroundTintMode)) {
                r0.t0(this.f1696a, s.e(h0VarV.k(i.j.ViewBackgroundHelper_backgroundTintMode, -1), null));
            }
        } finally {
            h0VarV.x();
        }
    }

    void f(Drawable drawable) {
        this.f1698c = -1;
        h(null);
        b();
    }

    void g(int i6) {
        this.f1698c = i6;
        e eVar = this.f1697b;
        h(eVar != null ? eVar.f(this.f1696a.getContext(), i6) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1699d == null) {
                this.f1699d = new f0();
            }
            f0 f0Var = this.f1699d;
            f0Var.f1758a = colorStateList;
            f0Var.f1761d = true;
        } else {
            this.f1699d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f1700e == null) {
            this.f1700e = new f0();
        }
        f0 f0Var = this.f1700e;
        f0Var.f1758a = colorStateList;
        f0Var.f1761d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f1700e == null) {
            this.f1700e = new f0();
        }
        f0 f0Var = this.f1700e;
        f0Var.f1759b = mode;
        f0Var.f1760c = true;
        b();
    }
}
