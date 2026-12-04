package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.appcompat.R$styleable;

/* JADX INFO: renamed from: androidx.appcompat.widget.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatCheckedTextViewHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C0782i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CheckedTextView f7082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f7083b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f7084c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7085d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7086e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7087f;

    C0782i(CheckedTextView checkedTextView) {
        this.f7082a = checkedTextView;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.b.a(this.f7082a);
        if (drawableA != null) {
            if (this.f7085d || this.f7086e) {
                Drawable drawableMutate = p017d0.a.l(drawableA).mutate();
                if (this.f7085d) {
                    p017d0.a.i(drawableMutate, this.f7083b);
                }
                if (this.f7086e) {
                    p017d0.a.j(drawableMutate, this.f7084c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f7082a.getDrawableState());
                }
                this.f7082a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f7083b;
    }

    PorterDuff.Mode c() {
        return this.f7084c;
    }

    void d(AttributeSet attributeSet, int i5) {
        int iN;
        int iN2;
        Y yV = Y.v(this.f7082a.getContext(), attributeSet, R$styleable.CheckedTextView, i5, 0);
        CheckedTextView checkedTextView = this.f7082a;
        Ta.Q.i0(checkedTextView, checkedTextView.getContext(), R$styleable.CheckedTextView, attributeSet, yV.r(), i5, 0);
        try {
            if (yV.s(R$styleable.CheckedTextView_checkMarkCompat) && (iN2 = yV.n(R$styleable.CheckedTextView_checkMarkCompat, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.f7082a;
                    checkedTextView2.setCheckMarkDrawable(p021e.a.b(checkedTextView2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    if (yV.s(R$styleable.CheckedTextView_android_checkMark)) {
                        CheckedTextView checkedTextView3 = this.f7082a;
                        checkedTextView3.setCheckMarkDrawable(p021e.a.b(checkedTextView3.getContext(), iN));
                    }
                }
            } else if (yV.s(R$styleable.CheckedTextView_android_checkMark) && (iN = yV.n(R$styleable.CheckedTextView_android_checkMark, 0)) != 0) {
                CheckedTextView checkedTextView4 = this.f7082a;
                checkedTextView4.setCheckMarkDrawable(p021e.a.b(checkedTextView4.getContext(), iN));
            }
            if (yV.s(R$styleable.CheckedTextView_checkMarkTint)) {
                androidx.core.widget.b.b(this.f7082a, yV.c(R$styleable.CheckedTextView_checkMarkTint));
            }
            if (yV.s(R$styleable.CheckedTextView_checkMarkTintMode)) {
                androidx.core.widget.b.c(this.f7082a, G.e(yV.k(R$styleable.CheckedTextView_checkMarkTintMode, -1), null));
            }
        } finally {
            yV.w();
        }
    }

    void e() {
        if (this.f7087f) {
            this.f7087f = false;
        } else {
            this.f7087f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f7083b = colorStateList;
        this.f7085d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f7084c = mode;
        this.f7086e = true;
        a();
    }
}
