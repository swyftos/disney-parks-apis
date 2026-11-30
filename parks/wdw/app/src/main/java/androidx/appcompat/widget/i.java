package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.view.r0;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageView f1768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f0 f1769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f0 f1770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f0 f1771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1772e = 0;

    public i(ImageView imageView) {
        this.f1768a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f1771d == null) {
            this.f1771d = new f0();
        }
        f0 f0Var = this.f1771d;
        f0Var.a();
        ColorStateList colorStateListA = androidx.core.widget.e.a(this.f1768a);
        if (colorStateListA != null) {
            f0Var.f1761d = true;
            f0Var.f1758a = colorStateListA;
        }
        PorterDuff.Mode modeB = androidx.core.widget.e.b(this.f1768a);
        if (modeB != null) {
            f0Var.f1760c = true;
            f0Var.f1759b = modeB;
        }
        if (!f0Var.f1761d && !f0Var.f1760c) {
            return false;
        }
        e.i(drawable, f0Var, this.f1768a.getDrawableState());
        return true;
    }

    private boolean l() {
        return this.f1769b != null;
    }

    void b() {
        if (this.f1768a.getDrawable() != null) {
            this.f1768a.getDrawable().setLevel(this.f1772e);
        }
    }

    void c() {
        Drawable drawable = this.f1768a.getDrawable();
        if (drawable != null) {
            s.b(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            f0 f0Var = this.f1770c;
            if (f0Var != null) {
                e.i(drawable, f0Var, this.f1768a.getDrawableState());
                return;
            }
            f0 f0Var2 = this.f1769b;
            if (f0Var2 != null) {
                e.i(drawable, f0Var2, this.f1768a.getDrawableState());
            }
        }
    }

    ColorStateList d() {
        f0 f0Var = this.f1770c;
        if (f0Var != null) {
            return f0Var.f1758a;
        }
        return null;
    }

    PorterDuff.Mode e() {
        f0 f0Var = this.f1770c;
        if (f0Var != null) {
            return f0Var.f1759b;
        }
        return null;
    }

    boolean f() {
        return !(this.f1768a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i6) {
        int iN;
        h0 h0VarV = h0.v(this.f1768a.getContext(), attributeSet, i.j.AppCompatImageView, i6, 0);
        ImageView imageView = this.f1768a;
        r0.l0(imageView, imageView.getContext(), i.j.AppCompatImageView, attributeSet, h0VarV.r(), i6, 0);
        try {
            Drawable drawable = this.f1768a.getDrawable();
            if (drawable == null && (iN = h0VarV.n(i.j.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = j.a.b(this.f1768a.getContext(), iN)) != null) {
                this.f1768a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                s.b(drawable);
            }
            if (h0VarV.s(i.j.AppCompatImageView_tint)) {
                androidx.core.widget.e.c(this.f1768a, h0VarV.c(i.j.AppCompatImageView_tint));
            }
            if (h0VarV.s(i.j.AppCompatImageView_tintMode)) {
                androidx.core.widget.e.d(this.f1768a, s.e(h0VarV.k(i.j.AppCompatImageView_tintMode, -1), null));
            }
        } finally {
            h0VarV.x();
        }
    }

    void h(Drawable drawable) {
        this.f1772e = drawable.getLevel();
    }

    public void i(int i6) {
        if (i6 != 0) {
            Drawable drawableB = j.a.b(this.f1768a.getContext(), i6);
            if (drawableB != null) {
                s.b(drawableB);
            }
            this.f1768a.setImageDrawable(drawableB);
        } else {
            this.f1768a.setImageDrawable(null);
        }
        c();
    }

    void j(ColorStateList colorStateList) {
        if (this.f1770c == null) {
            this.f1770c = new f0();
        }
        f0 f0Var = this.f1770c;
        f0Var.f1758a = colorStateList;
        f0Var.f1761d = true;
        c();
    }

    void k(PorterDuff.Mode mode) {
        if (this.f1770c == null) {
            this.f1770c = new f0();
        }
        f0 f0Var = this.f1770c;
        f0Var.f1759b = mode;
        f0Var.f1760c = true;
        c();
    }
}
