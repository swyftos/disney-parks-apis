package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.R$styleable;

/* JADX INFO: renamed from: androidx.appcompat.widget.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatImageHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0790q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageView f7117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private W f7118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private W f7119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private W f7120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7121e = 0;

    public C0790q(ImageView imageView) {
        this.f7117a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f7120d == null) {
            this.f7120d = new W();
        }
        W w4 = this.f7120d;
        w4.a();
        ColorStateList colorStateListA = androidx.core.widget.e.a(this.f7117a);
        if (colorStateListA != null) {
            w4.f6986d = true;
            w4.f6983a = colorStateListA;
        }
        PorterDuff.Mode modeB = androidx.core.widget.e.b(this.f7117a);
        if (modeB != null) {
            w4.f6985c = true;
            w4.f6984b = modeB;
        }
        if (!w4.f6986d && !w4.f6985c) {
            return false;
        }
        C0784k.i(drawable, w4, this.f7117a.getDrawableState());
        return true;
    }

    private boolean l() {
        return this.f7118b != null;
    }

    void b() {
        if (this.f7117a.getDrawable() != null) {
            this.f7117a.getDrawable().setLevel(this.f7121e);
        }
    }

    void c() {
        Drawable drawable = this.f7117a.getDrawable();
        if (drawable != null) {
            G.b(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            W w4 = this.f7119c;
            if (w4 != null) {
                C0784k.i(drawable, w4, this.f7117a.getDrawableState());
                return;
            }
            W w5 = this.f7118b;
            if (w5 != null) {
                C0784k.i(drawable, w5, this.f7117a.getDrawableState());
            }
        }
    }

    ColorStateList d() {
        W w4 = this.f7119c;
        if (w4 != null) {
            return w4.f6983a;
        }
        return null;
    }

    PorterDuff.Mode e() {
        W w4 = this.f7119c;
        if (w4 != null) {
            return w4.f6984b;
        }
        return null;
    }

    boolean f() {
        return !(this.f7117a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i5) {
        int iN;
        Y yV = Y.v(this.f7117a.getContext(), attributeSet, R$styleable.AppCompatImageView, i5, 0);
        ImageView imageView = this.f7117a;
        Ta.Q.i0(imageView, imageView.getContext(), R$styleable.AppCompatImageView, attributeSet, yV.r(), i5, 0);
        try {
            Drawable drawable = this.f7117a.getDrawable();
            if (drawable == null && (iN = yV.n(R$styleable.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = p021e.a.b(this.f7117a.getContext(), iN)) != null) {
                this.f7117a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                G.b(drawable);
            }
            if (yV.s(R$styleable.AppCompatImageView_tint)) {
                androidx.core.widget.e.c(this.f7117a, yV.c(R$styleable.AppCompatImageView_tint));
            }
            if (yV.s(R$styleable.AppCompatImageView_tintMode)) {
                androidx.core.widget.e.d(this.f7117a, G.e(yV.k(R$styleable.AppCompatImageView_tintMode, -1), null));
            }
        } finally {
            yV.w();
        }
    }

    void h(Drawable drawable) {
        this.f7121e = drawable.getLevel();
    }

    public void i(int i5) {
        if (i5 != 0) {
            Drawable drawableB = p021e.a.b(this.f7117a.getContext(), i5);
            if (drawableB != null) {
                G.b(drawableB);
            }
            this.f7117a.setImageDrawable(drawableB);
        } else {
            this.f7117a.setImageDrawable(null);
        }
        c();
    }

    void j(ColorStateList colorStateList) {
        if (this.f7119c == null) {
            this.f7119c = new W();
        }
        W w4 = this.f7119c;
        w4.f6983a = colorStateList;
        w4.f6986d = true;
        c();
    }

    void k(PorterDuff.Mode mode) {
        if (this.f7119c == null) {
            this.f7119c = new W();
        }
        W w4 = this.f7119c;
        w4.f6984b = mode;
        w4.f6985c = true;
        c();
    }
}
