package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.core.view.r0;

/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompoundButton f1737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f1738b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f1739c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1740d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1741e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1742f;

    d(CompoundButton compoundButton) {
        this.f1737a = compoundButton;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.c.a(this.f1737a);
        if (drawableA != null) {
            if (this.f1740d || this.f1741e) {
                Drawable drawableMutate = n4.a.r(drawableA).mutate();
                if (this.f1740d) {
                    n4.a.o(drawableMutate, this.f1738b);
                }
                if (this.f1741e) {
                    n4.a.p(drawableMutate, this.f1739c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f1737a.getDrawableState());
                }
                this.f1737a.setButtonDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f1738b;
    }

    PorterDuff.Mode c() {
        return this.f1739c;
    }

    void d(AttributeSet attributeSet, int i6) {
        int iN;
        int iN2;
        h0 h0VarV = h0.v(this.f1737a.getContext(), attributeSet, i.j.CompoundButton, i6, 0);
        CompoundButton compoundButton = this.f1737a;
        r0.l0(compoundButton, compoundButton.getContext(), i.j.CompoundButton, attributeSet, h0VarV.r(), i6, 0);
        try {
            if (h0VarV.s(i.j.CompoundButton_buttonCompat) && (iN2 = h0VarV.n(i.j.CompoundButton_buttonCompat, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f1737a;
                    compoundButton2.setButtonDrawable(j.a.b(compoundButton2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    if (h0VarV.s(i.j.CompoundButton_android_button)) {
                        CompoundButton compoundButton3 = this.f1737a;
                        compoundButton3.setButtonDrawable(j.a.b(compoundButton3.getContext(), iN));
                    }
                }
            } else if (h0VarV.s(i.j.CompoundButton_android_button) && (iN = h0VarV.n(i.j.CompoundButton_android_button, 0)) != 0) {
                CompoundButton compoundButton4 = this.f1737a;
                compoundButton4.setButtonDrawable(j.a.b(compoundButton4.getContext(), iN));
            }
            if (h0VarV.s(i.j.CompoundButton_buttonTint)) {
                androidx.core.widget.c.d(this.f1737a, h0VarV.c(i.j.CompoundButton_buttonTint));
            }
            if (h0VarV.s(i.j.CompoundButton_buttonTintMode)) {
                androidx.core.widget.c.e(this.f1737a, s.e(h0VarV.k(i.j.CompoundButton_buttonTintMode, -1), null));
            }
        } finally {
            h0VarV.x();
        }
    }

    void e() {
        if (this.f1742f) {
            this.f1742f = false;
        } else {
            this.f1742f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f1738b = colorStateList;
        this.f1740d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f1739c = mode;
        this.f1741e = true;
        a();
    }
}
