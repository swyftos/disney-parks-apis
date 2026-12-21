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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class C2255i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CheckedTextView f16434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f16435b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f16436c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f16437d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16438e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f16439f;

    C2255i(CheckedTextView checkedTextView) {
        this.f16434a = checkedTextView;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.b.a(this.f16434a);
        if (drawableA != null) {
            if (this.f16437d || this.f16438e) {
                Drawable drawableMutate = p028c0.a.l(drawableA).mutate();
                if (this.f16437d) {
                    p028c0.a.i(drawableMutate, this.f16435b);
                }
                if (this.f16438e) {
                    p028c0.a.j(drawableMutate, this.f16436c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f16434a.getDrawableState());
                }
                this.f16434a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f16435b;
    }

    PorterDuff.Mode c() {
        return this.f16436c;
    }

    void d(AttributeSet attributeSet, int i10) {
        int iN;
        int iN2;
        Y yV = Y.v(this.f16434a.getContext(), attributeSet, R$styleable.CheckedTextView, i10, 0);
        CheckedTextView checkedTextView = this.f16434a;
        p159m0.Q.i0(checkedTextView, checkedTextView.getContext(), R$styleable.CheckedTextView, attributeSet, yV.r(), i10, 0);
        try {
            if (yV.s(R$styleable.CheckedTextView_checkMarkCompat) && (iN2 = yV.n(R$styleable.CheckedTextView_checkMarkCompat, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.f16434a;
                    checkedTextView2.setCheckMarkDrawable(p053e.a.b(checkedTextView2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    if (yV.s(R$styleable.CheckedTextView_android_checkMark)) {
                        CheckedTextView checkedTextView3 = this.f16434a;
                        checkedTextView3.setCheckMarkDrawable(p053e.a.b(checkedTextView3.getContext(), iN));
                    }
                }
            } else if (yV.s(R$styleable.CheckedTextView_android_checkMark) && (iN = yV.n(R$styleable.CheckedTextView_android_checkMark, 0)) != 0) {
                CheckedTextView checkedTextView4 = this.f16434a;
                checkedTextView4.setCheckMarkDrawable(p053e.a.b(checkedTextView4.getContext(), iN));
            }
            if (yV.s(R$styleable.CheckedTextView_checkMarkTint)) {
                androidx.core.widget.b.b(this.f16434a, yV.c(R$styleable.CheckedTextView_checkMarkTint));
            }
            if (yV.s(R$styleable.CheckedTextView_checkMarkTintMode)) {
                androidx.core.widget.b.c(this.f16434a, G.e(yV.k(R$styleable.CheckedTextView_checkMarkTintMode, -1), null));
            }
        } finally {
            yV.w();
        }
    }

    void e() {
        if (this.f16439f) {
            this.f16439f = false;
        } else {
            this.f16439f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f16435b = colorStateList;
        this.f16437d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f16436c = mode;
        this.f16438e = true;
        a();
    }
}
