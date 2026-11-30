package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.h0;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@SuppressLint({"ViewConstructor"})
class StartCompoundLayout extends LinearLayout {
    private final TextInputLayout a;
    private final TextView b;
    private CharSequence c;
    private final CheckableImageButton d;
    private ColorStateList e;
    private PorterDuff.Mode f;
    private int g;
    private ImageView.ScaleType h;
    private View.OnLongClickListener i;
    private boolean j;

    StartCompoundLayout(TextInputLayout textInputLayout, h0 h0Var) {
        super(textInputLayout.getContext());
        this.a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        View view = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(z90.i.h, (ViewGroup) this, false);
        this.d = view;
        s.e(view);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.b = appCompatTextView;
        j(h0Var);
        i(h0Var);
        addView(view);
        addView(appCompatTextView);
    }

    private void C() {
        int i = (this.c == null || this.j) ? 8 : 0;
        setVisibility((this.d.getVisibility() == 0 || i == 0) ? 0 : 8);
        this.b.setVisibility(i);
        this.a.p0();
    }

    private void i(h0 h0Var) {
        this.b.setVisibility(8);
        this.b.setId(z90.g.T);
        this.b.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.b.setAccessibilityLiveRegion(1);
        o(h0Var.n(z90.m.l9, 0));
        if (h0Var.s(z90.m.m9)) {
            p(h0Var.c(z90.m.m9));
        }
        n(h0Var.p(z90.m.k9));
    }

    private void j(h0 h0Var) {
        if (ma0.c.h(getContext())) {
            ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).setMarginEnd(0);
        }
        u(null);
        v(null);
        if (h0Var.s(z90.m.s9)) {
            this.e = ma0.c.b(getContext(), h0Var, z90.m.s9);
        }
        if (h0Var.s(z90.m.t9)) {
            this.f = com.google.android.material.internal.o.i(h0Var.k(z90.m.t9, -1), (PorterDuff.Mode) null);
        }
        if (h0Var.s(z90.m.p9)) {
            s(h0Var.g(z90.m.p9));
            if (h0Var.s(z90.m.o9)) {
                r(h0Var.p(z90.m.o9));
            }
            q(h0Var.a(z90.m.n9, true));
        }
        t(h0Var.f(z90.m.q9, getResources().getDimensionPixelSize(z90.e.q0)));
        if (h0Var.s(z90.m.r9)) {
            w(s.b(h0Var.k(z90.m.r9, -1)));
        }
    }

    void A(u4.j jVar) {
        if (this.b.getVisibility() != 0) {
            jVar.Z0(this.d);
        } else {
            jVar.F0(this.b);
            jVar.Z0(this.b);
        }
    }

    void B() {
        EditText editText = this.a.e;
        if (editText == null) {
            return;
        }
        this.b.setPaddingRelative(k() ? 0 : editText.getPaddingStart(), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(z90.e.R), editText.getCompoundPaddingBottom());
    }

    CharSequence a() {
        return this.c;
    }

    ColorStateList b() {
        return this.b.getTextColors();
    }

    int c() {
        return getPaddingStart() + this.b.getPaddingStart() + (k() ? this.d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).getMarginEnd() : 0);
    }

    TextView d() {
        return this.b;
    }

    CharSequence e() {
        return this.d.getContentDescription();
    }

    Drawable f() {
        return this.d.getDrawable();
    }

    int g() {
        return this.g;
    }

    ImageView.ScaleType h() {
        return this.h;
    }

    boolean k() {
        return this.d.getVisibility() == 0;
    }

    void l(boolean z) {
        this.j = z;
        C();
    }

    void m() {
        s.d(this.a, this.d, this.e);
    }

    void n(CharSequence charSequence) {
        this.c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.b.setText(charSequence);
        C();
    }

    void o(int i) {
        androidx.core.widget.i.l(this.b, i);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        B();
    }

    void p(ColorStateList colorStateList) {
        this.b.setTextColor(colorStateList);
    }

    void q(boolean z) {
        this.d.setCheckable(z);
    }

    void r(CharSequence charSequence) {
        if (e() != charSequence) {
            this.d.setContentDescription(charSequence);
        }
    }

    void s(Drawable drawable) {
        this.d.setImageDrawable(drawable);
        if (drawable != null) {
            s.a(this.a, this.d, this.e, this.f);
            z(true);
            m();
        } else {
            z(false);
            u(null);
            v(null);
            r(null);
        }
    }

    void t(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i != this.g) {
            this.g = i;
            s.g(this.d, i);
        }
    }

    void u(View.OnClickListener onClickListener) {
        s.h(this.d, onClickListener, this.i);
    }

    void v(View.OnLongClickListener onLongClickListener) {
        this.i = onLongClickListener;
        s.i(this.d, onLongClickListener);
    }

    void w(ImageView.ScaleType scaleType) {
        this.h = scaleType;
        s.j(this.d, scaleType);
    }

    void x(ColorStateList colorStateList) {
        if (this.e != colorStateList) {
            this.e = colorStateList;
            s.a(this.a, this.d, colorStateList, this.f);
        }
    }

    void y(PorterDuff.Mode mode) {
        if (this.f != mode) {
            this.f = mode;
            s.a(this.a, this.d, this.e, mode);
        }
    }

    void z(boolean z) {
        if (k() != z) {
            this.d.setVisibility(z ? 0 : 8);
            B();
            C();
        }
    }
}
