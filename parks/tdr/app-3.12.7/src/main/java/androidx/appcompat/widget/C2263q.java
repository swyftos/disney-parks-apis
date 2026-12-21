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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C2263q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageView f16469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private W f16470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private W f16471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private W f16472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16473e = 0;

    public C2263q(ImageView imageView) {
        this.f16469a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f16472d == null) {
            this.f16472d = new W();
        }
        W w10 = this.f16472d;
        w10.a();
        ColorStateList colorStateListA = androidx.core.widget.e.a(this.f16469a);
        if (colorStateListA != null) {
            w10.f16338d = true;
            w10.f16335a = colorStateListA;
        }
        PorterDuff.Mode modeB = androidx.core.widget.e.b(this.f16469a);
        if (modeB != null) {
            w10.f16337c = true;
            w10.f16336b = modeB;
        }
        if (!w10.f16338d && !w10.f16337c) {
            return false;
        }
        C2257k.i(drawable, w10, this.f16469a.getDrawableState());
        return true;
    }

    private boolean l() {
        return this.f16470b != null;
    }

    void b() {
        if (this.f16469a.getDrawable() != null) {
            this.f16469a.getDrawable().setLevel(this.f16473e);
        }
    }

    void c() {
        Drawable drawable = this.f16469a.getDrawable();
        if (drawable != null) {
            G.b(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            W w10 = this.f16471c;
            if (w10 != null) {
                C2257k.i(drawable, w10, this.f16469a.getDrawableState());
                return;
            }
            W w11 = this.f16470b;
            if (w11 != null) {
                C2257k.i(drawable, w11, this.f16469a.getDrawableState());
            }
        }
    }

    ColorStateList d() {
        W w10 = this.f16471c;
        if (w10 != null) {
            return w10.f16335a;
        }
        return null;
    }

    PorterDuff.Mode e() {
        W w10 = this.f16471c;
        if (w10 != null) {
            return w10.f16336b;
        }
        return null;
    }

    boolean f() {
        return !(this.f16469a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i10) {
        int iN;
        Y yV = Y.v(this.f16469a.getContext(), attributeSet, R$styleable.AppCompatImageView, i10, 0);
        ImageView imageView = this.f16469a;
        p159m0.Q.i0(imageView, imageView.getContext(), R$styleable.AppCompatImageView, attributeSet, yV.r(), i10, 0);
        try {
            Drawable drawable = this.f16469a.getDrawable();
            if (drawable == null && (iN = yV.n(R$styleable.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = p053e.a.b(this.f16469a.getContext(), iN)) != null) {
                this.f16469a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                G.b(drawable);
            }
            if (yV.s(R$styleable.AppCompatImageView_tint)) {
                androidx.core.widget.e.c(this.f16469a, yV.c(R$styleable.AppCompatImageView_tint));
            }
            if (yV.s(R$styleable.AppCompatImageView_tintMode)) {
                androidx.core.widget.e.d(this.f16469a, G.e(yV.k(R$styleable.AppCompatImageView_tintMode, -1), null));
            }
        } finally {
            yV.w();
        }
    }

    void h(Drawable drawable) {
        this.f16473e = drawable.getLevel();
    }

    public void i(int i10) {
        if (i10 != 0) {
            Drawable drawableB = p053e.a.b(this.f16469a.getContext(), i10);
            if (drawableB != null) {
                G.b(drawableB);
            }
            this.f16469a.setImageDrawable(drawableB);
        } else {
            this.f16469a.setImageDrawable(null);
        }
        c();
    }

    void j(ColorStateList colorStateList) {
        if (this.f16471c == null) {
            this.f16471c = new W();
        }
        W w10 = this.f16471c;
        w10.f16335a = colorStateList;
        w10.f16338d = true;
        c();
    }

    void k(PorterDuff.Mode mode) {
        if (this.f16471c == null) {
            this.f16471c = new W();
        }
        W w10 = this.f16471c;
        w10.f16336b = mode;
        w10.f16337c = true;
        c();
    }
}
