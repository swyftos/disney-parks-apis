package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.h0;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes30.dex */
@SuppressLint({"ViewConstructor"})
class EndCompoundLayout extends LinearLayout {
    final TextInputLayout a;
    private final FrameLayout b;
    private final CheckableImageButton c;
    private ColorStateList d;
    private PorterDuff.Mode e;
    private View.OnLongClickListener f;
    private final CheckableImageButton g;
    private final d h;
    private int i;
    private final LinkedHashSet<TextInputLayout.h> j;
    private ColorStateList k;
    private PorterDuff.Mode l;
    private int m;
    private ImageView.ScaleType n;
    private View.OnLongClickListener o;
    private CharSequence p;
    private final TextView q;
    private boolean r;
    private EditText s;
    private final AccessibilityManager t;
    private AccessibilityManager.TouchExplorationStateChangeListener u;
    private final TextWatcher v;
    private final TextInputLayout.g w;

    class a extends com.google.android.material.internal.k {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            EndCompoundLayout.this.o().a(editable);
        }

        @Override // com.google.android.material.internal.k, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            EndCompoundLayout.this.o().b(charSequence, i, i2, i3);
        }
    }

    class b implements TextInputLayout.g {
        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout) {
            if (EndCompoundLayout.this.s == textInputLayout.getEditText()) {
                return;
            }
            if (EndCompoundLayout.this.s != null) {
                EndCompoundLayout.this.s.removeTextChangedListener(EndCompoundLayout.this.v);
                if (EndCompoundLayout.this.s.getOnFocusChangeListener() == EndCompoundLayout.this.o().e()) {
                    EndCompoundLayout.this.s.setOnFocusChangeListener(null);
                }
            }
            EndCompoundLayout.this.s = textInputLayout.getEditText();
            if (EndCompoundLayout.this.s != null) {
                EndCompoundLayout.this.s.addTextChangedListener(EndCompoundLayout.this.v);
            }
            EndCompoundLayout.this.o().n(EndCompoundLayout.this.s);
            EndCompoundLayout endCompoundLayout = EndCompoundLayout.this;
            endCompoundLayout.m0(endCompoundLayout.o());
        }
    }

    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            EndCompoundLayout.this.h();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            EndCompoundLayout.this.R();
        }
    }

    private static class d {
        private final SparseArray<r> a = new SparseArray<>();
        private final EndCompoundLayout b;
        private final int c;
        private final int d;

        d(EndCompoundLayout endCompoundLayout, h0 h0Var) {
            this.b = endCompoundLayout;
            this.c = h0Var.n(qa0.m.TextInputLayout_endIconDrawable, 0);
            this.d = h0Var.n(qa0.m.TextInputLayout_passwordToggleDrawable, 0);
        }

        private r b(int i) {
            if (i == -1) {
                return new g(this.b);
            }
            if (i == 0) {
                return new u(this.b);
            }
            if (i == 1) {
                return new w(this.b, this.d);
            }
            if (i == 2) {
                return new f(this.b);
            }
            if (i == 3) {
                return new p(this.b);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i);
        }

        r c(int i) {
            r rVar = this.a.get(i);
            if (rVar != null) {
                return rVar;
            }
            r rVarB = b(i);
            this.a.append(i, rVarB);
            return rVarB;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View, com.google.android.material.internal.CheckableImageButton] */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.view.View, com.google.android.material.internal.CheckableImageButton] */
    EndCompoundLayout(TextInputLayout textInputLayout, h0 h0Var) {
        super(textInputLayout.getContext());
        this.i = 0;
        this.j = new LinkedHashSet<>();
        this.v = new a();
        b bVar = new b();
        this.w = bVar;
        this.t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        ?? K = k(this, layoutInflaterFrom, qa0.g.text_input_error_icon);
        this.c = K;
        ?? K2 = k(frameLayout, layoutInflaterFrom, qa0.g.text_input_end_icon);
        this.g = K2;
        this.h = new d(this, h0Var);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.q = appCompatTextView;
        E(h0Var);
        D(h0Var);
        F(h0Var);
        frameLayout.addView(K2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(K);
        textInputLayout.addOnEditTextAttachedListener(bVar);
        addOnAttachStateChangeListener(new c());
    }

    private void B0() {
        this.b.setVisibility((this.g.getVisibility() != 0 || J()) ? 8 : 0);
        setVisibility((I() || J() || ((this.p == null || this.r) ? '\b' : (char) 0) == 0) ? 0 : 8);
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
    private void C0() {
        this.c.setVisibility(u() != null && this.a.isErrorEnabled() && this.a.shouldShowError() ? 0 : 8);
        B0();
        D0();
        if (C()) {
            return;
        }
        this.a.updateDummyDrawables();
    }

    private void D(h0 h0Var) {
        if (!h0Var.s(qa0.m.TextInputLayout_passwordToggleEnabled)) {
            if (h0Var.s(qa0.m.TextInputLayout_endIconTint)) {
                this.k = db0.c.b(getContext(), h0Var, qa0.m.TextInputLayout_endIconTint);
            }
            if (h0Var.s(qa0.m.TextInputLayout_endIconTintMode)) {
                this.l = com.google.android.material.internal.o.j(h0Var.k(qa0.m.TextInputLayout_endIconTintMode, -1), null);
            }
        }
        if (h0Var.s(qa0.m.TextInputLayout_endIconMode)) {
            Z(h0Var.k(qa0.m.TextInputLayout_endIconMode, 0));
            if (h0Var.s(qa0.m.TextInputLayout_endIconContentDescription)) {
                V(h0Var.p(qa0.m.TextInputLayout_endIconContentDescription));
            }
            T(h0Var.a(qa0.m.TextInputLayout_endIconCheckable, true));
        } else if (h0Var.s(qa0.m.TextInputLayout_passwordToggleEnabled)) {
            if (h0Var.s(qa0.m.TextInputLayout_passwordToggleTint)) {
                this.k = db0.c.b(getContext(), h0Var, qa0.m.TextInputLayout_passwordToggleTint);
            }
            if (h0Var.s(qa0.m.TextInputLayout_passwordToggleTintMode)) {
                this.l = com.google.android.material.internal.o.j(h0Var.k(qa0.m.TextInputLayout_passwordToggleTintMode, -1), null);
            }
            Z(h0Var.a(qa0.m.TextInputLayout_passwordToggleEnabled, false) ? 1 : 0);
            V(h0Var.p(qa0.m.TextInputLayout_passwordToggleContentDescription));
        }
        Y(h0Var.f(qa0.m.TextInputLayout_endIconMinSize, getResources().getDimensionPixelSize(qa0.e.mtrl_min_touch_target_size)));
        if (h0Var.s(qa0.m.TextInputLayout_endIconScaleType)) {
            c0(s.b(h0Var.k(qa0.m.TextInputLayout_endIconScaleType, -1)));
        }
    }

    private void E(h0 h0Var) {
        if (h0Var.s(qa0.m.TextInputLayout_errorIconTint)) {
            this.d = db0.c.b(getContext(), h0Var, qa0.m.TextInputLayout_errorIconTint);
        }
        if (h0Var.s(qa0.m.TextInputLayout_errorIconTintMode)) {
            this.e = com.google.android.material.internal.o.j(h0Var.k(qa0.m.TextInputLayout_errorIconTintMode, -1), null);
        }
        if (h0Var.s(qa0.m.TextInputLayout_errorIconDrawable)) {
            h0(h0Var.g(qa0.m.TextInputLayout_errorIconDrawable));
        }
        this.c.setContentDescription(getResources().getText(qa0.k.error_icon_content_description));
        this.c.setImportantForAccessibility(2);
        this.c.setClickable(false);
        this.c.setPressable(false);
        this.c.setCheckable(false);
        this.c.setFocusable(false);
    }

    private void E0() {
        int visibility = this.q.getVisibility();
        int i = (this.p == null || this.r) ? 8 : 0;
        if (visibility != i) {
            o().q(i == 0);
        }
        B0();
        this.q.setVisibility(i);
        this.a.updateDummyDrawables();
    }

    private void F(h0 h0Var) {
        this.q.setVisibility(8);
        this.q.setId(qa0.g.textinput_suffix_text);
        this.q.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        this.q.setAccessibilityLiveRegion(1);
        v0(h0Var.n(qa0.m.TextInputLayout_suffixTextAppearance, 0));
        if (h0Var.s(qa0.m.TextInputLayout_suffixTextColor)) {
            w0(h0Var.c(qa0.m.TextInputLayout_suffixTextColor));
        }
        u0(h0Var.p(qa0.m.TextInputLayout_suffixText));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        AccessibilityManager accessibilityManager;
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.u;
        if (touchExplorationStateChangeListener == null || (accessibilityManager = this.t) == null) {
            return;
        }
        accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.u == null || this.t == null || !isAttachedToWindow()) {
            return;
        }
        this.t.addTouchExplorationStateChangeListener(this.u);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [android.view.View, com.google.android.material.internal.CheckableImageButton] */
    private CheckableImageButton k(ViewGroup viewGroup, LayoutInflater layoutInflater, int i) {
        ?? r3 = (CheckableImageButton) layoutInflater.inflate(qa0.i.design_text_input_end_icon, viewGroup, false);
        r3.setId(i);
        s.e(r3);
        if (db0.c.h(getContext())) {
            ((ViewGroup.MarginLayoutParams) r3.getLayoutParams()).setMarginStart(0);
        }
        return r3;
    }

    private void l(int i) {
        Iterator<TextInputLayout.h> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().a(this.a, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(r rVar) {
        if (this.s == null) {
            return;
        }
        if (rVar.e() != null) {
            this.s.setOnFocusChangeListener(rVar.e());
        }
        if (rVar.g() != null) {
            this.g.setOnFocusChangeListener(rVar.g());
        }
    }

    private int v(r rVar) {
        int i = this.h.c;
        return i == 0 ? rVar.d() : i;
    }

    private void x0(r rVar) {
        rVar.s();
        this.u = rVar.h();
        h();
    }

    private void y0(r rVar) {
        R();
        this.u = null;
        rVar.u();
    }

    private void z0(boolean z) {
        if (!z || p() == null) {
            s.a(this.a, this.g, this.k, this.l);
            return;
        }
        Drawable drawableMutate = n4.a.r(p()).mutate();
        drawableMutate.setTint(this.a.getErrorCurrentTextColors());
        this.g.setImageDrawable(drawableMutate);
    }

    int A() {
        return getPaddingEnd() + this.q.getPaddingEnd() + ((I() || J()) ? this.g.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.g.getLayoutParams()).getMarginStart() : 0);
    }

    void A0(boolean z) {
        if (this.i == 1) {
            this.g.performClick();
            if (z) {
                this.g.jumpDrawablesToCurrentState();
            }
        }
    }

    TextView B() {
        return this.q;
    }

    boolean C() {
        return this.i != 0;
    }

    void D0() {
        if (this.a.editText == null) {
            return;
        }
        this.q.setPaddingRelative(getContext().getResources().getDimensionPixelSize(qa0.e.material_input_text_to_prefix_suffix_padding), this.a.editText.getPaddingTop(), (I() || J()) ? 0 : this.a.editText.getPaddingEnd(), this.a.editText.getPaddingBottom());
    }

    boolean G() {
        return this.g.a();
    }

    boolean H() {
        return C() && this.g.isChecked();
    }

    boolean I() {
        return this.b.getVisibility() == 0 && this.g.getVisibility() == 0;
    }

    boolean J() {
        return this.c.getVisibility() == 0;
    }

    boolean K() {
        return this.i == 1;
    }

    void L(boolean z) {
        this.r = z;
        E0();
    }

    void M() {
        C0();
        O();
        N();
        if (o().t()) {
            z0(this.a.shouldShowError());
        }
    }

    void N() {
        s.d(this.a, this.g, this.k);
    }

    void O() {
        s.d(this.a, this.c, this.d);
    }

    void P(boolean z) {
        boolean z2;
        boolean zIsActivated;
        boolean zIsChecked;
        r rVarO = o();
        boolean z3 = true;
        if (!rVarO.l() || (zIsChecked = this.g.isChecked()) == rVarO.m()) {
            z2 = false;
        } else {
            this.g.setChecked(!zIsChecked);
            z2 = true;
        }
        if (!rVarO.j() || (zIsActivated = this.g.isActivated()) == rVarO.k()) {
            z3 = z2;
        } else {
            S(!zIsActivated);
        }
        if (z || z3) {
            N();
        }
    }

    void Q(TextInputLayout.h hVar) {
        this.j.remove(hVar);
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
    void S(boolean z) {
        this.g.setActivated(z);
    }

    void T(boolean z) {
        this.g.setCheckable(z);
    }

    void U(int i) {
        V(i != 0 ? getResources().getText(i) : null);
    }

    void V(CharSequence charSequence) {
        if (n() != charSequence) {
            this.g.setContentDescription(charSequence);
        }
    }

    void W(int i) {
        X(i != 0 ? j.a.b(getContext(), i) : null);
    }

    void X(Drawable drawable) {
        this.g.setImageDrawable(drawable);
        if (drawable != null) {
            s.a(this.a, this.g, this.k, this.l);
            N();
        }
    }

    void Y(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i != this.m) {
            this.m = i;
            s.g(this.g, i);
            s.g(this.c, i);
        }
    }

    void Z(int i) {
        if (this.i == i) {
            return;
        }
        y0(o());
        int i2 = this.i;
        this.i = i;
        l(i2);
        f0(i != 0);
        r rVarO = o();
        W(v(rVarO));
        U(rVarO.c());
        T(rVarO.l());
        if (!rVarO.i(this.a.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.a.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        x0(rVarO);
        a0(rVarO.f());
        EditText editText = this.s;
        if (editText != null) {
            rVarO.n(editText);
            m0(rVarO);
        }
        s.a(this.a, this.g, this.k, this.l);
        P(true);
    }

    void a0(View.OnClickListener onClickListener) {
        s.h(this.g, onClickListener, this.o);
    }

    void b0(View.OnLongClickListener onLongClickListener) {
        this.o = onLongClickListener;
        s.i(this.g, onLongClickListener);
    }

    void c0(ImageView.ScaleType scaleType) {
        this.n = scaleType;
        s.j(this.g, scaleType);
        s.j(this.c, scaleType);
    }

    void d0(ColorStateList colorStateList) {
        if (this.k != colorStateList) {
            this.k = colorStateList;
            s.a(this.a, this.g, colorStateList, this.l);
        }
    }

    void e0(PorterDuff.Mode mode) {
        if (this.l != mode) {
            this.l = mode;
            s.a(this.a, this.g, this.k, mode);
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
    void f0(boolean z) {
        if (I() != z) {
            this.g.setVisibility(z ? 0 : 8);
            B0();
            D0();
            this.a.updateDummyDrawables();
        }
    }

    void g(TextInputLayout.h hVar) {
        this.j.add(hVar);
    }

    void g0(int i) {
        h0(i != 0 ? j.a.b(getContext(), i) : null);
        O();
    }

    void h0(Drawable drawable) {
        this.c.setImageDrawable(drawable);
        C0();
        s.a(this.a, this.c, this.d, this.e);
    }

    void i() {
        this.g.performClick();
        this.g.jumpDrawablesToCurrentState();
    }

    void i0(View.OnClickListener onClickListener) {
        s.h(this.c, onClickListener, this.f);
    }

    void j() {
        this.j.clear();
    }

    void j0(View.OnLongClickListener onLongClickListener) {
        this.f = onLongClickListener;
        s.i(this.c, onLongClickListener);
    }

    void k0(ColorStateList colorStateList) {
        if (this.d != colorStateList) {
            this.d = colorStateList;
            s.a(this.a, this.c, colorStateList, this.e);
        }
    }

    void l0(PorterDuff.Mode mode) {
        if (this.e != mode) {
            this.e = mode;
            s.a(this.a, this.c, this.d, mode);
        }
    }

    CheckableImageButton m() {
        if (J()) {
            return this.c;
        }
        if (C() && I()) {
            return this.g;
        }
        return null;
    }

    CharSequence n() {
        return this.g.getContentDescription();
    }

    void n0(int i) {
        o0(i != 0 ? getResources().getText(i) : null);
    }

    r o() {
        return this.h.c(this.i);
    }

    void o0(CharSequence charSequence) {
        this.g.setContentDescription(charSequence);
    }

    Drawable p() {
        return this.g.getDrawable();
    }

    void p0(int i) {
        q0(i != 0 ? j.a.b(getContext(), i) : null);
    }

    int q() {
        return this.m;
    }

    void q0(Drawable drawable) {
        this.g.setImageDrawable(drawable);
    }

    int r() {
        return this.i;
    }

    void r0(boolean z) {
        if (z && this.i != 1) {
            Z(1);
        } else {
            if (z) {
                return;
            }
            Z(0);
        }
    }

    ImageView.ScaleType s() {
        return this.n;
    }

    void s0(ColorStateList colorStateList) {
        this.k = colorStateList;
        s.a(this.a, this.g, colorStateList, this.l);
    }

    CheckableImageButton t() {
        return this.g;
    }

    void t0(PorterDuff.Mode mode) {
        this.l = mode;
        s.a(this.a, this.g, this.k, mode);
    }

    Drawable u() {
        return this.c.getDrawable();
    }

    void u0(CharSequence charSequence) {
        this.p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.q.setText(charSequence);
        E0();
    }

    void v0(int i) {
        androidx.core.widget.i.n(this.q, i);
    }

    CharSequence w() {
        return this.g.getContentDescription();
    }

    void w0(ColorStateList colorStateList) {
        this.q.setTextColor(colorStateList);
    }

    Drawable x() {
        return this.g.getDrawable();
    }

    CharSequence y() {
        return this.p;
    }

    ColorStateList z() {
        return this.q.getTextColors();
    }
}
