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
import n0.Q;
import n0.v;

/* JADX INFO: compiled from: StartCompoundLayout.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@SuppressLint({"ViewConstructor"})
class k extends LinearLayout {
    private final TextInputLayout a;
    private final TextView b;
    private CharSequence c;
    private final CheckableImageButton d;
    private ColorStateList e;
    private PorterDuff.Mode f;
    private View.OnLongClickListener g;
    private boolean h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [android.view.View, com.google.android.material.internal.CheckableImageButton] */
    k(TextInputLayout textInputLayout, Y y) {
        super(textInputLayout.getContext());
        this.a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        ?? r9 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R$layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.d = r9;
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.b = appCompatTextView;
        g(y);
        f(y);
        addView(r9);
        addView(appCompatTextView);
    }

    private void f(Y y) {
        this.b.setVisibility(8);
        this.b.setId(R$id.textinput_prefix_text);
        this.b.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        Q.m0(this.b, 1);
        l(y.n(R$styleable.TextInputLayout_prefixTextAppearance, 0));
        if (y.s(R$styleable.TextInputLayout_prefixTextColor)) {
            m(y.c(R$styleable.TextInputLayout_prefixTextColor));
        }
        k(y.p(R$styleable.TextInputLayout_prefixText));
    }

    private void g(Y y) {
        if (p034m5.c.g(getContext())) {
            v.c((ViewGroup.MarginLayoutParams) this.d.getLayoutParams(), 0);
        }
        q(null);
        r(null);
        if (y.s(R$styleable.TextInputLayout_startIconTint)) {
            this.e = p034m5.c.b(getContext(), y, R$styleable.TextInputLayout_startIconTint);
        }
        if (y.s(R$styleable.TextInputLayout_startIconTintMode)) {
            this.f = o.f(y.k(R$styleable.TextInputLayout_startIconTintMode, -1), null);
        }
        if (y.s(R$styleable.TextInputLayout_startIconDrawable)) {
            p(y.g(R$styleable.TextInputLayout_startIconDrawable));
            if (y.s(R$styleable.TextInputLayout_startIconContentDescription)) {
                o(y.p(R$styleable.TextInputLayout_startIconContentDescription));
            }
            n(y.a(R$styleable.TextInputLayout_startIconCheckable, true));
        }
    }

    private void x() {
        int i = (this.c == null || this.h) ? 8 : 0;
        setVisibility((this.d.getVisibility() == 0 || i == 0) ? 0 : 8);
        this.b.setVisibility(i);
        this.a.q0();
    }

    CharSequence a() {
        return this.c;
    }

    ColorStateList b() {
        return this.b.getTextColors();
    }

    TextView c() {
        return this.b;
    }

    CharSequence d() {
        return this.d.getContentDescription();
    }

    Drawable e() {
        return this.d.getDrawable();
    }

    boolean h() {
        return this.d.getVisibility() == 0;
    }

    void i(boolean z) {
        this.h = z;
        x();
    }

    void j() {
        f.c(this.a, this.d, this.e);
    }

    void k(CharSequence charSequence) {
        this.c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.b.setText(charSequence);
        x();
    }

    void l(int i) {
        androidx.core.widget.i.n(this.b, i);
    }

    void m(ColorStateList colorStateList) {
        this.b.setTextColor(colorStateList);
    }

    void n(boolean z) {
        this.d.setCheckable(z);
    }

    void o(CharSequence charSequence) {
        if (d() != charSequence) {
            this.d.setContentDescription(charSequence);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        w();
    }

    void p(Drawable drawable) {
        this.d.setImageDrawable(drawable);
        if (drawable != null) {
            f.a(this.a, this.d, this.e, this.f);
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
        f.e(this.d, onClickListener, this.g);
    }

    void r(View.OnLongClickListener onLongClickListener) {
        this.g = onLongClickListener;
        f.f(this.d, onLongClickListener);
    }

    void s(ColorStateList colorStateList) {
        if (this.e != colorStateList) {
            this.e = colorStateList;
            f.a(this.a, this.d, colorStateList, this.f);
        }
    }

    void t(PorterDuff.Mode mode) {
        if (this.f != mode) {
            this.f = mode;
            f.a(this.a, this.d, this.e, mode);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void u(boolean z) {
        if (h() != z) {
            this.d.setVisibility(z ? 0 : 8);
            w();
            x();
        }
    }

    void v(o0.h hVar) {
        if (this.b.getVisibility() != 0) {
            hVar.C0(this.d);
        } else {
            hVar.p0(this.b);
            hVar.C0(this.b);
        }
    }

    void w() {
        EditText editText = this.a.e;
        if (editText == null) {
            return;
        }
        Q.z0(this.b, h() ? 0 : Q.D(editText), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(R$dimen.material_input_text_to_prefix_suffix_padding), editText.getCompoundPaddingBottom());
    }
}
