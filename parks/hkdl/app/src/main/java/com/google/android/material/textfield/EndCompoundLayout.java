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

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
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

        public void afterTextChanged(Editable editable) {
            EndCompoundLayout.this.m().a(editable);
        }

        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            EndCompoundLayout.this.m().b(charSequence, i, i2, i3);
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
                if (EndCompoundLayout.this.s.getOnFocusChangeListener() == EndCompoundLayout.this.m().e()) {
                    EndCompoundLayout.this.s.setOnFocusChangeListener(null);
                }
            }
            EndCompoundLayout.this.s = textInputLayout.getEditText();
            if (EndCompoundLayout.this.s != null) {
                EndCompoundLayout.this.s.addTextChangedListener(EndCompoundLayout.this.v);
            }
            EndCompoundLayout.this.m().n(EndCompoundLayout.this.s);
            EndCompoundLayout endCompoundLayout = EndCompoundLayout.this;
            endCompoundLayout.h0(endCompoundLayout.m());
        }
    }

    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            EndCompoundLayout.this.g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            EndCompoundLayout.this.M();
        }
    }

    private static class d {
        private final SparseArray<r> a = new SparseArray<>();
        private final EndCompoundLayout b;
        private final int c;
        private final int d;

        d(EndCompoundLayout endCompoundLayout, h0 h0Var) {
            this.b = endCompoundLayout;
            this.c = h0Var.n(z90.m.E8, 0);
            this.d = h0Var.n(z90.m.d9, 0);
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
        CheckableImageButton checkableImageButtonI = i(this, layoutInflaterFrom, z90.g.O);
        this.c = checkableImageButtonI;
        CheckableImageButton checkableImageButtonI2 = i(frameLayout, layoutInflaterFrom, z90.g.N);
        this.g = checkableImageButtonI2;
        this.h = new d(this, h0Var);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.q = appCompatTextView;
        C(h0Var);
        B(h0Var);
        D(h0Var);
        frameLayout.addView(checkableImageButtonI2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(checkableImageButtonI);
        textInputLayout.j(bVar);
        addOnAttachStateChangeListener(new c());
    }

    private void B(h0 h0Var) {
        if (!h0Var.s(z90.m.e9)) {
            if (h0Var.s(z90.m.I8)) {
                this.k = ma0.c.b(getContext(), h0Var, z90.m.I8);
            }
            if (h0Var.s(z90.m.J8)) {
                this.l = com.google.android.material.internal.o.i(h0Var.k(z90.m.J8, -1), (PorterDuff.Mode) null);
            }
        }
        if (h0Var.s(z90.m.G8)) {
            U(h0Var.k(z90.m.G8, 0));
            if (h0Var.s(z90.m.D8)) {
                Q(h0Var.p(z90.m.D8));
            }
            O(h0Var.a(z90.m.C8, true));
        } else if (h0Var.s(z90.m.e9)) {
            if (h0Var.s(z90.m.f9)) {
                this.k = ma0.c.b(getContext(), h0Var, z90.m.f9);
            }
            if (h0Var.s(z90.m.g9)) {
                this.l = com.google.android.material.internal.o.i(h0Var.k(z90.m.g9, -1), (PorterDuff.Mode) null);
            }
            U(h0Var.a(z90.m.e9, false) ? 1 : 0);
            Q(h0Var.p(z90.m.c9));
        }
        T(h0Var.f(z90.m.F8, getResources().getDimensionPixelSize(z90.e.q0)));
        if (h0Var.s(z90.m.H8)) {
            X(s.b(h0Var.k(z90.m.H8, -1)));
        }
    }

    private void C(h0 h0Var) {
        if (h0Var.s(z90.m.O8)) {
            this.d = ma0.c.b(getContext(), h0Var, z90.m.O8);
        }
        if (h0Var.s(z90.m.P8)) {
            this.e = com.google.android.material.internal.o.i(h0Var.k(z90.m.P8, -1), (PorterDuff.Mode) null);
        }
        if (h0Var.s(z90.m.N8)) {
            c0(h0Var.g(z90.m.N8));
        }
        this.c.setContentDescription(getResources().getText(z90.k.f));
        this.c.setImportantForAccessibility(2);
        this.c.setClickable(false);
        this.c.setPressable(false);
        this.c.setCheckable(false);
        this.c.setFocusable(false);
    }

    private void D(h0 h0Var) {
        this.q.setVisibility(8);
        this.q.setId(z90.g.U);
        this.q.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        this.q.setAccessibilityLiveRegion(1);
        q0(h0Var.n(z90.m.v9, 0));
        if (h0Var.s(z90.m.w9)) {
            r0(h0Var.c(z90.m.w9));
        }
        p0(h0Var.p(z90.m.u9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        AccessibilityManager accessibilityManager;
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.u;
        if (touchExplorationStateChangeListener == null || (accessibilityManager = this.t) == null) {
            return;
        }
        accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.u == null || this.t == null || !isAttachedToWindow()) {
            return;
        }
        this.t.addTouchExplorationStateChangeListener(this.u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(r rVar) {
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

    private CheckableImageButton i(ViewGroup viewGroup, LayoutInflater layoutInflater, int i) {
        CheckableImageButton checkableImageButtonInflate = layoutInflater.inflate(z90.i.g, viewGroup, false);
        checkableImageButtonInflate.setId(i);
        s.e(checkableImageButtonInflate);
        if (ma0.c.h(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButtonInflate.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButtonInflate;
    }

    private void j(int i) {
        Iterator<TextInputLayout.h> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().a(this.a, i);
        }
    }

    private void s0(r rVar) {
        rVar.s();
        this.u = rVar.h();
        g();
    }

    private int t(r rVar) {
        int i = this.h.c;
        return i == 0 ? rVar.d() : i;
    }

    private void t0(r rVar) {
        M();
        this.u = null;
        rVar.u();
    }

    private void u0(boolean z) {
        if (!z || n() == null) {
            s.a(this.a, this.g, this.k, this.l);
            return;
        }
        Drawable drawableMutate = j4.a.r(n()).mutate();
        drawableMutate.setTint(this.a.getErrorCurrentTextColors());
        this.g.setImageDrawable(drawableMutate);
    }

    private void v0() {
        this.b.setVisibility((this.g.getVisibility() != 0 || G()) ? 8 : 0);
        setVisibility((F() || G() || ((this.p == null || this.r) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    private void w0() {
        this.c.setVisibility(s() != null && this.a.O() && this.a.d0() ? 0 : 8);
        v0();
        x0();
        if (A()) {
            return;
        }
        this.a.p0();
    }

    private void y0() {
        int visibility = this.q.getVisibility();
        int i = (this.p == null || this.r) ? 8 : 0;
        if (visibility != i) {
            m().q(i == 0);
        }
        v0();
        this.q.setVisibility(i);
        this.a.p0();
    }

    boolean A() {
        return this.i != 0;
    }

    boolean E() {
        return A() && this.g.isChecked();
    }

    boolean F() {
        return this.b.getVisibility() == 0 && this.g.getVisibility() == 0;
    }

    boolean G() {
        return this.c.getVisibility() == 0;
    }

    void H(boolean z) {
        this.r = z;
        y0();
    }

    void I() {
        w0();
        K();
        J();
        if (m().t()) {
            u0(this.a.d0());
        }
    }

    void J() {
        s.d(this.a, this.g, this.k);
    }

    void K() {
        s.d(this.a, this.c, this.d);
    }

    void L(boolean z) {
        boolean z2;
        boolean zIsActivated;
        boolean zIsChecked;
        r rVarM = m();
        boolean z3 = true;
        if (!rVarM.l() || (zIsChecked = this.g.isChecked()) == rVarM.m()) {
            z2 = false;
        } else {
            this.g.setChecked(!zIsChecked);
            z2 = true;
        }
        if (!rVarM.j() || (zIsActivated = this.g.isActivated()) == rVarM.k()) {
            z3 = z2;
        } else {
            N(!zIsActivated);
        }
        if (z || z3) {
            J();
        }
    }

    void N(boolean z) {
        this.g.setActivated(z);
    }

    void O(boolean z) {
        this.g.setCheckable(z);
    }

    void P(int i) {
        Q(i != 0 ? getResources().getText(i) : null);
    }

    void Q(CharSequence charSequence) {
        if (l() != charSequence) {
            this.g.setContentDescription(charSequence);
        }
    }

    void R(int i) {
        S(i != 0 ? j.a.b(getContext(), i) : null);
    }

    void S(Drawable drawable) {
        this.g.setImageDrawable(drawable);
        if (drawable != null) {
            s.a(this.a, this.g, this.k, this.l);
            J();
        }
    }

    void T(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i != this.m) {
            this.m = i;
            s.g(this.g, i);
            s.g(this.c, i);
        }
    }

    void U(int i) {
        if (this.i == i) {
            return;
        }
        t0(m());
        int i2 = this.i;
        this.i = i;
        j(i2);
        a0(i != 0);
        r rVarM = m();
        R(t(rVarM));
        P(rVarM.c());
        O(rVarM.l());
        if (!rVarM.i(this.a.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.a.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        s0(rVarM);
        V(rVarM.f());
        EditText editText = this.s;
        if (editText != null) {
            rVarM.n(editText);
            h0(rVarM);
        }
        s.a(this.a, this.g, this.k, this.l);
        L(true);
    }

    void V(View.OnClickListener onClickListener) {
        s.h(this.g, onClickListener, this.o);
    }

    void W(View.OnLongClickListener onLongClickListener) {
        this.o = onLongClickListener;
        s.i(this.g, onLongClickListener);
    }

    void X(ImageView.ScaleType scaleType) {
        this.n = scaleType;
        s.j(this.g, scaleType);
        s.j(this.c, scaleType);
    }

    void Y(ColorStateList colorStateList) {
        if (this.k != colorStateList) {
            this.k = colorStateList;
            s.a(this.a, this.g, colorStateList, this.l);
        }
    }

    void Z(PorterDuff.Mode mode) {
        if (this.l != mode) {
            this.l = mode;
            s.a(this.a, this.g, this.k, mode);
        }
    }

    void a0(boolean z) {
        if (F() != z) {
            this.g.setVisibility(z ? 0 : 8);
            v0();
            x0();
            this.a.p0();
        }
    }

    void b0(int i) {
        c0(i != 0 ? j.a.b(getContext(), i) : null);
        K();
    }

    void c0(Drawable drawable) {
        this.c.setImageDrawable(drawable);
        w0();
        s.a(this.a, this.c, this.d, this.e);
    }

    void d0(View.OnClickListener onClickListener) {
        s.h(this.c, onClickListener, this.f);
    }

    void e0(View.OnLongClickListener onLongClickListener) {
        this.f = onLongClickListener;
        s.i(this.c, onLongClickListener);
    }

    void f0(ColorStateList colorStateList) {
        if (this.d != colorStateList) {
            this.d = colorStateList;
            s.a(this.a, this.c, colorStateList, this.e);
        }
    }

    void g0(PorterDuff.Mode mode) {
        if (this.e != mode) {
            this.e = mode;
            s.a(this.a, this.c, this.d, mode);
        }
    }

    void h() {
        this.g.performClick();
        this.g.jumpDrawablesToCurrentState();
    }

    void i0(int i) {
        j0(i != 0 ? getResources().getText(i) : null);
    }

    void j0(CharSequence charSequence) {
        this.g.setContentDescription(charSequence);
    }

    CheckableImageButton k() {
        if (G()) {
            return this.c;
        }
        if (A() && F()) {
            return this.g;
        }
        return null;
    }

    void k0(int i) {
        l0(i != 0 ? j.a.b(getContext(), i) : null);
    }

    CharSequence l() {
        return this.g.getContentDescription();
    }

    void l0(Drawable drawable) {
        this.g.setImageDrawable(drawable);
    }

    r m() {
        return this.h.c(this.i);
    }

    void m0(boolean z) {
        if (z && this.i != 1) {
            U(1);
        } else {
            if (z) {
                return;
            }
            U(0);
        }
    }

    Drawable n() {
        return this.g.getDrawable();
    }

    void n0(ColorStateList colorStateList) {
        this.k = colorStateList;
        s.a(this.a, this.g, colorStateList, this.l);
    }

    int o() {
        return this.m;
    }

    void o0(PorterDuff.Mode mode) {
        this.l = mode;
        s.a(this.a, this.g, this.k, mode);
    }

    int p() {
        return this.i;
    }

    void p0(CharSequence charSequence) {
        this.p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.q.setText(charSequence);
        y0();
    }

    ImageView.ScaleType q() {
        return this.n;
    }

    void q0(int i) {
        androidx.core.widget.i.l(this.q, i);
    }

    CheckableImageButton r() {
        return this.g;
    }

    void r0(ColorStateList colorStateList) {
        this.q.setTextColor(colorStateList);
    }

    Drawable s() {
        return this.c.getDrawable();
    }

    CharSequence u() {
        return this.g.getContentDescription();
    }

    Drawable v() {
        return this.g.getDrawable();
    }

    CharSequence w() {
        return this.p;
    }

    ColorStateList x() {
        return this.q.getTextColors();
    }

    void x0() {
        if (this.a.e == null) {
            return;
        }
        this.q.setPaddingRelative(getContext().getResources().getDimensionPixelSize(z90.e.R), this.a.e.getPaddingTop(), (F() || G()) ? 0 : this.a.e.getPaddingEnd(), this.a.e.getPaddingBottom());
    }

    int y() {
        return getPaddingEnd() + this.q.getPaddingEnd() + ((F() || G()) ? this.g.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.g.getLayoutParams()).getMarginStart() : 0);
    }

    TextView z() {
        return this.q;
    }
}
