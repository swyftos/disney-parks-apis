package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.R$attr;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.o;
import p151l5.c;
import p159m0.Q;
import p164m5.b;
import p189o5.g;
import p189o5.k;
import p189o5.n;

/* JADX INFO: compiled from: MaterialButtonHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final boolean f30728t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final boolean f30729u = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaterialButton f30730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f30731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f30732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f30733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f30735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f30736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f30737h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PorterDuff.Mode f30738i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f30739j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f30740k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ColorStateList f30741l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Drawable f30742m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f30743n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f30744o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f30745p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f30746q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private LayerDrawable f30747r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f30748s;

    a(MaterialButton materialButton, k kVar) {
        this.f30730a = materialButton;
        this.f30731b = kVar;
    }

    private void E(int i10, int i11) {
        int iD = Q.D(this.f30730a);
        int paddingTop = this.f30730a.getPaddingTop();
        int iC = Q.C(this.f30730a);
        int paddingBottom = this.f30730a.getPaddingBottom();
        int i12 = this.f30734e;
        int i13 = this.f30735f;
        this.f30735f = i11;
        this.f30734e = i10;
        if (!this.f30744o) {
            F();
        }
        Q.z0(this.f30730a, iD, (paddingTop + i10) - i12, iC, (paddingBottom + i11) - i13);
    }

    private void F() {
        this.f30730a.setInternalBackground(a());
        g gVarF = f();
        if (gVarF != null) {
            gVarF.Y(this.f30748s);
        }
    }

    private void G(k kVar) {
        if (f30729u && !this.f30744o) {
            int iD = Q.D(this.f30730a);
            int paddingTop = this.f30730a.getPaddingTop();
            int iC = Q.C(this.f30730a);
            int paddingBottom = this.f30730a.getPaddingBottom();
            F();
            Q.z0(this.f30730a, iD, paddingTop, iC, paddingBottom);
            return;
        }
        if (f() != null) {
            f().setShapeAppearanceModel(kVar);
        }
        if (n() != null) {
            n().setShapeAppearanceModel(kVar);
        }
        if (e() != null) {
            e().setShapeAppearanceModel(kVar);
        }
    }

    private void H() {
        g gVarF = f();
        g gVarN = n();
        if (gVarF != null) {
            gVarF.g0(this.f30737h, this.f30740k);
            if (gVarN != null) {
                gVarN.f0(this.f30737h, this.f30743n ? p046d5.a.d(this.f30730a, R$attr.colorSurface) : 0);
            }
        }
    }

    private InsetDrawable I(Drawable drawable) {
        return new InsetDrawable(drawable, this.f30732c, this.f30734e, this.f30733d, this.f30735f);
    }

    private Drawable a() {
        g gVar = new g(this.f30731b);
        gVar.O(this.f30730a.getContext());
        p028c0.a.i(gVar, this.f30739j);
        PorterDuff.Mode mode = this.f30738i;
        if (mode != null) {
            p028c0.a.j(gVar, mode);
        }
        gVar.g0(this.f30737h, this.f30740k);
        g gVar2 = new g(this.f30731b);
        gVar2.setTint(0);
        gVar2.f0(this.f30737h, this.f30743n ? p046d5.a.d(this.f30730a, R$attr.colorSurface) : 0);
        if (f30728t) {
            g gVar3 = new g(this.f30731b);
            this.f30742m = gVar3;
            p028c0.a.h(gVar3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(b.d(this.f30741l), I(new LayerDrawable(new Drawable[]{gVar2, gVar})), this.f30742m);
            this.f30747r = rippleDrawable;
            return rippleDrawable;
        }
        p164m5.a aVar = new p164m5.a(this.f30731b);
        this.f30742m = aVar;
        p028c0.a.i(aVar, b.d(this.f30741l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gVar2, gVar, this.f30742m});
        this.f30747r = layerDrawable;
        return I(layerDrawable);
    }

    private g g(boolean z10) {
        LayerDrawable layerDrawable = this.f30747r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return f30728t ? (g) ((LayerDrawable) ((InsetDrawable) this.f30747r.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0) : (g) this.f30747r.getDrawable(!z10 ? 1 : 0);
    }

    private g n() {
        return g(true);
    }

    void A(ColorStateList colorStateList) {
        if (this.f30740k != colorStateList) {
            this.f30740k = colorStateList;
            H();
        }
    }

    void B(int i10) {
        if (this.f30737h != i10) {
            this.f30737h = i10;
            H();
        }
    }

    void C(ColorStateList colorStateList) {
        if (this.f30739j != colorStateList) {
            this.f30739j = colorStateList;
            if (f() != null) {
                p028c0.a.i(f(), this.f30739j);
            }
        }
    }

    void D(PorterDuff.Mode mode) {
        if (this.f30738i != mode) {
            this.f30738i = mode;
            if (f() == null || this.f30738i == null) {
                return;
            }
            p028c0.a.j(f(), this.f30738i);
        }
    }

    int b() {
        return this.f30736g;
    }

    public int c() {
        return this.f30735f;
    }

    public int d() {
        return this.f30734e;
    }

    public n e() {
        LayerDrawable layerDrawable = this.f30747r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f30747r.getNumberOfLayers() > 2 ? (n) this.f30747r.getDrawable(2) : (n) this.f30747r.getDrawable(1);
    }

    g f() {
        return g(false);
    }

    ColorStateList h() {
        return this.f30741l;
    }

    k i() {
        return this.f30731b;
    }

    ColorStateList j() {
        return this.f30740k;
    }

    int k() {
        return this.f30737h;
    }

    ColorStateList l() {
        return this.f30739j;
    }

    PorterDuff.Mode m() {
        return this.f30738i;
    }

    boolean o() {
        return this.f30744o;
    }

    boolean p() {
        return this.f30746q;
    }

    void q(TypedArray typedArray) {
        this.f30732c = typedArray.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetLeft, 0);
        this.f30733d = typedArray.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetRight, 0);
        this.f30734e = typedArray.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetTop, 0);
        this.f30735f = typedArray.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetBottom, 0);
        if (typedArray.hasValue(R$styleable.MaterialButton_cornerRadius)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(R$styleable.MaterialButton_cornerRadius, -1);
            this.f30736g = dimensionPixelSize;
            y(this.f30731b.w(dimensionPixelSize));
            this.f30745p = true;
        }
        this.f30737h = typedArray.getDimensionPixelSize(R$styleable.MaterialButton_strokeWidth, 0);
        this.f30738i = o.f(typedArray.getInt(R$styleable.MaterialButton_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f30739j = c.a(this.f30730a.getContext(), typedArray, R$styleable.MaterialButton_backgroundTint);
        this.f30740k = c.a(this.f30730a.getContext(), typedArray, R$styleable.MaterialButton_strokeColor);
        this.f30741l = c.a(this.f30730a.getContext(), typedArray, R$styleable.MaterialButton_rippleColor);
        this.f30746q = typedArray.getBoolean(R$styleable.MaterialButton_android_checkable, false);
        this.f30748s = typedArray.getDimensionPixelSize(R$styleable.MaterialButton_elevation, 0);
        int iD = Q.D(this.f30730a);
        int paddingTop = this.f30730a.getPaddingTop();
        int iC = Q.C(this.f30730a);
        int paddingBottom = this.f30730a.getPaddingBottom();
        if (typedArray.hasValue(R$styleable.MaterialButton_android_background)) {
            s();
        } else {
            F();
        }
        Q.z0(this.f30730a, iD + this.f30732c, paddingTop + this.f30734e, iC + this.f30733d, paddingBottom + this.f30735f);
    }

    void r(int i10) {
        if (f() != null) {
            f().setTint(i10);
        }
    }

    void s() {
        this.f30744o = true;
        this.f30730a.setSupportBackgroundTintList(this.f30739j);
        this.f30730a.setSupportBackgroundTintMode(this.f30738i);
    }

    void t(boolean z10) {
        this.f30746q = z10;
    }

    void u(int i10) {
        if (this.f30745p && this.f30736g == i10) {
            return;
        }
        this.f30736g = i10;
        this.f30745p = true;
        y(this.f30731b.w(i10));
    }

    public void v(int i10) {
        E(this.f30734e, i10);
    }

    public void w(int i10) {
        E(i10, this.f30735f);
    }

    void x(ColorStateList colorStateList) {
        if (this.f30741l != colorStateList) {
            this.f30741l = colorStateList;
            boolean z10 = f30728t;
            if (z10 && (this.f30730a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f30730a.getBackground()).setColor(b.d(colorStateList));
            } else {
                if (z10 || !(this.f30730a.getBackground() instanceof p164m5.a)) {
                    return;
                }
                ((p164m5.a) this.f30730a.getBackground()).setTintList(b.d(colorStateList));
            }
        }
    }

    void y(k kVar) {
        this.f30731b = kVar;
        G(kVar);
    }

    void z(boolean z10) {
        this.f30743n = z10;
        H();
    }
}
