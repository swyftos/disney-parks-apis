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

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [android.view.View, com.google.android.material.internal.CheckableImageButton] */
    StartCompoundLayout(TextInputLayout textInputLayout, h0 h0Var) {
        super(textInputLayout.getContext());
        this.a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        ?? r5 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(i90.i.h, (ViewGroup) this, false);
        this.d = r5;
        s.e(r5);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.b = appCompatTextView;
        j(h0Var);
        i(h0Var);
        addView(r5);
        addView(appCompatTextView);
    }

    private void D() {
        int i = (this.c == null || this.j) ? 8 : 0;
        setVisibility((this.d.getVisibility() == 0 || i == 0) ? 0 : 8);
        this.b.setVisibility(i);
        this.a.updateDummyDrawables();
    }

    private void i(h0 h0Var) {
        this.b.setVisibility(8);
        this.b.setId(i90.g.T);
        this.b.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.b.setAccessibilityLiveRegion(1);
        p(h0Var.n(i90.m.f9, 0));
        if (h0Var.s(i90.m.g9)) {
            q(h0Var.c(i90.m.g9));
        }
        o(h0Var.p(i90.m.e9));
    }

    private void j(h0 h0Var) {
        if (v90.c.h(getContext())) {
            ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).setMarginEnd(0);
        }
        v(null);
        w(null);
        if (h0Var.s(i90.m.m9)) {
            this.e = v90.c.b(getContext(), h0Var, i90.m.m9);
        }
        if (h0Var.s(i90.m.n9)) {
            this.f = com.google.android.material.internal.o.j(h0Var.k(i90.m.n9, -1), null);
        }
        if (h0Var.s(i90.m.j9)) {
            t(h0Var.g(i90.m.j9));
            if (h0Var.s(i90.m.i9)) {
                s(h0Var.p(i90.m.i9));
            }
            r(h0Var.a(i90.m.h9, true));
        }
        u(h0Var.f(i90.m.k9, getResources().getDimensionPixelSize(i90.e.q0)));
        if (h0Var.s(i90.m.l9)) {
            x(s.b(h0Var.k(i90.m.l9, -1)));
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
    void A(boolean z) {
        if (l() != z) {
            this.d.setVisibility(z ? 0 : 8);
            C();
            D();
        }
    }

    void B(y4.j jVar) {
        if (this.b.getVisibility() != 0) {
            jVar.c1(this.d);
        } else {
            jVar.H0(this.b);
            jVar.c1(this.b);
        }
    }

    void C() {
        EditText editText = this.a.editText;
        if (editText == null) {
            return;
        }
        this.b.setPaddingRelative(l() ? 0 : editText.getPaddingStart(), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(i90.e.R), editText.getCompoundPaddingBottom());
    }

    CharSequence a() {
        return this.c;
    }

    ColorStateList b() {
        return this.b.getTextColors();
    }

    int c() {
        return getPaddingStart() + this.b.getPaddingStart() + (l() ? this.d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).getMarginEnd() : 0);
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
        return this.d.a();
    }

    boolean l() {
        return this.d.getVisibility() == 0;
    }

    void m(boolean z) {
        this.j = z;
        D();
    }

    void n() {
        s.d(this.a, this.d, this.e);
    }

    void o(CharSequence charSequence) {
        this.c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.b.setText(charSequence);
        D();
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        C();
    }

    void p(int i) {
        androidx.core.widget.i.n(this.b, i);
    }

    void q(ColorStateList colorStateList) {
        this.b.setTextColor(colorStateList);
    }

    void r(boolean z) {
        this.d.setCheckable(z);
    }

    void s(CharSequence charSequence) {
        if (e() != charSequence) {
            this.d.setContentDescription(charSequence);
        }
    }

    void t(Drawable drawable) {
        this.d.setImageDrawable(drawable);
        if (drawable != null) {
            s.a(this.a, this.d, this.e, this.f);
            A(true);
            n();
        } else {
            A(false);
            v(null);
            w(null);
            s(null);
        }
    }

    void u(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i != this.g) {
            this.g = i;
            s.g(this.d, i);
        }
    }

    void v(View.OnClickListener onClickListener) {
        s.h(this.d, onClickListener, this.i);
    }

    void w(View.OnLongClickListener onLongClickListener) {
        this.i = onLongClickListener;
        s.i(this.d, onLongClickListener);
    }

    void x(ImageView.ScaleType scaleType) {
        this.h = scaleType;
        s.j(this.d, scaleType);
    }

    void y(ColorStateList colorStateList) {
        if (this.e != colorStateList) {
            this.e = colorStateList;
            s.a(this.a, this.d, colorStateList, this.f);
        }
    }

    void z(PorterDuff.Mode mode) {
        if (this.f != mode) {
            this.f = mode;
            s.a(this.a, this.d, this.e, mode);
        }
    }
}
