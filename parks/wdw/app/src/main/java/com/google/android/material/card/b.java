package com.google.android.material.card;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.cardview.widget.CardView;
import bb0.h;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import gb0.e;
import gb0.f;
import gb0.i;
import gb0.m;
import gb0.n;
import qa0.g;
import x.c;
import x.d;

/* JADX INFO: loaded from: classes30.dex */
class b {
    private static final double y = Math.cos(Math.toRadians(45.0d));
    private static final Drawable z = null;
    private final MaterialCardView a;
    private final i c;
    private final i d;
    private int e;
    private int f;
    private int g;
    private int h;
    private Drawable i;
    private Drawable j;
    private ColorStateList k;
    private ColorStateList l;
    private n m;
    private ColorStateList n;
    private Drawable o;
    private LayerDrawable p;
    private i q;
    private boolean s;
    private ValueAnimator t;
    private final TimeInterpolator u;
    private final int v;
    private final int w;
    private final Rect b = new Rect();
    private boolean r = false;
    private float x = BitmapDescriptorFactory.HUE_RED;

    class a extends InsetDrawable {
        a(Drawable drawable, int i, int i2, int i3, int i4) {
            super(drawable, i, i2, i3, i4);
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

    /* JADX WARN: Multi-variable type inference failed */
    public b(MaterialCardView materialCardView, AttributeSet attributeSet, int i, int i2) {
        this.a = materialCardView;
        i iVar = new i(materialCardView.getContext(), attributeSet, i, i2);
        this.c = iVar;
        iVar.W(materialCardView.getContext());
        iVar.o0(-12303292);
        n.b bVarW = iVar.K().w();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, d.CardView, i, c.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(d.CardView_cardCornerRadius)) {
            bVarW.o(typedArrayObtainStyledAttributes.getDimension(d.CardView_cardCornerRadius, BitmapDescriptorFactory.HUE_RED));
        }
        this.d = new i();
        W(bVarW.m());
        this.u = h.g(materialCardView.getContext(), qa0.c.motionEasingLinearInterpolator, ra0.a.a);
        this.v = h.f(materialCardView.getContext(), qa0.c.motionDurationShort2, 300);
        this.w = h.f(materialCardView.getContext(), qa0.c.motionDurationShort1, 300);
        typedArrayObtainStyledAttributes.recycle();
    }

    private Drawable B(Drawable drawable) {
        int iCeil;
        int iCeil2;
        if (this.a.getUseCompatPadding()) {
            iCeil2 = (int) Math.ceil(f());
            iCeil = (int) Math.ceil(e());
        } else {
            iCeil = 0;
            iCeil2 = 0;
        }
        return new a(drawable, iCeil, iCeil2, iCeil, iCeil2);
    }

    private boolean E() {
        return (this.g & 80) == 80;
    }

    private boolean F() {
        return (this.g & 8388613) == 8388613;
    }

    public static /* synthetic */ void a(b bVar, ValueAnimator valueAnimator) {
        bVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        bVar.j.setAlpha((int) (255.0f * fFloatValue));
        bVar.x = fFloatValue;
    }

    private boolean a0() {
        return this.a.getPreventCornerOverlap() && !g();
    }

    private boolean b0() {
        return this.a.getPreventCornerOverlap() && g() && this.a.getUseCompatPadding();
    }

    private float c() {
        return Math.max(Math.max(d(this.m.q(), this.c.P()), d(this.m.s(), this.c.Q())), Math.max(d(this.m.k(), this.c.y()), d(this.m.i(), this.c.x())));
    }

    private boolean c0() {
        if (this.a.isClickable()) {
            return true;
        }
        CardView cardView = this.a;
        while (cardView.isDuplicateParentStateEnabled() && (cardView.getParent() instanceof View)) {
            cardView = (View) cardView.getParent();
        }
        return cardView.isClickable();
    }

    private float d(e eVar, float f) {
        if (eVar instanceof m) {
            return (float) ((1.0d - y) * ((double) f));
        }
        return eVar instanceof f ? f / 2.0f : BitmapDescriptorFactory.HUE_RED;
    }

    private float e() {
        return this.a.getMaxCardElevation() + (b0() ? c() : BitmapDescriptorFactory.HUE_RED);
    }

    private float f() {
        return (this.a.getMaxCardElevation() * 1.5f) + (b0() ? c() : BitmapDescriptorFactory.HUE_RED);
    }

    private boolean g() {
        return this.c.Z();
    }

    private void g0(Drawable drawable) {
        if (this.a.getForeground() instanceof InsetDrawable) {
            ((InsetDrawable) this.a.getForeground()).setDrawable(drawable);
        } else {
            this.a.setForeground(B(drawable));
        }
    }

    private Drawable h() {
        this.q = new i(this.m);
        return new RippleDrawable(this.k, null, this.q);
    }

    private void i0() {
        Drawable drawable = this.o;
        if (drawable != null) {
            ((RippleDrawable) drawable).setColor(this.k);
        }
    }

    private Drawable r() {
        if (this.o == null) {
            this.o = h();
        }
        if (this.p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.o, this.d, this.j});
            this.p = layerDrawable;
            layerDrawable.setId(2, g.mtrl_card_checked_layer_id);
        }
        return this.p;
    }

    private float t() {
        return (this.a.getPreventCornerOverlap() && this.a.getUseCompatPadding()) ? (float) ((1.0d - y) * ((double) this.a.getCardViewRadius())) : BitmapDescriptorFactory.HUE_RED;
    }

    Rect A() {
        return this.b;
    }

    boolean C() {
        return this.r;
    }

    boolean D() {
        return this.s;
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
    void G(TypedArray typedArray) {
        ColorStateList colorStateListA = db0.c.a(this.a.getContext(), typedArray, qa0.m.MaterialCardView_strokeColor);
        this.n = colorStateListA;
        if (colorStateListA == null) {
            this.n = ColorStateList.valueOf(-1);
        }
        this.h = typedArray.getDimensionPixelSize(qa0.m.MaterialCardView_strokeWidth, 0);
        boolean z2 = typedArray.getBoolean(qa0.m.MaterialCardView_android_checkable, false);
        this.s = z2;
        this.a.setLongClickable(z2);
        this.l = db0.c.a(this.a.getContext(), typedArray, qa0.m.MaterialCardView_checkedIconTint);
        O(db0.c.d(this.a.getContext(), typedArray, qa0.m.MaterialCardView_checkedIcon));
        R(typedArray.getDimensionPixelSize(qa0.m.MaterialCardView_checkedIconSize, 0));
        Q(typedArray.getDimensionPixelSize(qa0.m.MaterialCardView_checkedIconMargin, 0));
        this.g = typedArray.getInteger(qa0.m.MaterialCardView_checkedIconGravity, MaterialCardView.CHECKED_ICON_GRAVITY_TOP_END);
        ColorStateList colorStateListA2 = db0.c.a(this.a.getContext(), typedArray, qa0.m.MaterialCardView_rippleColor);
        this.k = colorStateListA2;
        if (colorStateListA2 == null) {
            this.k = ColorStateList.valueOf(wa0.a.d(this.a, i.a.colorControlHighlight));
        }
        K(db0.c.a(this.a.getContext(), typedArray, qa0.m.MaterialCardView_cardForegroundColor));
        i0();
        f0();
        j0();
        this.a.setBackgroundInternal(B(this.c));
        Drawable drawableR = c0() ? r() : this.d;
        this.i = drawableR;
        this.a.setForeground(B(drawableR));
    }

    void H(int i, int i2) {
        int iCeil;
        int iCeil2;
        int i3;
        int i4;
        if (this.p != null) {
            if (this.a.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(f() * 2.0f);
                iCeil2 = (int) Math.ceil(e() * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i5 = F() ? ((i - this.e) - this.f) - iCeil2 : this.e;
            int i6 = E() ? this.e : ((i2 - this.e) - this.f) - iCeil;
            int i7 = F() ? this.e : ((i - this.e) - this.f) - iCeil2;
            int i8 = E() ? ((i2 - this.e) - this.f) - iCeil : this.e;
            if (this.a.getLayoutDirection() == 1) {
                i4 = i7;
                i3 = i5;
            } else {
                i3 = i7;
                i4 = i5;
            }
            this.p.setLayerInset(2, i4, i8, i3, i6);
        }
    }

    void I(boolean z2) {
        this.r = z2;
    }

    void J(ColorStateList colorStateList) {
        this.c.i0(colorStateList);
    }

    void K(ColorStateList colorStateList) {
        i iVar = this.d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        iVar.i0(colorStateList);
    }

    void L(boolean z2) {
        this.s = z2;
    }

    public void M(boolean z2) {
        N(z2, false);
    }

    public void N(boolean z2, boolean z3) {
        Drawable drawable = this.j;
        if (drawable != null) {
            if (z3) {
                b(z2);
            } else {
                drawable.setAlpha(z2 ? 255 : 0);
                this.x = z2 ? 1.0f : BitmapDescriptorFactory.HUE_RED;
            }
        }
    }

    void O(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = n4.a.r(drawable).mutate();
            this.j = drawableMutate;
            drawableMutate.setTintList(this.l);
            M(this.a.isChecked());
        } else {
            this.j = z;
        }
        LayerDrawable layerDrawable = this.p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(g.mtrl_card_checked_layer_id, this.j);
        }
    }

    void P(int i) {
        this.g = i;
        H(this.a.getMeasuredWidth(), this.a.getMeasuredHeight());
    }

    void Q(int i) {
        this.e = i;
    }

    void R(int i) {
        this.f = i;
    }

    void S(ColorStateList colorStateList) {
        this.l = colorStateList;
        Drawable drawable = this.j;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
    }

    void T(float f) {
        W(this.m.x(f));
        this.i.invalidateSelf();
        if (b0() || a0()) {
            e0();
        }
        if (b0()) {
            h0();
        }
    }

    void U(float f) {
        this.c.j0(f);
        i iVar = this.d;
        if (iVar != null) {
            iVar.j0(f);
        }
        i iVar2 = this.q;
        if (iVar2 != null) {
            iVar2.j0(f);
        }
    }

    void V(ColorStateList colorStateList) {
        this.k = colorStateList;
        i0();
    }

    void W(n nVar) {
        this.m = nVar;
        this.c.setShapeAppearanceModel(nVar);
        i iVar = this.c;
        iVar.n0(!iVar.Z());
        i iVar2 = this.d;
        if (iVar2 != null) {
            iVar2.setShapeAppearanceModel(nVar);
        }
        i iVar3 = this.q;
        if (iVar3 != null) {
            iVar3.setShapeAppearanceModel(nVar);
        }
    }

    void X(ColorStateList colorStateList) {
        if (this.n == colorStateList) {
            return;
        }
        this.n = colorStateList;
        j0();
    }

    void Y(int i) {
        if (i == this.h) {
            return;
        }
        this.h = i;
        j0();
    }

    void Z(int i, int i2, int i3, int i4) {
        this.b.set(i, i2, i3, i4);
        e0();
    }

    public void b(boolean z2) {
        float f = z2 ? 1.0f : BitmapDescriptorFactory.HUE_RED;
        float f2 = z2 ? 1.0f - this.x : this.x;
        ValueAnimator valueAnimator = this.t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.t = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.x, f);
        this.t = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.card.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                b.a(this.a, valueAnimator2);
            }
        });
        this.t.setInterpolator(this.u);
        this.t.setDuration((long) ((z2 ? this.v : this.w) * f2));
        this.t.start();
    }

    void d0() {
        Drawable drawable = this.i;
        Drawable drawableR = c0() ? r() : this.d;
        this.i = drawableR;
        if (drawable != drawableR) {
            g0(drawableR);
        }
    }

    void e0() {
        int iC = (int) (((a0() || b0()) ? c() : BitmapDescriptorFactory.HUE_RED) - t());
        MaterialCardView materialCardView = this.a;
        Rect rect = this.b;
        materialCardView.setAncestorContentPadding(rect.left + iC, rect.top + iC, rect.right + iC, rect.bottom + iC);
    }

    void f0() {
        this.c.h0(this.a.getCardElevation());
    }

    void h0() {
        if (!C()) {
            this.a.setBackgroundInternal(B(this.c));
        }
        this.a.setForeground(B(this.i));
    }

    void i() {
        Drawable drawable = this.o;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i = bounds.bottom;
            this.o.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
            this.o.setBounds(bounds.left, bounds.top, bounds.right, i);
        }
    }

    i j() {
        return this.c;
    }

    void j0() {
        this.d.t0(this.h, this.n);
    }

    ColorStateList k() {
        return this.c.D();
    }

    ColorStateList l() {
        return this.d.D();
    }

    Drawable m() {
        return this.j;
    }

    int n() {
        return this.g;
    }

    int o() {
        return this.e;
    }

    int p() {
        return this.f;
    }

    ColorStateList q() {
        return this.l;
    }

    float s() {
        return this.c.P();
    }

    float u() {
        return this.c.E();
    }

    ColorStateList v() {
        return this.k;
    }

    n w() {
        return this.m;
    }

    int x() {
        ColorStateList colorStateList = this.n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    ColorStateList y() {
        return this.n;
    }

    int z() {
        return this.h;
    }
}
