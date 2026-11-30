package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.core.view.q0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CheckedTextView f1782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f1783b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f1784c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1785d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1786e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1787f;

    c(CheckedTextView checkedTextView) {
        this.f1782a = checkedTextView;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.b.a(this.f1782a);
        if (drawableA != null) {
            if (this.f1785d || this.f1786e) {
                Drawable drawableMutate = j4.a.r(drawableA).mutate();
                if (this.f1785d) {
                    j4.a.o(drawableMutate, this.f1783b);
                }
                if (this.f1786e) {
                    j4.a.p(drawableMutate, this.f1784c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f1782a.getDrawableState());
                }
                this.f1782a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f1783b;
    }

    PorterDuff.Mode c() {
        return this.f1784c;
    }

    void d(AttributeSet attributeSet, int i6) {
        int iN;
        int iN2;
        h0 h0VarV = h0.v(this.f1782a.getContext(), attributeSet, i.j.P0, i6, 0);
        CheckedTextView checkedTextView = this.f1782a;
        q0.j0(checkedTextView, checkedTextView.getContext(), i.j.P0, attributeSet, h0VarV.r(), i6, 0);
        try {
            if (h0VarV.s(i.j.R0) && (iN2 = h0VarV.n(i.j.R0, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.f1782a;
                    checkedTextView2.setCheckMarkDrawable(j.a.b(checkedTextView2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    if (h0VarV.s(i.j.Q0)) {
                        CheckedTextView checkedTextView3 = this.f1782a;
                        checkedTextView3.setCheckMarkDrawable(j.a.b(checkedTextView3.getContext(), iN));
                    }
                }
            } else if (h0VarV.s(i.j.Q0) && (iN = h0VarV.n(i.j.Q0, 0)) != 0) {
                CheckedTextView checkedTextView4 = this.f1782a;
                checkedTextView4.setCheckMarkDrawable(j.a.b(checkedTextView4.getContext(), iN));
            }
            if (h0VarV.s(i.j.S0)) {
                androidx.core.widget.b.b(this.f1782a, h0VarV.c(i.j.S0));
            }
            if (h0VarV.s(i.j.T0)) {
                androidx.core.widget.b.c(this.f1782a, s.e(h0VarV.k(i.j.T0, -1), null));
            }
        } finally {
            h0VarV.x();
        }
    }

    void e() {
        if (this.f1787f) {
            this.f1787f = false;
        } else {
            this.f1787f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f1783b = colorStateList;
        this.f1785d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f1784c = mode;
        this.f1786e = true;
        a();
    }
}
