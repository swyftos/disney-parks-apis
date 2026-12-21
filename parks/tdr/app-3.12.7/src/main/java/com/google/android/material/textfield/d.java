package com.google.android.material.textfield;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$string;
import p159m0.Q;

/* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class d extends com.google.android.material.textfield.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final boolean f31542t = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TextWatcher f31543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final View.OnFocusChangeListener f31544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TextInputLayout.e f31545g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TextInputLayout.f f31546h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SuppressLint({"ClickableViewAccessibility"})
    private final TextInputLayout.g f31547i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f31548j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final n0.c.a f31549k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f31550l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f31551m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f31552n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private StateListDrawable f31553o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private p189o5.g f31554p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private AccessibilityManager f31555q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ValueAnimator f31556r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ValueAnimator f31557s;

    /* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
    class a extends com.google.android.material.internal.l {

        /* JADX INFO: renamed from: com.google.android.material.textfield.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
        class RunnableC0303a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AutoCompleteTextView f31559a;

            RunnableC0303a(AutoCompleteTextView autoCompleteTextView) {
                this.f31559a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean zIsPopupShowing = this.f31559a.isPopupShowing();
                d.this.J(zIsPopupShowing);
                d.this.f31550l = zIsPopupShowing;
            }
        }

        a() {
        }

        @Override // com.google.android.material.internal.l, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AutoCompleteTextView autoCompleteTextViewC = d.C(d.this.f31575a.getEditText());
            if (d.this.f31555q.isTouchExplorationEnabled() && d.H(autoCompleteTextViewC) && !d.this.f31577c.hasFocus()) {
                autoCompleteTextViewC.dismissDropDown();
            }
            autoCompleteTextViewC.post(new RunnableC0303a(autoCompleteTextViewC));
        }
    }

    /* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
    class b implements AutoCompleteTextView.OnDismissListener {
        b() {
        }

        @Override // android.widget.AutoCompleteTextView.OnDismissListener
        public void onDismiss() {
            d.this.N();
            d.this.J(false);
        }
    }

    /* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            d dVar = d.this;
            dVar.f31577c.setChecked(dVar.f31551m);
            d.this.f31557s.start();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
    class C0304d implements ValueAnimator.AnimatorUpdateListener {
        C0304d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            d.this.f31577c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
    class e implements View.OnFocusChangeListener {
        e() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            d.this.f31575a.setEndIconActivated(z10);
            if (z10) {
                return;
            }
            d.this.J(false);
            d.this.f31550l = false;
        }
    }

    /* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
    class f extends TextInputLayout.e {
        f(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.e, p159m0.C4506a
        public void g(View view, p172n0.h hVar) {
            super.g(view, hVar);
            if (!d.H(d.this.f31575a.getEditText())) {
                hVar.d0(Spinner.class.getName());
            }
            if (hVar.P()) {
                hVar.o0(null);
            }
        }

        @Override // p159m0.C4506a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            super.h(view, accessibilityEvent);
            AutoCompleteTextView autoCompleteTextViewC = d.C(d.this.f31575a.getEditText());
            if (accessibilityEvent.getEventType() == 1 && d.this.f31555q.isEnabled() && !d.H(d.this.f31575a.getEditText())) {
                d.this.M(autoCompleteTextViewC);
                d.this.N();
            }
        }
    }

    /* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
    class g implements TextInputLayout.f {
        g() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            AutoCompleteTextView autoCompleteTextViewC = d.C(textInputLayout.getEditText());
            d.this.K(autoCompleteTextViewC);
            d.this.y(autoCompleteTextViewC);
            d.this.L(autoCompleteTextViewC);
            autoCompleteTextViewC.setThreshold(0);
            autoCompleteTextViewC.removeTextChangedListener(d.this.f31543e);
            autoCompleteTextViewC.addTextChangedListener(d.this.f31543e);
            textInputLayout.setEndIconCheckable(true);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (!d.H(autoCompleteTextViewC) && d.this.f31555q.isTouchExplorationEnabled()) {
                Q.v0(d.this.f31577c, 2);
            }
            textInputLayout.setTextInputAccessibilityDelegate(d.this.f31545g);
            textInputLayout.setEndIconVisible(true);
        }
    }

    /* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
    class h implements TextInputLayout.g {

        /* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AutoCompleteTextView f31568a;

            a(AutoCompleteTextView autoCompleteTextView) {
                this.f31568a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f31568a.removeTextChangedListener(d.this.f31543e);
            }
        }

        h() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout, int i10) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
            if (autoCompleteTextView != null && i10 == 3) {
                autoCompleteTextView.post(new a(autoCompleteTextView));
                if (autoCompleteTextView.getOnFocusChangeListener() == d.this.f31544f) {
                    autoCompleteTextView.setOnFocusChangeListener(null);
                }
                autoCompleteTextView.setOnTouchListener(null);
                if (d.f31542t) {
                    autoCompleteTextView.setOnDismissListener(null);
                }
            }
            if (i10 == 3) {
                textInputLayout.removeOnAttachStateChangeListener(d.this.f31548j);
                d.this.I();
            }
        }
    }

    /* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
    class i implements View.OnAttachStateChangeListener {
        i() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            d.this.B();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            d.this.I();
        }
    }

    /* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
    class j implements n0.c.a {
        j() {
        }

        @Override // n0.c.a
        public void onTouchExplorationStateChanged(boolean z10) {
            AutoCompleteTextView autoCompleteTextView;
            TextInputLayout textInputLayout = d.this.f31575a;
            if (textInputLayout == null || (autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText()) == null || d.H(autoCompleteTextView)) {
                return;
            }
            Q.v0(d.this.f31577c, z10 ? 2 : 1);
        }
    }

    /* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
    class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.M((AutoCompleteTextView) d.this.f31575a.getEditText());
        }
    }

    /* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
    class l implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AutoCompleteTextView f31573a;

        l(AutoCompleteTextView autoCompleteTextView) {
            this.f31573a = autoCompleteTextView;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                if (d.this.G()) {
                    d.this.f31550l = false;
                }
                d.this.M(this.f31573a);
                d.this.N();
            }
            return false;
        }
    }

    d(TextInputLayout textInputLayout, int i10) {
        super(textInputLayout, i10);
        this.f31543e = new a();
        this.f31544f = new e();
        this.f31545g = new f(this.f31575a);
        this.f31546h = new g();
        this.f31547i = new h();
        this.f31548j = new i();
        this.f31549k = new j();
        this.f31550l = false;
        this.f31551m = false;
        this.f31552n = Long.MAX_VALUE;
    }

    private void A(AutoCompleteTextView autoCompleteTextView, int i10, int[][] iArr, p189o5.g gVar) {
        LayerDrawable layerDrawable;
        int iD = p046d5.a.d(autoCompleteTextView, R$attr.colorSurface);
        p189o5.g gVar2 = new p189o5.g(gVar.E());
        int iH = p046d5.a.h(i10, iD, 0.1f);
        gVar2.Z(new ColorStateList(iArr, new int[]{iH, 0}));
        if (f31542t) {
            gVar2.setTint(iD);
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iH, iD});
            p189o5.g gVar3 = new p189o5.g(gVar.E());
            gVar3.setTint(-1);
            layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar2, gVar3), gVar});
        } else {
            layerDrawable = new LayerDrawable(new Drawable[]{gVar2, gVar});
        }
        Q.o0(autoCompleteTextView, layerDrawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        TextInputLayout textInputLayout;
        if (this.f31555q == null || (textInputLayout = this.f31575a) == null || !Q.O(textInputLayout)) {
            return;
        }
        p172n0.c.a(this.f31555q, this.f31549k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AutoCompleteTextView C(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    private ValueAnimator D(int i10, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(X4.a.f13141a);
        valueAnimatorOfFloat.setDuration(i10);
        valueAnimatorOfFloat.addUpdateListener(new C0304d());
        return valueAnimatorOfFloat;
    }

    private p189o5.g E(float f10, float f11, float f12, int i10) {
        p189o5.k kVarM = p189o5.k.a().A(f10).E(f10).s(f11).w(f11).m();
        p189o5.g gVarM = p189o5.g.m(this.f31576b, f12);
        gVarM.setShapeAppearanceModel(kVarM);
        gVarM.b0(0, i10, 0, i10);
        return gVarM;
    }

    private void F() {
        this.f31557s = D(67, 0.0f, 1.0f);
        ValueAnimator valueAnimatorD = D(50, 1.0f, 0.0f);
        this.f31556r = valueAnimatorD;
        valueAnimatorD.addListener(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean G() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f31552n;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean H(EditText editText) {
        return editText.getKeyListener() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        AccessibilityManager accessibilityManager = this.f31555q;
        if (accessibilityManager != null) {
            p172n0.c.b(accessibilityManager, this.f31549k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(boolean z10) {
        if (this.f31551m != z10) {
            this.f31551m = z10;
            this.f31557s.cancel();
            this.f31556r.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(AutoCompleteTextView autoCompleteTextView) {
        if (f31542t) {
            int boxBackgroundMode = this.f31575a.getBoxBackgroundMode();
            if (boxBackgroundMode == 2) {
                autoCompleteTextView.setDropDownBackgroundDrawable(this.f31554p);
            } else if (boxBackgroundMode == 1) {
                autoCompleteTextView.setDropDownBackgroundDrawable(this.f31553o);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void L(AutoCompleteTextView autoCompleteTextView) {
        autoCompleteTextView.setOnTouchListener(new l(autoCompleteTextView));
        autoCompleteTextView.setOnFocusChangeListener(this.f31544f);
        if (f31542t) {
            autoCompleteTextView.setOnDismissListener(new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView == null) {
            return;
        }
        if (G()) {
            this.f31550l = false;
        }
        if (this.f31550l) {
            this.f31550l = false;
            return;
        }
        if (f31542t) {
            J(!this.f31551m);
        } else {
            this.f31551m = !this.f31551m;
            this.f31577c.toggle();
        }
        if (!this.f31551m) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            autoCompleteTextView.showDropDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        this.f31550l = true;
        this.f31552n = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(AutoCompleteTextView autoCompleteTextView) {
        if (H(autoCompleteTextView)) {
            return;
        }
        int boxBackgroundMode = this.f31575a.getBoxBackgroundMode();
        p189o5.g boxBackground = this.f31575a.getBoxBackground();
        int iD = p046d5.a.d(autoCompleteTextView, R$attr.colorControlHighlight);
        int[][] iArr = {new int[]{R.attr.state_pressed}, new int[0]};
        if (boxBackgroundMode == 2) {
            A(autoCompleteTextView, iD, iArr, boxBackground);
        } else if (boxBackgroundMode == 1) {
            z(autoCompleteTextView, iD, iArr, boxBackground);
        }
    }

    private void z(AutoCompleteTextView autoCompleteTextView, int i10, int[][] iArr, p189o5.g gVar) {
        int boxBackgroundColor = this.f31575a.getBoxBackgroundColor();
        int[] iArr2 = {p046d5.a.h(i10, boxBackgroundColor, 0.1f), boxBackgroundColor};
        if (f31542t) {
            Q.o0(autoCompleteTextView, new RippleDrawable(new ColorStateList(iArr, iArr2), gVar, gVar));
            return;
        }
        p189o5.g gVar2 = new p189o5.g(gVar.E());
        gVar2.Z(new ColorStateList(iArr, iArr2));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gVar, gVar2});
        int iD = Q.D(autoCompleteTextView);
        int paddingTop = autoCompleteTextView.getPaddingTop();
        int iC = Q.C(autoCompleteTextView);
        int paddingBottom = autoCompleteTextView.getPaddingBottom();
        Q.o0(autoCompleteTextView, layerDrawable);
        Q.z0(autoCompleteTextView, iD, paddingTop, iC, paddingBottom);
    }

    void O(AutoCompleteTextView autoCompleteTextView) {
        if (!H(autoCompleteTextView) && this.f31575a.getBoxBackgroundMode() == 2 && (autoCompleteTextView.getBackground() instanceof LayerDrawable)) {
            y(autoCompleteTextView);
        }
    }

    @Override // com.google.android.material.textfield.e
    void a() {
        float dimensionPixelOffset = this.f31576b.getResources().getDimensionPixelOffset(R$dimen.mtrl_shape_corner_size_small_component);
        float dimensionPixelOffset2 = this.f31576b.getResources().getDimensionPixelOffset(R$dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        int dimensionPixelOffset3 = this.f31576b.getResources().getDimensionPixelOffset(R$dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        p189o5.g gVarE = E(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        p189o5.g gVarE2 = E(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f31554p = gVarE;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f31553o = stateListDrawable;
        stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, gVarE);
        this.f31553o.addState(new int[0], gVarE2);
        int i10 = this.f31578d;
        if (i10 == 0) {
            i10 = f31542t ? R$drawable.mtrl_dropdown_arrow : R$drawable.mtrl_ic_arrow_drop_down;
        }
        this.f31575a.setEndIconDrawable(i10);
        TextInputLayout textInputLayout = this.f31575a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R$string.exposed_dropdown_menu_content_description));
        this.f31575a.setEndIconOnClickListener(new k());
        this.f31575a.g(this.f31546h);
        this.f31575a.h(this.f31547i);
        F();
        this.f31555q = (AccessibilityManager) this.f31576b.getSystemService("accessibility");
        this.f31575a.addOnAttachStateChangeListener(this.f31548j);
        B();
    }

    @Override // com.google.android.material.textfield.e
    boolean b(int i10) {
        return i10 != 0;
    }

    @Override // com.google.android.material.textfield.e
    boolean d() {
        return true;
    }
}
