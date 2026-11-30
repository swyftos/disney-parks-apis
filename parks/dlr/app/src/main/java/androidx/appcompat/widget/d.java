package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.core.view.r0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompoundButton f1740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f1741b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f1742c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1743d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1744e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1745f;

    d(CompoundButton compoundButton) {
        this.f1740a = compoundButton;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.c.a(this.f1740a);
        if (drawableA != null) {
            if (this.f1743d || this.f1744e) {
                Drawable drawableMutate = n4.a.r(drawableA).mutate();
                if (this.f1743d) {
                    n4.a.o(drawableMutate, this.f1741b);
                }
                if (this.f1744e) {
                    n4.a.p(drawableMutate, this.f1742c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f1740a.getDrawableState());
                }
                this.f1740a.setButtonDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f1741b;
    }

    PorterDuff.Mode c() {
        return this.f1742c;
    }

    void d(AttributeSet attributeSet, int i6) {
        int iN;
        int iN2;
        h0 h0VarV = h0.v(this.f1740a.getContext(), attributeSet, i.j.U0, i6, 0);
        CompoundButton compoundButton = this.f1740a;
        r0.l0(compoundButton, compoundButton.getContext(), i.j.U0, attributeSet, h0VarV.r(), i6, 0);
        try {
            if (h0VarV.s(i.j.W0) && (iN2 = h0VarV.n(i.j.W0, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f1740a;
                    compoundButton2.setButtonDrawable(j.a.b(compoundButton2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    if (h0VarV.s(i.j.V0)) {
                        CompoundButton compoundButton3 = this.f1740a;
                        compoundButton3.setButtonDrawable(j.a.b(compoundButton3.getContext(), iN));
                    }
                }
            } else if (h0VarV.s(i.j.V0) && (iN = h0VarV.n(i.j.V0, 0)) != 0) {
                CompoundButton compoundButton4 = this.f1740a;
                compoundButton4.setButtonDrawable(j.a.b(compoundButton4.getContext(), iN));
            }
            if (h0VarV.s(i.j.X0)) {
                androidx.core.widget.c.d(this.f1740a, h0VarV.c(i.j.X0));
            }
            if (h0VarV.s(i.j.Y0)) {
                androidx.core.widget.c.e(this.f1740a, s.e(h0VarV.k(i.j.Y0, -1), null));
            }
        } finally {
            h0VarV.x();
        }
    }

    void e() {
        if (this.f1745f) {
            this.f1745f = false;
        } else {
            this.f1745f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f1741b = colorStateList;
        this.f1743d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f1742c = mode;
        this.f1744e = true;
        a();
    }
}
