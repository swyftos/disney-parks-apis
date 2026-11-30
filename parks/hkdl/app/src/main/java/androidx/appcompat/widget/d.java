package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.core.view.q0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompoundButton f1798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f1799b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f1800c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1801d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1802e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1803f;

    d(CompoundButton compoundButton) {
        this.f1798a = compoundButton;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.c.a(this.f1798a);
        if (drawableA != null) {
            if (this.f1801d || this.f1802e) {
                Drawable drawableMutate = j4.a.r(drawableA).mutate();
                if (this.f1801d) {
                    j4.a.o(drawableMutate, this.f1799b);
                }
                if (this.f1802e) {
                    j4.a.p(drawableMutate, this.f1800c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f1798a.getDrawableState());
                }
                this.f1798a.setButtonDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f1799b;
    }

    PorterDuff.Mode c() {
        return this.f1800c;
    }

    void d(AttributeSet attributeSet, int i6) {
        int iN;
        int iN2;
        h0 h0VarV = h0.v(this.f1798a.getContext(), attributeSet, i.j.U0, i6, 0);
        CompoundButton compoundButton = this.f1798a;
        q0.j0(compoundButton, compoundButton.getContext(), i.j.U0, attributeSet, h0VarV.r(), i6, 0);
        try {
            if (h0VarV.s(i.j.W0) && (iN2 = h0VarV.n(i.j.W0, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f1798a;
                    compoundButton2.setButtonDrawable(j.a.b(compoundButton2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    if (h0VarV.s(i.j.V0)) {
                        CompoundButton compoundButton3 = this.f1798a;
                        compoundButton3.setButtonDrawable(j.a.b(compoundButton3.getContext(), iN));
                    }
                }
            } else if (h0VarV.s(i.j.V0) && (iN = h0VarV.n(i.j.V0, 0)) != 0) {
                CompoundButton compoundButton4 = this.f1798a;
                compoundButton4.setButtonDrawable(j.a.b(compoundButton4.getContext(), iN));
            }
            if (h0VarV.s(i.j.X0)) {
                androidx.core.widget.c.d(this.f1798a, h0VarV.c(i.j.X0));
            }
            if (h0VarV.s(i.j.Y0)) {
                androidx.core.widget.c.e(this.f1798a, s.e(h0VarV.k(i.j.Y0, -1), null));
            }
        } finally {
            h0VarV.x();
        }
    }

    void e() {
        if (this.f1803f) {
            this.f1803f = false;
        } else {
            this.f1803f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f1799b = colorStateList;
        this.f1801d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f1800c = mode;
        this.f1802e = true;
        a();
    }
}
