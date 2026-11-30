package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.r0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f1699a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f0 f1702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f0 f1703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f0 f1704f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1701c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f1700b = e.b();

    b(View view) {
        this.f1699a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f1704f == null) {
            this.f1704f = new f0();
        }
        f0 f0Var = this.f1704f;
        f0Var.a();
        ColorStateList colorStateListR = r0.r(this.f1699a);
        if (colorStateListR != null) {
            f0Var.f1764d = true;
            f0Var.f1761a = colorStateListR;
        }
        PorterDuff.Mode modeS = r0.s(this.f1699a);
        if (modeS != null) {
            f0Var.f1763c = true;
            f0Var.f1762b = modeS;
        }
        if (!f0Var.f1764d && !f0Var.f1763c) {
            return false;
        }
        e.i(drawable, f0Var, this.f1699a.getDrawableState());
        return true;
    }

    private boolean k() {
        return this.f1702d != null;
    }

    void b() {
        Drawable background = this.f1699a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            f0 f0Var = this.f1703e;
            if (f0Var != null) {
                e.i(background, f0Var, this.f1699a.getDrawableState());
                return;
            }
            f0 f0Var2 = this.f1702d;
            if (f0Var2 != null) {
                e.i(background, f0Var2, this.f1699a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        f0 f0Var = this.f1703e;
        if (f0Var != null) {
            return f0Var.f1761a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        f0 f0Var = this.f1703e;
        if (f0Var != null) {
            return f0Var.f1762b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i6) {
        h0 h0VarV = h0.v(this.f1699a.getContext(), attributeSet, i.j.Q3, i6, 0);
        View view = this.f1699a;
        r0.l0(view, view.getContext(), i.j.Q3, attributeSet, h0VarV.r(), i6, 0);
        try {
            if (h0VarV.s(i.j.R3)) {
                this.f1701c = h0VarV.n(i.j.R3, -1);
                ColorStateList colorStateListF = this.f1700b.f(this.f1699a.getContext(), this.f1701c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            if (h0VarV.s(i.j.S3)) {
                r0.s0(this.f1699a, h0VarV.c(i.j.S3));
            }
            if (h0VarV.s(i.j.T3)) {
                r0.t0(this.f1699a, s.e(h0VarV.k(i.j.T3, -1), null));
            }
        } finally {
            h0VarV.x();
        }
    }

    void f(Drawable drawable) {
        this.f1701c = -1;
        h(null);
        b();
    }

    void g(int i6) {
        this.f1701c = i6;
        e eVar = this.f1700b;
        h(eVar != null ? eVar.f(this.f1699a.getContext(), i6) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1702d == null) {
                this.f1702d = new f0();
            }
            f0 f0Var = this.f1702d;
            f0Var.f1761a = colorStateList;
            f0Var.f1764d = true;
        } else {
            this.f1702d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f1703e == null) {
            this.f1703e = new f0();
        }
        f0 f0Var = this.f1703e;
        f0Var.f1761a = colorStateList;
        f0Var.f1764d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f1703e == null) {
            this.f1703e = new f0();
        }
        f0 f0Var = this.f1703e;
        f0Var.f1762b = mode;
        f0Var.f1763c = true;
        b();
    }
}
