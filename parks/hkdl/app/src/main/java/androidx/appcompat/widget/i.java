package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.view.q0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageView f1829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f0 f1830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f0 f1831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f0 f1832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1833e = 0;

    public i(ImageView imageView) {
        this.f1829a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f1832d == null) {
            this.f1832d = new f0();
        }
        f0 f0Var = this.f1832d;
        f0Var.a();
        ColorStateList colorStateListA = androidx.core.widget.e.a(this.f1829a);
        if (colorStateListA != null) {
            f0Var.f1822d = true;
            f0Var.f1819a = colorStateListA;
        }
        PorterDuff.Mode modeB = androidx.core.widget.e.b(this.f1829a);
        if (modeB != null) {
            f0Var.f1821c = true;
            f0Var.f1820b = modeB;
        }
        if (!f0Var.f1822d && !f0Var.f1821c) {
            return false;
        }
        e.i(drawable, f0Var, this.f1829a.getDrawableState());
        return true;
    }

    private boolean l() {
        return this.f1830b != null;
    }

    void b() {
        if (this.f1829a.getDrawable() != null) {
            this.f1829a.getDrawable().setLevel(this.f1833e);
        }
    }

    void c() {
        Drawable drawable = this.f1829a.getDrawable();
        if (drawable != null) {
            s.b(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            f0 f0Var = this.f1831c;
            if (f0Var != null) {
                e.i(drawable, f0Var, this.f1829a.getDrawableState());
                return;
            }
            f0 f0Var2 = this.f1830b;
            if (f0Var2 != null) {
                e.i(drawable, f0Var2, this.f1829a.getDrawableState());
            }
        }
    }

    ColorStateList d() {
        f0 f0Var = this.f1831c;
        if (f0Var != null) {
            return f0Var.f1819a;
        }
        return null;
    }

    PorterDuff.Mode e() {
        f0 f0Var = this.f1831c;
        if (f0Var != null) {
            return f0Var.f1820b;
        }
        return null;
    }

    boolean f() {
        return !(this.f1829a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i6) {
        int iN;
        h0 h0VarV = h0.v(this.f1829a.getContext(), attributeSet, i.j.P, i6, 0);
        ImageView imageView = this.f1829a;
        q0.j0(imageView, imageView.getContext(), i.j.P, attributeSet, h0VarV.r(), i6, 0);
        try {
            Drawable drawable = this.f1829a.getDrawable();
            if (drawable == null && (iN = h0VarV.n(i.j.Q, -1)) != -1 && (drawable = j.a.b(this.f1829a.getContext(), iN)) != null) {
                this.f1829a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                s.b(drawable);
            }
            if (h0VarV.s(i.j.R)) {
                androidx.core.widget.e.c(this.f1829a, h0VarV.c(i.j.R));
            }
            if (h0VarV.s(i.j.S)) {
                androidx.core.widget.e.d(this.f1829a, s.e(h0VarV.k(i.j.S, -1), null));
            }
        } finally {
            h0VarV.x();
        }
    }

    void h(Drawable drawable) {
        this.f1833e = drawable.getLevel();
    }

    public void i(int i6) {
        if (i6 != 0) {
            Drawable drawableB = j.a.b(this.f1829a.getContext(), i6);
            if (drawableB != null) {
                s.b(drawableB);
            }
            this.f1829a.setImageDrawable(drawableB);
        } else {
            this.f1829a.setImageDrawable(null);
        }
        c();
    }

    void j(ColorStateList colorStateList) {
        if (this.f1831c == null) {
            this.f1831c = new f0();
        }
        f0 f0Var = this.f1831c;
        f0Var.f1819a = colorStateList;
        f0Var.f1822d = true;
        c();
    }

    void k(PorterDuff.Mode mode) {
        if (this.f1831c == null) {
            this.f1831c = new f0();
        }
        f0 f0Var = this.f1831c;
        f0Var.f1820b = mode;
        f0Var.f1821c = true;
        c();
    }
}
