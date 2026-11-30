package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.internal.o;
import gb0.i;
import gb0.n;
import gb0.q;
import gb0.s;
import n5.j;
import qa0.m;

/* JADX INFO: loaded from: classes30.dex */
class d {
    private final MaterialButton a;
    private n b;
    private s c;
    private j d;
    private i.d e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private PorterDuff.Mode l;
    private ColorStateList m;
    private ColorStateList n;
    private ColorStateList o;
    private Drawable p;
    private boolean t;
    private LayerDrawable v;
    private int w;
    private boolean q = false;
    private boolean r = false;
    private boolean s = false;
    private boolean u = true;

    d(MaterialButton materialButton, n nVar) {
        this.a = materialButton;
        this.b = nVar;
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
    private void L(int i, int i2) {
        int paddingStart = this.a.getPaddingStart();
        int paddingTop = this.a.getPaddingTop();
        int paddingEnd = this.a.getPaddingEnd();
        int paddingBottom = this.a.getPaddingBottom();
        int i3 = this.h;
        int i4 = this.i;
        this.i = i2;
        this.h = i;
        if (!this.r) {
            M();
        }
        this.a.setPaddingRelative(paddingStart, (paddingTop + i) - i3, paddingEnd, (paddingBottom + i2) - i4);
    }

    private void M() {
        this.a.setInternalBackground(a());
        i iVarG = g();
        if (iVarG != null) {
            iVarG.h0(this.w);
            iVarG.setState(this.a.getDrawableState());
        }
    }

    private void N() {
        i iVarG = g();
        if (iVarG != null) {
            s sVar = this.c;
            if (sVar != null) {
                iVarG.r0(sVar);
            } else {
                iVarG.setShapeAppearanceModel(this.b);
            }
            j jVar = this.d;
            if (jVar != null) {
                iVarG.g0(jVar);
            }
        }
        i iVarP = p();
        if (iVarP != null) {
            s sVar2 = this.c;
            if (sVar2 != null) {
                iVarP.r0(sVar2);
            } else {
                iVarP.setShapeAppearanceModel(this.b);
            }
            j jVar2 = this.d;
            if (jVar2 != null) {
                iVarP.g0(jVar2);
            }
        }
        q qVarF = f();
        if (qVarF != null) {
            qVarF.setShapeAppearanceModel(this.b);
            if (qVarF instanceof i) {
                i iVar = (i) qVarF;
                s sVar3 = this.c;
                if (sVar3 != null) {
                    iVar.r0(sVar3);
                }
                j jVar3 = this.d;
                if (jVar3 != null) {
                    iVar.g0(jVar3);
                }
            }
        }
    }

    private void O() {
        i iVarG = g();
        i iVarP = p();
        if (iVarG != null) {
            iVarG.t0(this.k, this.n);
            if (iVarP != null) {
                iVarP.s0(this.k, this.q ? wa0.a.d(this.a, qa0.c.colorSurface) : 0);
            }
        }
    }

    private InsetDrawable P(Drawable drawable) {
        return new InsetDrawable(drawable, this.f, this.h, this.g, this.i);
    }

    private Drawable a() {
        i iVar = new i(this.b);
        s sVar = this.c;
        if (sVar != null) {
            iVar.r0(sVar);
        }
        j jVar = this.d;
        if (jVar != null) {
            iVar.g0(jVar);
        }
        i.d dVar = this.e;
        if (dVar != null) {
            iVar.k0(dVar);
        }
        iVar.W(this.a.getContext());
        iVar.setTintList(this.m);
        PorterDuff.Mode mode = this.l;
        if (mode != null) {
            iVar.setTintMode(mode);
        }
        iVar.t0(this.k, this.n);
        i iVar2 = new i(this.b);
        s sVar2 = this.c;
        if (sVar2 != null) {
            iVar2.r0(sVar2);
        }
        j jVar2 = this.d;
        if (jVar2 != null) {
            iVar2.g0(jVar2);
        }
        iVar2.setTint(0);
        iVar2.s0(this.k, this.q ? wa0.a.d(this.a, qa0.c.colorSurface) : 0);
        i iVar3 = new i(this.b);
        this.p = iVar3;
        s sVar3 = this.c;
        if (sVar3 != null) {
            iVar3.r0(sVar3);
        }
        j jVar3 = this.d;
        if (jVar3 != null) {
            ((i) this.p).g0(jVar3);
        }
        this.p.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(eb0.a.d(this.o), P(new LayerDrawable(new Drawable[]{iVar2, iVar})), this.p);
        this.v = rippleDrawable;
        return rippleDrawable;
    }

    private i h(boolean z) {
        LayerDrawable layerDrawable = this.v;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (i) ((LayerDrawable) ((InsetDrawable) this.v.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    private i p() {
        return h(true);
    }

    public void A(int i) {
        L(this.h, i);
    }

    public void B(int i) {
        L(i, this.i);
    }

    void C(ColorStateList colorStateList) {
        if (this.o != colorStateList) {
            this.o = colorStateList;
            if (this.a.getBackground() instanceof RippleDrawable) {
                ((RippleDrawable) this.a.getBackground()).setColor(eb0.a.d(colorStateList));
            }
        }
    }

    void D(n nVar) {
        this.b = nVar;
        this.c = null;
        N();
    }

    void E(boolean z) {
        this.q = z;
        O();
    }

    void F(s sVar) {
        this.c = sVar;
        N();
    }

    void G(ColorStateList colorStateList) {
        if (this.n != colorStateList) {
            this.n = colorStateList;
            O();
        }
    }

    void H(int i) {
        if (this.k != i) {
            this.k = i;
            O();
        }
    }

    void I(ColorStateList colorStateList) {
        if (this.m != colorStateList) {
            this.m = colorStateList;
            if (g() != null) {
                g().setTintList(this.m);
            }
        }
    }

    void J(PorterDuff.Mode mode) {
        if (this.l != mode) {
            this.l = mode;
            if (g() == null || this.l == null) {
                return;
            }
            g().setTintMode(this.l);
        }
    }

    void K(boolean z) {
        this.u = z;
    }

    int b() {
        return this.j;
    }

    j c() {
        return this.d;
    }

    public int d() {
        return this.i;
    }

    public int e() {
        return this.h;
    }

    public q f() {
        LayerDrawable layerDrawable = this.v;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.v.getNumberOfLayers() > 2 ? (q) this.v.getDrawable(2) : (q) this.v.getDrawable(1);
    }

    i g() {
        return h(false);
    }

    ColorStateList i() {
        return this.o;
    }

    n j() {
        return this.b;
    }

    s k() {
        return this.c;
    }

    ColorStateList l() {
        return this.n;
    }

    int m() {
        return this.k;
    }

    ColorStateList n() {
        return this.m;
    }

    PorterDuff.Mode o() {
        return this.l;
    }

    boolean q() {
        return this.r;
    }

    boolean r() {
        return this.t;
    }

    boolean s() {
        return this.u;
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
    void t(TypedArray typedArray) {
        this.f = typedArray.getDimensionPixelOffset(m.MaterialButton_android_insetLeft, 0);
        this.g = typedArray.getDimensionPixelOffset(m.MaterialButton_android_insetRight, 0);
        this.h = typedArray.getDimensionPixelOffset(m.MaterialButton_android_insetTop, 0);
        this.i = typedArray.getDimensionPixelOffset(m.MaterialButton_android_insetBottom, 0);
        if (typedArray.hasValue(m.MaterialButton_cornerRadius)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(m.MaterialButton_cornerRadius, -1);
            this.j = dimensionPixelSize;
            D(this.b.x(dimensionPixelSize));
            this.s = true;
        }
        this.k = typedArray.getDimensionPixelSize(m.MaterialButton_strokeWidth, 0);
        this.l = o.j(typedArray.getInt(m.MaterialButton_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.m = db0.c.a(this.a.getContext(), typedArray, m.MaterialButton_backgroundTint);
        this.n = db0.c.a(this.a.getContext(), typedArray, m.MaterialButton_strokeColor);
        this.o = db0.c.a(this.a.getContext(), typedArray, m.MaterialButton_rippleColor);
        this.t = typedArray.getBoolean(m.MaterialButton_android_checkable, false);
        this.w = typedArray.getDimensionPixelSize(m.MaterialButton_elevation, 0);
        this.u = typedArray.getBoolean(m.MaterialButton_toggleCheckedStateOnClick, true);
        int paddingStart = this.a.getPaddingStart();
        int paddingTop = this.a.getPaddingTop();
        int paddingEnd = this.a.getPaddingEnd();
        int paddingBottom = this.a.getPaddingBottom();
        if (typedArray.hasValue(m.MaterialButton_android_background)) {
            v();
        } else {
            M();
        }
        this.a.setPaddingRelative(paddingStart + this.f, paddingTop + this.h, paddingEnd + this.g, paddingBottom + this.i);
    }

    void u(int i) {
        if (g() != null) {
            g().setTint(i);
        }
    }

    void v() {
        this.r = true;
        this.a.setSupportBackgroundTintList(this.m);
        this.a.setSupportBackgroundTintMode(this.l);
    }

    void w(boolean z) {
        this.t = z;
    }

    void x(int i) {
        if (this.s && this.j == i) {
            return;
        }
        this.j = i;
        this.s = true;
        D(this.b.x(i));
    }

    void y(i.d dVar) {
        this.e = dVar;
        i iVarG = g();
        if (iVarG != null) {
            iVarG.k0(dVar);
        }
    }

    void z(j jVar) {
        this.d = jVar;
        if (this.c != null) {
            N();
        }
    }
}
