package com.google.android.material.card;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import com.google.android.material.R$attr;
import com.google.android.material.R$id;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import p151l5.c;
import p159m0.Q;
import p164m5.b;
import p189o5.d;
import p189o5.e;
import p189o5.g;
import p189o5.j;
import p189o5.k;

/* JADX INFO: compiled from: MaterialCardViewHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final double f30757u = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Drawable f30758v = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaterialCardView f30759a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f30761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f30762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f30764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f30765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f30766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f30767i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Drawable f30768j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f30769k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ColorStateList f30770l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private k f30771m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ColorStateList f30772n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Drawable f30773o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LayerDrawable f30774p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private g f30775q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private g f30776r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f30778t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f30760b = new Rect();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f30777s = false;

    /* JADX INFO: renamed from: com.google.android.material.card.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialCardViewHelper.java */
    class C0294a extends InsetDrawable {
        C0294a(Drawable drawable, int i10, int i11, int i12, int i13) {
            super(drawable, i10, i11, i12, i13);
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    public a(MaterialCardView materialCardView, AttributeSet attributeSet, int i10, int i11) {
        this.f30759a = materialCardView;
        g gVar = new g(materialCardView.getContext(), attributeSet, i10, i11);
        this.f30761c = gVar;
        gVar.O(materialCardView.getContext());
        gVar.e0(-12303292);
        k.b bVarV = gVar.E().v();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, R$styleable.CardView, i10, R$style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.CardView_cardCornerRadius)) {
            bVarV.o(typedArrayObtainStyledAttributes.getDimension(R$styleable.CardView_cardCornerRadius, 0.0f));
        }
        this.f30762d = new g();
        V(bVarV.m());
        typedArrayObtainStyledAttributes.recycle();
    }

    private Drawable B(Drawable drawable) {
        int iCeil;
        int iCeil2;
        if (this.f30759a.getUseCompatPadding()) {
            iCeil2 = (int) Math.ceil(d());
            iCeil = (int) Math.ceil(c());
        } else {
            iCeil = 0;
            iCeil2 = 0;
        }
        return new C0294a(drawable, iCeil, iCeil2, iCeil, iCeil2);
    }

    private boolean E() {
        return (this.f30765g & 80) == 80;
    }

    private boolean F() {
        return (this.f30765g & 8388613) == 8388613;
    }

    private boolean Z() {
        return this.f30759a.getPreventCornerOverlap() && !e();
    }

    private float a() {
        return Math.max(Math.max(b(this.f30771m.q(), this.f30761c.H()), b(this.f30771m.s(), this.f30761c.I())), Math.max(b(this.f30771m.k(), this.f30761c.t()), b(this.f30771m.i(), this.f30761c.s())));
    }

    private boolean a0() {
        return this.f30759a.getPreventCornerOverlap() && e() && this.f30759a.getUseCompatPadding();
    }

    private float b(d dVar, float f10) {
        if (dVar instanceof j) {
            return (float) ((1.0d - f30757u) * ((double) f10));
        }
        if (dVar instanceof e) {
            return f10 / 2.0f;
        }
        return 0.0f;
    }

    private float c() {
        return this.f30759a.getMaxCardElevation() + (a0() ? a() : 0.0f);
    }

    private float d() {
        return (this.f30759a.getMaxCardElevation() * 1.5f) + (a0() ? a() : 0.0f);
    }

    private boolean e() {
        return this.f30761c.R();
    }

    private void e0(Drawable drawable) {
        if (this.f30759a.getForeground() instanceof InsetDrawable) {
            ((InsetDrawable) this.f30759a.getForeground()).setDrawable(drawable);
        } else {
            this.f30759a.setForeground(B(drawable));
        }
    }

    private Drawable f() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        g gVarH = h();
        this.f30775q = gVarH;
        gVarH.Z(this.f30769k);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, this.f30775q);
        return stateListDrawable;
    }

    private Drawable g() {
        if (!b.f47803a) {
            return f();
        }
        this.f30776r = h();
        return new RippleDrawable(this.f30769k, null, this.f30776r);
    }

    private void g0() {
        Drawable drawable;
        if (b.f47803a && (drawable = this.f30773o) != null) {
            ((RippleDrawable) drawable).setColor(this.f30769k);
            return;
        }
        g gVar = this.f30775q;
        if (gVar != null) {
            gVar.Z(this.f30769k);
        }
    }

    private g h() {
        return new g(this.f30771m);
    }

    private Drawable r() {
        if (this.f30773o == null) {
            this.f30773o = g();
        }
        if (this.f30774p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f30773o, this.f30762d, this.f30768j});
            this.f30774p = layerDrawable;
            layerDrawable.setId(2, R$id.mtrl_card_checked_layer_id);
        }
        return this.f30774p;
    }

    private float t() {
        if (this.f30759a.getPreventCornerOverlap() && this.f30759a.getUseCompatPadding()) {
            return (float) ((1.0d - f30757u) * ((double) this.f30759a.getCardViewRadius()));
        }
        return 0.0f;
    }

    Rect A() {
        return this.f30760b;
    }

    boolean C() {
        return this.f30777s;
    }

    boolean D() {
        return this.f30778t;
    }

    void G(TypedArray typedArray) {
        ColorStateList colorStateListA = c.a(this.f30759a.getContext(), typedArray, R$styleable.MaterialCardView_strokeColor);
        this.f30772n = colorStateListA;
        if (colorStateListA == null) {
            this.f30772n = ColorStateList.valueOf(-1);
        }
        this.f30766h = typedArray.getDimensionPixelSize(R$styleable.MaterialCardView_strokeWidth, 0);
        boolean z10 = typedArray.getBoolean(R$styleable.MaterialCardView_android_checkable, false);
        this.f30778t = z10;
        this.f30759a.setLongClickable(z10);
        this.f30770l = c.a(this.f30759a.getContext(), typedArray, R$styleable.MaterialCardView_checkedIconTint);
        N(c.d(this.f30759a.getContext(), typedArray, R$styleable.MaterialCardView_checkedIcon));
        Q(typedArray.getDimensionPixelSize(R$styleable.MaterialCardView_checkedIconSize, 0));
        P(typedArray.getDimensionPixelSize(R$styleable.MaterialCardView_checkedIconMargin, 0));
        this.f30765g = typedArray.getInteger(R$styleable.MaterialCardView_checkedIconGravity, 8388661);
        ColorStateList colorStateListA2 = c.a(this.f30759a.getContext(), typedArray, R$styleable.MaterialCardView_rippleColor);
        this.f30769k = colorStateListA2;
        if (colorStateListA2 == null) {
            this.f30769k = ColorStateList.valueOf(p046d5.a.d(this.f30759a, R$attr.colorControlHighlight));
        }
        K(c.a(this.f30759a.getContext(), typedArray, R$styleable.MaterialCardView_cardForegroundColor));
        g0();
        d0();
        h0();
        this.f30759a.setBackgroundInternal(B(this.f30761c));
        Drawable drawableR = this.f30759a.isClickable() ? r() : this.f30762d;
        this.f30767i = drawableR;
        this.f30759a.setForeground(B(drawableR));
    }

    void H(int i10, int i11) {
        int iCeil;
        int iCeil2;
        int i12;
        int i13;
        if (this.f30774p != null) {
            if (this.f30759a.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(d() * 2.0f);
                iCeil2 = (int) Math.ceil(c() * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i14 = F() ? ((i10 - this.f30763e) - this.f30764f) - iCeil2 : this.f30763e;
            int i15 = E() ? this.f30763e : ((i11 - this.f30763e) - this.f30764f) - iCeil;
            int i16 = F() ? this.f30763e : ((i10 - this.f30763e) - this.f30764f) - iCeil2;
            int i17 = E() ? ((i11 - this.f30763e) - this.f30764f) - iCeil : this.f30763e;
            if (Q.y(this.f30759a) == 1) {
                i13 = i16;
                i12 = i14;
            } else {
                i12 = i16;
                i13 = i14;
            }
            this.f30774p.setLayerInset(2, i13, i17, i12, i15);
        }
    }

    void I(boolean z10) {
        this.f30777s = z10;
    }

    void J(ColorStateList colorStateList) {
        this.f30761c.Z(colorStateList);
    }

    void K(ColorStateList colorStateList) {
        g gVar = this.f30762d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        gVar.Z(colorStateList);
    }

    void L(boolean z10) {
        this.f30778t = z10;
    }

    public void M(boolean z10) {
        Drawable drawable = this.f30768j;
        if (drawable != null) {
            drawable.setAlpha(z10 ? 255 : 0);
        }
    }

    void N(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = p028c0.a.l(drawable).mutate();
            this.f30768j = drawableMutate;
            p028c0.a.i(drawableMutate, this.f30770l);
            M(this.f30759a.isChecked());
        } else {
            this.f30768j = f30758v;
        }
        LayerDrawable layerDrawable = this.f30774p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R$id.mtrl_card_checked_layer_id, this.f30768j);
        }
    }

    void O(int i10) {
        this.f30765g = i10;
        H(this.f30759a.getMeasuredWidth(), this.f30759a.getMeasuredHeight());
    }

    void P(int i10) {
        this.f30763e = i10;
    }

    void Q(int i10) {
        this.f30764f = i10;
    }

    void R(ColorStateList colorStateList) {
        this.f30770l = colorStateList;
        Drawable drawable = this.f30768j;
        if (drawable != null) {
            p028c0.a.i(drawable, colorStateList);
        }
    }

    void S(float f10) {
        V(this.f30771m.w(f10));
        this.f30767i.invalidateSelf();
        if (a0() || Z()) {
            c0();
        }
        if (a0()) {
            f0();
        }
    }

    void T(float f10) {
        this.f30761c.a0(f10);
        g gVar = this.f30762d;
        if (gVar != null) {
            gVar.a0(f10);
        }
        g gVar2 = this.f30776r;
        if (gVar2 != null) {
            gVar2.a0(f10);
        }
    }

    void U(ColorStateList colorStateList) {
        this.f30769k = colorStateList;
        g0();
    }

    void V(k kVar) {
        this.f30771m = kVar;
        this.f30761c.setShapeAppearanceModel(kVar);
        g gVar = this.f30761c;
        gVar.d0(!gVar.R());
        g gVar2 = this.f30762d;
        if (gVar2 != null) {
            gVar2.setShapeAppearanceModel(kVar);
        }
        g gVar3 = this.f30776r;
        if (gVar3 != null) {
            gVar3.setShapeAppearanceModel(kVar);
        }
        g gVar4 = this.f30775q;
        if (gVar4 != null) {
            gVar4.setShapeAppearanceModel(kVar);
        }
    }

    void W(ColorStateList colorStateList) {
        if (this.f30772n == colorStateList) {
            return;
        }
        this.f30772n = colorStateList;
        h0();
    }

    void X(int i10) {
        if (i10 == this.f30766h) {
            return;
        }
        this.f30766h = i10;
        h0();
    }

    void Y(int i10, int i11, int i12, int i13) {
        this.f30760b.set(i10, i11, i12, i13);
        c0();
    }

    void b0() {
        Drawable drawable = this.f30767i;
        Drawable drawableR = this.f30759a.isClickable() ? r() : this.f30762d;
        this.f30767i = drawableR;
        if (drawable != drawableR) {
            e0(drawableR);
        }
    }

    void c0() {
        int iA = (int) (((Z() || a0()) ? a() : 0.0f) - t());
        MaterialCardView materialCardView = this.f30759a;
        Rect rect = this.f30760b;
        materialCardView.i(rect.left + iA, rect.top + iA, rect.right + iA, rect.bottom + iA);
    }

    void d0() {
        this.f30761c.Y(this.f30759a.getCardElevation());
    }

    void f0() {
        if (!C()) {
            this.f30759a.setBackgroundInternal(B(this.f30761c));
        }
        this.f30759a.setForeground(B(this.f30767i));
    }

    void h0() {
        this.f30762d.g0(this.f30766h, this.f30772n);
    }

    void i() {
        Drawable drawable = this.f30773o;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i10 = bounds.bottom;
            this.f30773o.setBounds(bounds.left, bounds.top, bounds.right, i10 - 1);
            this.f30773o.setBounds(bounds.left, bounds.top, bounds.right, i10);
        }
    }

    g j() {
        return this.f30761c;
    }

    ColorStateList k() {
        return this.f30761c.x();
    }

    ColorStateList l() {
        return this.f30762d.x();
    }

    Drawable m() {
        return this.f30768j;
    }

    int n() {
        return this.f30765g;
    }

    int o() {
        return this.f30763e;
    }

    int p() {
        return this.f30764f;
    }

    ColorStateList q() {
        return this.f30770l;
    }

    float s() {
        return this.f30761c.H();
    }

    float u() {
        return this.f30761c.y();
    }

    ColorStateList v() {
        return this.f30769k;
    }

    k w() {
        return this.f30771m;
    }

    int x() {
        ColorStateList colorStateList = this.f30772n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    ColorStateList y() {
        return this.f30772n;
    }

    int z() {
        return this.f30766h;
    }
}
