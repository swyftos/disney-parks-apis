package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.q0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f1757a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f0 f1760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f0 f1761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f0 f1762f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1759c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f1758b = e.b();

    b(View view) {
        this.f1757a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f1762f == null) {
            this.f1762f = new f0();
        }
        f0 f0Var = this.f1762f;
        f0Var.a();
        ColorStateList colorStateListQ = q0.q(this.f1757a);
        if (colorStateListQ != null) {
            f0Var.f1822d = true;
            f0Var.f1819a = colorStateListQ;
        }
        PorterDuff.Mode modeR = q0.r(this.f1757a);
        if (modeR != null) {
            f0Var.f1821c = true;
            f0Var.f1820b = modeR;
        }
        if (!f0Var.f1822d && !f0Var.f1821c) {
            return false;
        }
        e.i(drawable, f0Var, this.f1757a.getDrawableState());
        return true;
    }

    private boolean k() {
        return this.f1760d != null;
    }

    void b() {
        Drawable background = this.f1757a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            f0 f0Var = this.f1761e;
            if (f0Var != null) {
                e.i(background, f0Var, this.f1757a.getDrawableState());
                return;
            }
            f0 f0Var2 = this.f1760d;
            if (f0Var2 != null) {
                e.i(background, f0Var2, this.f1757a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        f0 f0Var = this.f1761e;
        if (f0Var != null) {
            return f0Var.f1819a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        f0 f0Var = this.f1761e;
        if (f0Var != null) {
            return f0Var.f1820b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i6) {
        h0 h0VarV = h0.v(this.f1757a.getContext(), attributeSet, i.j.Q3, i6, 0);
        View view = this.f1757a;
        q0.j0(view, view.getContext(), i.j.Q3, attributeSet, h0VarV.r(), i6, 0);
        try {
            if (h0VarV.s(i.j.R3)) {
                this.f1759c = h0VarV.n(i.j.R3, -1);
                ColorStateList colorStateListF = this.f1758b.f(this.f1757a.getContext(), this.f1759c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            if (h0VarV.s(i.j.S3)) {
                q0.q0(this.f1757a, h0VarV.c(i.j.S3));
            }
            if (h0VarV.s(i.j.T3)) {
                q0.r0(this.f1757a, s.e(h0VarV.k(i.j.T3, -1), null));
            }
        } finally {
            h0VarV.x();
        }
    }

    void f(Drawable drawable) {
        this.f1759c = -1;
        h(null);
        b();
    }

    void g(int i6) {
        this.f1759c = i6;
        e eVar = this.f1758b;
        h(eVar != null ? eVar.f(this.f1757a.getContext(), i6) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1760d == null) {
                this.f1760d = new f0();
            }
            f0 f0Var = this.f1760d;
            f0Var.f1819a = colorStateList;
            f0Var.f1822d = true;
        } else {
            this.f1760d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f1761e == null) {
            this.f1761e = new f0();
        }
        f0 f0Var = this.f1761e;
        f0Var.f1819a = colorStateList;
        f0Var.f1822d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f1761e == null) {
            this.f1761e = new f0();
        }
        f0 f0Var = this.f1761e;
        f0Var.f1820b = mode;
        f0Var.f1821c = true;
        b();
    }
}
