package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.core.view.r0;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CheckedTextView f1721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f1722b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f1723c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1724d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1725e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1726f;

    c(CheckedTextView checkedTextView) {
        this.f1721a = checkedTextView;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.b.a(this.f1721a);
        if (drawableA != null) {
            if (this.f1724d || this.f1725e) {
                Drawable drawableMutate = n4.a.r(drawableA).mutate();
                if (this.f1724d) {
                    n4.a.o(drawableMutate, this.f1722b);
                }
                if (this.f1725e) {
                    n4.a.p(drawableMutate, this.f1723c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f1721a.getDrawableState());
                }
                this.f1721a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f1722b;
    }

    PorterDuff.Mode c() {
        return this.f1723c;
    }

    void d(AttributeSet attributeSet, int i6) {
        int iN;
        int iN2;
        h0 h0VarV = h0.v(this.f1721a.getContext(), attributeSet, i.j.CheckedTextView, i6, 0);
        CheckedTextView checkedTextView = this.f1721a;
        r0.l0(checkedTextView, checkedTextView.getContext(), i.j.CheckedTextView, attributeSet, h0VarV.r(), i6, 0);
        try {
            if (h0VarV.s(i.j.CheckedTextView_checkMarkCompat) && (iN2 = h0VarV.n(i.j.CheckedTextView_checkMarkCompat, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.f1721a;
                    checkedTextView2.setCheckMarkDrawable(j.a.b(checkedTextView2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    if (h0VarV.s(i.j.CheckedTextView_android_checkMark)) {
                        CheckedTextView checkedTextView3 = this.f1721a;
                        checkedTextView3.setCheckMarkDrawable(j.a.b(checkedTextView3.getContext(), iN));
                    }
                }
            } else if (h0VarV.s(i.j.CheckedTextView_android_checkMark) && (iN = h0VarV.n(i.j.CheckedTextView_android_checkMark, 0)) != 0) {
                CheckedTextView checkedTextView4 = this.f1721a;
                checkedTextView4.setCheckMarkDrawable(j.a.b(checkedTextView4.getContext(), iN));
            }
            if (h0VarV.s(i.j.CheckedTextView_checkMarkTint)) {
                androidx.core.widget.b.b(this.f1721a, h0VarV.c(i.j.CheckedTextView_checkMarkTint));
            }
            if (h0VarV.s(i.j.CheckedTextView_checkMarkTintMode)) {
                androidx.core.widget.b.c(this.f1721a, s.e(h0VarV.k(i.j.CheckedTextView_checkMarkTintMode, -1), null));
            }
        } finally {
            h0VarV.x();
        }
    }

    void e() {
        if (this.f1726f) {
            this.f1726f = false;
        } else {
            this.f1726f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f1722b = colorStateList;
        this.f1724d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f1723c = mode;
        this.f1725e = true;
        a();
    }
}
