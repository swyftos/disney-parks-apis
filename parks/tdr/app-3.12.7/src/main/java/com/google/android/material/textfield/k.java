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
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Y;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.o;
import p159m0.C4526v;
import p159m0.Q;

/* JADX INFO: compiled from: StartCompoundLayout.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@SuppressLint({"ViewConstructor"})
class k extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextInputLayout f31620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextView f31621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CharSequence f31622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CheckableImageButton f31623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ColorStateList f31624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PorterDuff.Mode f31625f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnLongClickListener f31626g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f31627h;

    k(TextInputLayout textInputLayout, Y y10) {
        super(textInputLayout.getContext());
        this.f31620a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R$layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f31623d = checkableImageButton;
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f31621b = appCompatTextView;
        g(y10);
        f(y10);
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    private void f(Y y10) {
        this.f31621b.setVisibility(8);
        this.f31621b.setId(R$id.textinput_prefix_text);
        this.f31621b.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        Q.m0(this.f31621b, 1);
        l(y10.n(R$styleable.TextInputLayout_prefixTextAppearance, 0));
        if (y10.s(R$styleable.TextInputLayout_prefixTextColor)) {
            m(y10.c(R$styleable.TextInputLayout_prefixTextColor));
        }
        k(y10.p(R$styleable.TextInputLayout_prefixText));
    }

    private void g(Y y10) {
        if (p151l5.c.g(getContext())) {
            C4526v.c((ViewGroup.MarginLayoutParams) this.f31623d.getLayoutParams(), 0);
        }
        q(null);
        r(null);
        if (y10.s(R$styleable.TextInputLayout_startIconTint)) {
            this.f31624e = p151l5.c.b(getContext(), y10, R$styleable.TextInputLayout_startIconTint);
        }
        if (y10.s(R$styleable.TextInputLayout_startIconTintMode)) {
            this.f31625f = o.f(y10.k(R$styleable.TextInputLayout_startIconTintMode, -1), null);
        }
        if (y10.s(R$styleable.TextInputLayout_startIconDrawable)) {
            p(y10.g(R$styleable.TextInputLayout_startIconDrawable));
            if (y10.s(R$styleable.TextInputLayout_startIconContentDescription)) {
                o(y10.p(R$styleable.TextInputLayout_startIconContentDescription));
            }
            n(y10.a(R$styleable.TextInputLayout_startIconCheckable, true));
        }
    }

    private void x() {
        int i10 = (this.f31622c == null || this.f31627h) ? 8 : 0;
        setVisibility((this.f31623d.getVisibility() == 0 || i10 == 0) ? 0 : 8);
        this.f31621b.setVisibility(i10);
        this.f31620a.q0();
    }

    CharSequence a() {
        return this.f31622c;
    }

    ColorStateList b() {
        return this.f31621b.getTextColors();
    }

    TextView c() {
        return this.f31621b;
    }

    CharSequence d() {
        return this.f31623d.getContentDescription();
    }

    Drawable e() {
        return this.f31623d.getDrawable();
    }

    boolean h() {
        return this.f31623d.getVisibility() == 0;
    }

    void i(boolean z10) {
        this.f31627h = z10;
        x();
    }

    void j() {
        f.c(this.f31620a, this.f31623d, this.f31624e);
    }

    void k(CharSequence charSequence) {
        this.f31622c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f31621b.setText(charSequence);
        x();
    }

    void l(int i10) {
        androidx.core.widget.i.n(this.f31621b, i10);
    }

    void m(ColorStateList colorStateList) {
        this.f31621b.setTextColor(colorStateList);
    }

    void n(boolean z10) {
        this.f31623d.setCheckable(z10);
    }

    void o(CharSequence charSequence) {
        if (d() != charSequence) {
            this.f31623d.setContentDescription(charSequence);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        w();
    }

    void p(Drawable drawable) {
        this.f31623d.setImageDrawable(drawable);
        if (drawable != null) {
            f.a(this.f31620a, this.f31623d, this.f31624e, this.f31625f);
            u(true);
            j();
        } else {
            u(false);
            q(null);
            r(null);
            o(null);
        }
    }

    void q(View.OnClickListener onClickListener) {
        f.e(this.f31623d, onClickListener, this.f31626g);
    }

    void r(View.OnLongClickListener onLongClickListener) {
        this.f31626g = onLongClickListener;
        f.f(this.f31623d, onLongClickListener);
    }

    void s(ColorStateList colorStateList) {
        if (this.f31624e != colorStateList) {
            this.f31624e = colorStateList;
            f.a(this.f31620a, this.f31623d, colorStateList, this.f31625f);
        }
    }

    void t(PorterDuff.Mode mode) {
        if (this.f31625f != mode) {
            this.f31625f = mode;
            f.a(this.f31620a, this.f31623d, this.f31624e, mode);
        }
    }

    void u(boolean z10) {
        if (h() != z10) {
            this.f31623d.setVisibility(z10 ? 0 : 8);
            w();
            x();
        }
    }

    void v(p172n0.h hVar) {
        if (this.f31621b.getVisibility() != 0) {
            hVar.C0(this.f31623d);
        } else {
            hVar.p0(this.f31621b);
            hVar.C0(this.f31621b);
        }
    }

    void w() {
        EditText editText = this.f31620a.f31473e;
        if (editText == null) {
            return;
        }
        Q.z0(this.f31621b, h() ? 0 : Q.D(editText), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(R$dimen.material_input_text_to_prefix_suffix_padding), editText.getCompoundPaddingBottom());
    }
}
