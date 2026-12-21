package com.google.android.material.chip;

import X4.h;
import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.k;
import com.google.android.material.internal.m;
import com.google.android.material.internal.o;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p015b0.e;
import p151l5.c;
import p151l5.d;
import p164m5.b;
import p189o5.g;

/* JADX INFO: compiled from: ChipDrawable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a extends g implements Drawable.Callback, k.b {

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private static final int[] f30818c1 = {R.attr.state_enabled};

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private static final ShapeDrawable f30819d1 = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ColorStateList f30820A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private final Paint f30821A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private float f30822B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private final Paint f30823B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private float f30824C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private final Paint.FontMetrics f30825C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private ColorStateList f30826D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private final RectF f30827D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private float f30828E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private final PointF f30829E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private ColorStateList f30830F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private final Path f30831F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private CharSequence f30832G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private final k f30833G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f30834H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private int f30835H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private Drawable f30836I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private int f30837I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private ColorStateList f30838J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private int f30839J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private int f30840K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private int f30841L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private int f30842M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private boolean f30843N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private int f30844O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private int f30845P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private ColorFilter f30846Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private PorterDuffColorFilter f30847R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private ColorStateList f30848S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private PorterDuff.Mode f30849T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private int[] f30850U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private float f30851V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private boolean f30852V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f30853W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private ColorStateList f30854W0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f30855X;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private WeakReference<InterfaceC0295a> f30856X0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private Drawable f30857Y;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    private TextUtils.TruncateAt f30858Y0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private Drawable f30859Z;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    private boolean f30860Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private int f30861a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f30862b1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ColorStateList f30863i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private float f30864j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private CharSequence f30865k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f30866l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f30867m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private Drawable f30868n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private ColorStateList f30869o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private h f30870p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private h f30871q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private float f30872r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private float f30873s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private float f30874t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private float f30875u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private float f30876v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private float f30877w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private float f30878x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private float f30879y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ColorStateList f30880z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private final Context f30881z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChipDrawable.java */
    public interface InterfaceC0295a {
        void a();
    }

    private a(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f30824C = -1.0f;
        this.f30821A0 = new Paint(1);
        this.f30825C0 = new Paint.FontMetrics();
        this.f30827D0 = new RectF();
        this.f30829E0 = new PointF();
        this.f30831F0 = new Path();
        this.f30845P0 = 255;
        this.f30849T0 = PorterDuff.Mode.SRC_IN;
        this.f30856X0 = new WeakReference<>(null);
        O(context);
        this.f30881z0 = context;
        k kVar = new k(this);
        this.f30833G0 = kVar;
        this.f30832G = "";
        kVar.e().density = context.getResources().getDisplayMetrics().density;
        this.f30823B0 = null;
        int[] iArr = f30818c1;
        setState(iArr);
        n2(iArr);
        this.f30860Z0 = true;
        if (b.f47803a) {
            f30819d1.setTint(-1);
        }
    }

    private void A0(Canvas canvas, Rect rect) {
        if (P2()) {
            n0(rect, this.f30827D0);
            RectF rectF = this.f30827D0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f30836I.setBounds(0, 0, (int) this.f30827D0.width(), (int) this.f30827D0.height());
            this.f30836I.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private void B0(Canvas canvas, Rect rect) {
        if (this.f30828E <= 0.0f || this.f30862b1) {
            return;
        }
        this.f30821A0.setColor(this.f30840K0);
        this.f30821A0.setStyle(Paint.Style.STROKE);
        if (!this.f30862b1) {
            this.f30821A0.setColorFilter(n1());
        }
        RectF rectF = this.f30827D0;
        float f10 = rect.left;
        float f11 = this.f30828E;
        rectF.set(f10 + (f11 / 2.0f), rect.top + (f11 / 2.0f), rect.right - (f11 / 2.0f), rect.bottom - (f11 / 2.0f));
        float f12 = this.f30824C - (this.f30828E / 2.0f);
        canvas.drawRoundRect(this.f30827D0, f12, f12, this.f30821A0);
    }

    private void C0(Canvas canvas, Rect rect) {
        if (this.f30862b1) {
            return;
        }
        this.f30821A0.setColor(this.f30835H0);
        this.f30821A0.setStyle(Paint.Style.FILL);
        this.f30827D0.set(rect);
        canvas.drawRoundRect(this.f30827D0, K0(), K0(), this.f30821A0);
    }

    private void D0(Canvas canvas, Rect rect) {
        if (Q2()) {
            q0(rect, this.f30827D0);
            RectF rectF = this.f30827D0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f30857Y.setBounds(0, 0, (int) this.f30827D0.width(), (int) this.f30827D0.height());
            if (b.f47803a) {
                this.f30859Z.setBounds(this.f30857Y.getBounds());
                this.f30859Z.jumpToCurrentState();
                this.f30859Z.draw(canvas);
            } else {
                this.f30857Y.draw(canvas);
            }
            canvas.translate(-f10, -f11);
        }
    }

    private void E0(Canvas canvas, Rect rect) {
        this.f30821A0.setColor(this.f30841L0);
        this.f30821A0.setStyle(Paint.Style.FILL);
        this.f30827D0.set(rect);
        if (!this.f30862b1) {
            canvas.drawRoundRect(this.f30827D0, K0(), K0(), this.f30821A0);
        } else {
            h(new RectF(rect), this.f30831F0);
            super.p(canvas, this.f30821A0, this.f30831F0, u());
        }
    }

    private void F0(Canvas canvas, Rect rect) {
        Canvas canvas2;
        Paint paint = this.f30823B0;
        if (paint != null) {
            paint.setColor(e.j(-16777216, 127));
            canvas.drawRect(rect, this.f30823B0);
            if (P2() || O2()) {
                n0(rect, this.f30827D0);
                canvas.drawRect(this.f30827D0, this.f30823B0);
            }
            if (this.f30832G != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f30823B0);
            } else {
                canvas2 = canvas;
            }
            if (Q2()) {
                q0(rect, this.f30827D0);
                canvas2.drawRect(this.f30827D0, this.f30823B0);
            }
            this.f30823B0.setColor(e.j(-65536, 127));
            p0(rect, this.f30827D0);
            canvas2.drawRect(this.f30827D0, this.f30823B0);
            this.f30823B0.setColor(e.j(-16711936, 127));
            r0(rect, this.f30827D0);
            canvas2.drawRect(this.f30827D0, this.f30823B0);
        }
    }

    private void G0(Canvas canvas, Rect rect) {
        if (this.f30832G != null) {
            Paint.Align alignV0 = v0(rect, this.f30829E0);
            t0(rect, this.f30827D0);
            if (this.f30833G0.d() != null) {
                this.f30833G0.e().drawableState = getState();
                this.f30833G0.j(this.f30881z0);
            }
            this.f30833G0.e().setTextAlign(alignV0);
            int iSave = 0;
            boolean z10 = Math.round(this.f30833G0.f(j1().toString())) > Math.round(this.f30827D0.width());
            if (z10) {
                iSave = canvas.save();
                canvas.clipRect(this.f30827D0);
            }
            CharSequence charSequenceEllipsize = this.f30832G;
            if (z10 && this.f30858Y0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f30833G0.e(), this.f30827D0.width(), this.f30858Y0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.f30829E0;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.f30833G0.e());
            if (z10) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private boolean O2() {
        return this.f30867m0 && this.f30868n0 != null && this.f30843N0;
    }

    private boolean P2() {
        return this.f30834H && this.f30836I != null;
    }

    private boolean Q2() {
        return this.f30855X && this.f30857Y != null;
    }

    private void R2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void S2() {
        this.f30854W0 = this.f30852V0 ? b.d(this.f30830F) : null;
    }

    @TargetApi(21)
    private void T2() {
        this.f30859Z = new RippleDrawable(b.d(h1()), this.f30857Y, f30819d1);
    }

    private float b1() {
        Drawable drawable = this.f30843N0 ? this.f30868n0 : this.f30836I;
        float f10 = this.f30851V;
        if (f10 > 0.0f || drawable == null) {
            return f10;
        }
        float fCeil = (float) Math.ceil(o.b(this.f30881z0, 24));
        return ((float) drawable.getIntrinsicHeight()) <= fCeil ? drawable.getIntrinsicHeight() : fCeil;
    }

    private float c1() {
        Drawable drawable = this.f30843N0 ? this.f30868n0 : this.f30836I;
        float f10 = this.f30851V;
        return (f10 > 0.0f || drawable == null) ? f10 : drawable.getIntrinsicWidth();
    }

    private void d2(ColorStateList colorStateList) {
        if (this.f30880z != colorStateList) {
            this.f30880z = colorStateList;
            onStateChange(getState());
        }
    }

    private void m0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        p028c0.a.g(drawable, p028c0.a.b(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f30857Y) {
            if (drawable.isStateful()) {
                drawable.setState(Y0());
            }
            p028c0.a.i(drawable, this.f30863i0);
            return;
        }
        Drawable drawable2 = this.f30836I;
        if (drawable == drawable2 && this.f30853W) {
            p028c0.a.i(drawable2, this.f30838J);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    private void n0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (P2() || O2()) {
            float f10 = this.f30872r0 + this.f30873s0;
            float fC1 = c1();
            if (p028c0.a.b(this) == 0) {
                float f11 = rect.left + f10;
                rectF.left = f11;
                rectF.right = f11 + fC1;
            } else {
                float f12 = rect.right - f10;
                rectF.right = f12;
                rectF.left = f12 - fC1;
            }
            float fB1 = b1();
            float fExactCenterY = rect.exactCenterY() - (fB1 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fB1;
        }
    }

    private ColorFilter n1() {
        ColorFilter colorFilter = this.f30846Q0;
        return colorFilter != null ? colorFilter : this.f30847R0;
    }

    private void p0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (Q2()) {
            float f10 = this.f30879y0 + this.f30878x0 + this.f30864j0 + this.f30877w0 + this.f30876v0;
            if (p028c0.a.b(this) == 0) {
                rectF.right = rect.right - f10;
            } else {
                rectF.left = rect.left + f10;
            }
        }
    }

    private static boolean p1(int[] iArr, int i10) {
        if (iArr == null) {
            return false;
        }
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    private void q0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (Q2()) {
            float f10 = this.f30879y0 + this.f30878x0;
            if (p028c0.a.b(this) == 0) {
                float f11 = rect.right - f10;
                rectF.right = f11;
                rectF.left = f11 - this.f30864j0;
            } else {
                float f12 = rect.left + f10;
                rectF.left = f12;
                rectF.right = f12 + this.f30864j0;
            }
            float fExactCenterY = rect.exactCenterY();
            float f13 = this.f30864j0;
            float f14 = fExactCenterY - (f13 / 2.0f);
            rectF.top = f14;
            rectF.bottom = f14 + f13;
        }
    }

    private void r0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (Q2()) {
            float f10 = this.f30879y0 + this.f30878x0 + this.f30864j0 + this.f30877w0 + this.f30876v0;
            if (p028c0.a.b(this) == 0) {
                float f11 = rect.right;
                rectF.right = f11;
                rectF.left = f11 - f10;
            } else {
                int i10 = rect.left;
                rectF.left = i10;
                rectF.right = i10 + f10;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void t0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.f30832G != null) {
            float fO0 = this.f30872r0 + o0() + this.f30875u0;
            float fS0 = this.f30879y0 + s0() + this.f30876v0;
            if (p028c0.a.b(this) == 0) {
                rectF.left = rect.left + fO0;
                rectF.right = rect.right - fS0;
            } else {
                rectF.left = rect.left + fS0;
                rectF.right = rect.right - fO0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private static boolean t1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private float u0() {
        this.f30833G0.e().getFontMetrics(this.f30825C0);
        Paint.FontMetrics fontMetrics = this.f30825C0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private static boolean u1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private static boolean v1(d dVar) {
        return (dVar == null || dVar.i() == null || !dVar.i().isStateful()) ? false : true;
    }

    private boolean w0() {
        return this.f30867m0 && this.f30868n0 != null && this.f30866l0;
    }

    private void w1(AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayH = m.h(this.f30881z0, attributeSet, R$styleable.Chip, i10, i11, new int[0]);
        this.f30862b1 = typedArrayH.hasValue(R$styleable.Chip_shapeAppearance);
        d2(c.a(this.f30881z0, typedArrayH, R$styleable.Chip_chipSurfaceColor));
        H1(c.a(this.f30881z0, typedArrayH, R$styleable.Chip_chipBackgroundColor));
        V1(typedArrayH.getDimension(R$styleable.Chip_chipMinHeight, 0.0f));
        if (typedArrayH.hasValue(R$styleable.Chip_chipCornerRadius)) {
            J1(typedArrayH.getDimension(R$styleable.Chip_chipCornerRadius, 0.0f));
        }
        Z1(c.a(this.f30881z0, typedArrayH, R$styleable.Chip_chipStrokeColor));
        b2(typedArrayH.getDimension(R$styleable.Chip_chipStrokeWidth, 0.0f));
        A2(c.a(this.f30881z0, typedArrayH, R$styleable.Chip_rippleColor));
        F2(typedArrayH.getText(R$styleable.Chip_android_text));
        d dVarF = c.f(this.f30881z0, typedArrayH, R$styleable.Chip_android_textAppearance);
        dVarF.l(typedArrayH.getDimension(R$styleable.Chip_android_textSize, dVarF.j()));
        G2(dVarF);
        int i12 = typedArrayH.getInt(R$styleable.Chip_android_ellipsize, 0);
        if (i12 == 1) {
            s2(TextUtils.TruncateAt.START);
        } else if (i12 == 2) {
            s2(TextUtils.TruncateAt.MIDDLE);
        } else if (i12 == 3) {
            s2(TextUtils.TruncateAt.END);
        }
        U1(typedArrayH.getBoolean(R$styleable.Chip_chipIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            U1(typedArrayH.getBoolean(R$styleable.Chip_chipIconEnabled, false));
        }
        N1(c.d(this.f30881z0, typedArrayH, R$styleable.Chip_chipIcon));
        if (typedArrayH.hasValue(R$styleable.Chip_chipIconTint)) {
            R1(c.a(this.f30881z0, typedArrayH, R$styleable.Chip_chipIconTint));
        }
        P1(typedArrayH.getDimension(R$styleable.Chip_chipIconSize, -1.0f));
        q2(typedArrayH.getBoolean(R$styleable.Chip_closeIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            q2(typedArrayH.getBoolean(R$styleable.Chip_closeIconEnabled, false));
        }
        e2(c.d(this.f30881z0, typedArrayH, R$styleable.Chip_closeIcon));
        o2(c.a(this.f30881z0, typedArrayH, R$styleable.Chip_closeIconTint));
        j2(typedArrayH.getDimension(R$styleable.Chip_closeIconSize, 0.0f));
        z1(typedArrayH.getBoolean(R$styleable.Chip_android_checkable, false));
        G1(typedArrayH.getBoolean(R$styleable.Chip_checkedIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            G1(typedArrayH.getBoolean(R$styleable.Chip_checkedIconEnabled, false));
        }
        B1(c.d(this.f30881z0, typedArrayH, R$styleable.Chip_checkedIcon));
        if (typedArrayH.hasValue(R$styleable.Chip_checkedIconTint)) {
            D1(c.a(this.f30881z0, typedArrayH, R$styleable.Chip_checkedIconTint));
        }
        D2(h.b(this.f30881z0, typedArrayH, R$styleable.Chip_showMotionSpec));
        t2(h.b(this.f30881z0, typedArrayH, R$styleable.Chip_hideMotionSpec));
        X1(typedArrayH.getDimension(R$styleable.Chip_chipStartPadding, 0.0f));
        x2(typedArrayH.getDimension(R$styleable.Chip_iconStartPadding, 0.0f));
        v2(typedArrayH.getDimension(R$styleable.Chip_iconEndPadding, 0.0f));
        K2(typedArrayH.getDimension(R$styleable.Chip_textStartPadding, 0.0f));
        I2(typedArrayH.getDimension(R$styleable.Chip_textEndPadding, 0.0f));
        l2(typedArrayH.getDimension(R$styleable.Chip_closeIconStartPadding, 0.0f));
        g2(typedArrayH.getDimension(R$styleable.Chip_closeIconEndPadding, 0.0f));
        L1(typedArrayH.getDimension(R$styleable.Chip_chipEndPadding, 0.0f));
        z2(typedArrayH.getDimensionPixelSize(R$styleable.Chip_android_maxWidth, Integer.MAX_VALUE));
        typedArrayH.recycle();
    }

    public static a x0(Context context, AttributeSet attributeSet, int i10, int i11) {
        a aVar = new a(context, attributeSet, i10, i11);
        aVar.w1(attributeSet, i10, i11);
        return aVar;
    }

    private void y0(Canvas canvas, Rect rect) {
        if (O2()) {
            n0(rect, this.f30827D0);
            RectF rectF = this.f30827D0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f30868n0.setBounds(0, 0, (int) this.f30827D0.width(), (int) this.f30827D0.height());
            this.f30868n0.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private boolean y1(int[] iArr, int[] iArr2) {
        boolean z10;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f30880z;
        int iL = l(colorStateList != null ? colorStateList.getColorForState(iArr, this.f30835H0) : 0);
        boolean state = true;
        if (this.f30835H0 != iL) {
            this.f30835H0 = iL;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.f30820A;
        int iL2 = l(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f30837I0) : 0);
        if (this.f30837I0 != iL2) {
            this.f30837I0 = iL2;
            zOnStateChange = true;
        }
        int iG = p046d5.a.g(iL, iL2);
        if ((this.f30839J0 != iG) | (x() == null)) {
            this.f30839J0 = iG;
            Z(ColorStateList.valueOf(iG));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f30826D;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f30840K0) : 0;
        if (this.f30840K0 != colorForState) {
            this.f30840K0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.f30854W0 == null || !b.e(iArr)) ? 0 : this.f30854W0.getColorForState(iArr, this.f30841L0);
        if (this.f30841L0 != colorForState2) {
            this.f30841L0 = colorForState2;
            if (this.f30852V0) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.f30833G0.d() == null || this.f30833G0.d().i() == null) ? 0 : this.f30833G0.d().i().getColorForState(iArr, this.f30842M0);
        if (this.f30842M0 != colorForState3) {
            this.f30842M0 = colorForState3;
            zOnStateChange = true;
        }
        boolean z11 = p1(getState(), R.attr.state_checked) && this.f30866l0;
        if (this.f30843N0 == z11 || this.f30868n0 == null) {
            z10 = false;
        } else {
            float fO0 = o0();
            this.f30843N0 = z11;
            if (fO0 != o0()) {
                zOnStateChange = true;
                z10 = true;
            } else {
                z10 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.f30848S0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f30844O0) : 0;
        if (this.f30844O0 != colorForState4) {
            this.f30844O0 = colorForState4;
            this.f30847R0 = p072f5.a.b(this, this.f30848S0, this.f30849T0);
        } else {
            state = zOnStateChange;
        }
        if (u1(this.f30836I)) {
            state |= this.f30836I.setState(iArr);
        }
        if (u1(this.f30868n0)) {
            state |= this.f30868n0.setState(iArr);
        }
        if (u1(this.f30857Y)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f30857Y.setState(iArr3);
        }
        if (b.f47803a && u1(this.f30859Z)) {
            state |= this.f30859Z.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z10) {
            x1();
        }
        return state;
    }

    private void z0(Canvas canvas, Rect rect) {
        if (this.f30862b1) {
            return;
        }
        this.f30821A0.setColor(this.f30837I0);
        this.f30821A0.setStyle(Paint.Style.FILL);
        this.f30821A0.setColorFilter(n1());
        this.f30827D0.set(rect);
        canvas.drawRoundRect(this.f30827D0, K0(), K0(), this.f30821A0);
    }

    public void A1(int i10) {
        z1(this.f30881z0.getResources().getBoolean(i10));
    }

    public void A2(ColorStateList colorStateList) {
        if (this.f30830F != colorStateList) {
            this.f30830F = colorStateList;
            S2();
            onStateChange(getState());
        }
    }

    public void B1(Drawable drawable) {
        if (this.f30868n0 != drawable) {
            float fO0 = o0();
            this.f30868n0 = drawable;
            float fO1 = o0();
            R2(this.f30868n0);
            m0(this.f30868n0);
            invalidateSelf();
            if (fO0 != fO1) {
                x1();
            }
        }
    }

    public void B2(int i10) {
        A2(p053e.a.a(this.f30881z0, i10));
    }

    public void C1(int i10) {
        B1(p053e.a.b(this.f30881z0, i10));
    }

    void C2(boolean z10) {
        this.f30860Z0 = z10;
    }

    public void D1(ColorStateList colorStateList) {
        if (this.f30869o0 != colorStateList) {
            this.f30869o0 = colorStateList;
            if (w0()) {
                p028c0.a.i(this.f30868n0, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void D2(h hVar) {
        this.f30870p0 = hVar;
    }

    public void E1(int i10) {
        D1(p053e.a.a(this.f30881z0, i10));
    }

    public void E2(int i10) {
        D2(h.c(this.f30881z0, i10));
    }

    public void F1(int i10) {
        G1(this.f30881z0.getResources().getBoolean(i10));
    }

    public void F2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.f30832G, charSequence)) {
            return;
        }
        this.f30832G = charSequence;
        this.f30833G0.i(true);
        invalidateSelf();
        x1();
    }

    public void G1(boolean z10) {
        if (this.f30867m0 != z10) {
            boolean zO2 = O2();
            this.f30867m0 = z10;
            boolean zO3 = O2();
            if (zO2 != zO3) {
                if (zO3) {
                    m0(this.f30868n0);
                } else {
                    R2(this.f30868n0);
                }
                invalidateSelf();
                x1();
            }
        }
    }

    public void G2(d dVar) {
        this.f30833G0.h(dVar, this.f30881z0);
    }

    public Drawable H0() {
        return this.f30868n0;
    }

    public void H1(ColorStateList colorStateList) {
        if (this.f30820A != colorStateList) {
            this.f30820A = colorStateList;
            onStateChange(getState());
        }
    }

    public void H2(int i10) {
        G2(new d(this.f30881z0, i10));
    }

    public ColorStateList I0() {
        return this.f30869o0;
    }

    public void I1(int i10) {
        H1(p053e.a.a(this.f30881z0, i10));
    }

    public void I2(float f10) {
        if (this.f30876v0 != f10) {
            this.f30876v0 = f10;
            invalidateSelf();
            x1();
        }
    }

    public ColorStateList J0() {
        return this.f30820A;
    }

    @Deprecated
    public void J1(float f10) {
        if (this.f30824C != f10) {
            this.f30824C = f10;
            setShapeAppearanceModel(E().w(f10));
        }
    }

    public void J2(int i10) {
        I2(this.f30881z0.getResources().getDimension(i10));
    }

    public float K0() {
        return this.f30862b1 ? H() : this.f30824C;
    }

    @Deprecated
    public void K1(int i10) {
        J1(this.f30881z0.getResources().getDimension(i10));
    }

    public void K2(float f10) {
        if (this.f30875u0 != f10) {
            this.f30875u0 = f10;
            invalidateSelf();
            x1();
        }
    }

    public float L0() {
        return this.f30879y0;
    }

    public void L1(float f10) {
        if (this.f30879y0 != f10) {
            this.f30879y0 = f10;
            invalidateSelf();
            x1();
        }
    }

    public void L2(int i10) {
        K2(this.f30881z0.getResources().getDimension(i10));
    }

    public Drawable M0() {
        Drawable drawable = this.f30836I;
        if (drawable != null) {
            return p028c0.a.k(drawable);
        }
        return null;
    }

    public void M1(int i10) {
        L1(this.f30881z0.getResources().getDimension(i10));
    }

    public void M2(boolean z10) {
        if (this.f30852V0 != z10) {
            this.f30852V0 = z10;
            S2();
            onStateChange(getState());
        }
    }

    public float N0() {
        return this.f30851V;
    }

    public void N1(Drawable drawable) {
        Drawable drawableM0 = M0();
        if (drawableM0 != drawable) {
            float fO0 = o0();
            this.f30836I = drawable != null ? p028c0.a.l(drawable).mutate() : null;
            float fO1 = o0();
            R2(drawableM0);
            if (P2()) {
                m0(this.f30836I);
            }
            invalidateSelf();
            if (fO0 != fO1) {
                x1();
            }
        }
    }

    boolean N2() {
        return this.f30860Z0;
    }

    public ColorStateList O0() {
        return this.f30838J;
    }

    public void O1(int i10) {
        N1(p053e.a.b(this.f30881z0, i10));
    }

    public float P0() {
        return this.f30822B;
    }

    public void P1(float f10) {
        if (this.f30851V != f10) {
            float fO0 = o0();
            this.f30851V = f10;
            float fO1 = o0();
            invalidateSelf();
            if (fO0 != fO1) {
                x1();
            }
        }
    }

    public float Q0() {
        return this.f30872r0;
    }

    public void Q1(int i10) {
        P1(this.f30881z0.getResources().getDimension(i10));
    }

    public ColorStateList R0() {
        return this.f30826D;
    }

    public void R1(ColorStateList colorStateList) {
        this.f30853W = true;
        if (this.f30838J != colorStateList) {
            this.f30838J = colorStateList;
            if (P2()) {
                p028c0.a.i(this.f30836I, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float S0() {
        return this.f30828E;
    }

    public void S1(int i10) {
        R1(p053e.a.a(this.f30881z0, i10));
    }

    public Drawable T0() {
        Drawable drawable = this.f30857Y;
        if (drawable != null) {
            return p028c0.a.k(drawable);
        }
        return null;
    }

    public void T1(int i10) {
        U1(this.f30881z0.getResources().getBoolean(i10));
    }

    public CharSequence U0() {
        return this.f30865k0;
    }

    public void U1(boolean z10) {
        if (this.f30834H != z10) {
            boolean zP2 = P2();
            this.f30834H = z10;
            boolean zP3 = P2();
            if (zP2 != zP3) {
                if (zP3) {
                    m0(this.f30836I);
                } else {
                    R2(this.f30836I);
                }
                invalidateSelf();
                x1();
            }
        }
    }

    public float V0() {
        return this.f30878x0;
    }

    public void V1(float f10) {
        if (this.f30822B != f10) {
            this.f30822B = f10;
            invalidateSelf();
            x1();
        }
    }

    public float W0() {
        return this.f30864j0;
    }

    public void W1(int i10) {
        V1(this.f30881z0.getResources().getDimension(i10));
    }

    public float X0() {
        return this.f30877w0;
    }

    public void X1(float f10) {
        if (this.f30872r0 != f10) {
            this.f30872r0 = f10;
            invalidateSelf();
            x1();
        }
    }

    public int[] Y0() {
        return this.f30850U0;
    }

    public void Y1(int i10) {
        X1(this.f30881z0.getResources().getDimension(i10));
    }

    public ColorStateList Z0() {
        return this.f30863i0;
    }

    public void Z1(ColorStateList colorStateList) {
        if (this.f30826D != colorStateList) {
            this.f30826D = colorStateList;
            if (this.f30862b1) {
                h0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // com.google.android.material.internal.k.b
    public void a() {
        x1();
        invalidateSelf();
    }

    public void a1(RectF rectF) {
        r0(getBounds(), rectF);
    }

    public void a2(int i10) {
        Z1(p053e.a.a(this.f30881z0, i10));
    }

    public void b2(float f10) {
        if (this.f30828E != f10) {
            this.f30828E = f10;
            this.f30821A0.setStrokeWidth(f10);
            if (this.f30862b1) {
                super.i0(f10);
            }
            invalidateSelf();
        }
    }

    public void c2(int i10) {
        b2(this.f30881z0.getResources().getDimension(i10));
    }

    public TextUtils.TruncateAt d1() {
        return this.f30858Y0;
    }

    @Override // p189o5.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        int iA;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i10 = this.f30845P0;
        if (i10 < 255) {
            canvas2 = canvas;
            iA = Z4.a.a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i10);
        } else {
            canvas2 = canvas;
            iA = 0;
        }
        C0(canvas2, bounds);
        z0(canvas2, bounds);
        if (this.f30862b1) {
            super.draw(canvas2);
        }
        B0(canvas2, bounds);
        E0(canvas2, bounds);
        A0(canvas2, bounds);
        y0(canvas2, bounds);
        if (this.f30860Z0) {
            G0(canvas2, bounds);
        }
        D0(canvas2, bounds);
        F0(canvas2, bounds);
        if (this.f30845P0 < 255) {
            canvas2.restoreToCount(iA);
        }
    }

    public h e1() {
        return this.f30871q0;
    }

    public void e2(Drawable drawable) {
        Drawable drawableT0 = T0();
        if (drawableT0 != drawable) {
            float fS0 = s0();
            this.f30857Y = drawable != null ? p028c0.a.l(drawable).mutate() : null;
            if (b.f47803a) {
                T2();
            }
            float fS1 = s0();
            R2(drawableT0);
            if (Q2()) {
                m0(this.f30857Y);
            }
            invalidateSelf();
            if (fS0 != fS1) {
                x1();
            }
        }
    }

    public float f1() {
        return this.f30874t0;
    }

    public void f2(CharSequence charSequence) {
        if (this.f30865k0 != charSequence) {
            this.f30865k0 = p132k0.a.c().h(charSequence);
            invalidateSelf();
        }
    }

    public float g1() {
        return this.f30873s0;
    }

    public void g2(float f10) {
        if (this.f30878x0 != f10) {
            this.f30878x0 = f10;
            invalidateSelf();
            if (Q2()) {
                x1();
            }
        }
    }

    @Override // p189o5.g, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f30845P0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f30846Q0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f30822B;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f30872r0 + o0() + this.f30875u0 + this.f30833G0.f(j1().toString()) + this.f30876v0 + s0() + this.f30879y0), this.f30861a1);
    }

    @Override // p189o5.g, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // p189o5.g, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        Outline outline2;
        if (this.f30862b1) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f30824C);
        } else {
            outline.setRoundRect(bounds, this.f30824C);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    public ColorStateList h1() {
        return this.f30830F;
    }

    public void h2(int i10) {
        g2(this.f30881z0.getResources().getDimension(i10));
    }

    public h i1() {
        return this.f30870p0;
    }

    public void i2(int i10) {
        e2(p053e.a.b(this.f30881z0, i10));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // p189o5.g, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (t1(this.f30880z) || t1(this.f30820A) || t1(this.f30826D)) {
            return true;
        }
        return (this.f30852V0 && t1(this.f30854W0)) || v1(this.f30833G0.d()) || w0() || u1(this.f30836I) || u1(this.f30868n0) || t1(this.f30848S0);
    }

    public CharSequence j1() {
        return this.f30832G;
    }

    public void j2(float f10) {
        if (this.f30864j0 != f10) {
            this.f30864j0 = f10;
            invalidateSelf();
            if (Q2()) {
                x1();
            }
        }
    }

    public d k1() {
        return this.f30833G0.d();
    }

    public void k2(int i10) {
        j2(this.f30881z0.getResources().getDimension(i10));
    }

    public float l1() {
        return this.f30876v0;
    }

    public void l2(float f10) {
        if (this.f30877w0 != f10) {
            this.f30877w0 = f10;
            invalidateSelf();
            if (Q2()) {
                x1();
            }
        }
    }

    public float m1() {
        return this.f30875u0;
    }

    public void m2(int i10) {
        l2(this.f30881z0.getResources().getDimension(i10));
    }

    public boolean n2(int[] iArr) {
        if (Arrays.equals(this.f30850U0, iArr)) {
            return false;
        }
        this.f30850U0 = iArr;
        if (Q2()) {
            return y1(getState(), iArr);
        }
        return false;
    }

    float o0() {
        if (P2() || O2()) {
            return this.f30873s0 + c1() + this.f30874t0;
        }
        return 0.0f;
    }

    public boolean o1() {
        return this.f30852V0;
    }

    public void o2(ColorStateList colorStateList) {
        if (this.f30863i0 != colorStateList) {
            this.f30863i0 = colorStateList;
            if (Q2()) {
                p028c0.a.i(this.f30857Y, colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i10) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (P2()) {
            zOnLayoutDirectionChanged |= p028c0.a.g(this.f30836I, i10);
        }
        if (O2()) {
            zOnLayoutDirectionChanged |= p028c0.a.g(this.f30868n0, i10);
        }
        if (Q2()) {
            zOnLayoutDirectionChanged |= p028c0.a.g(this.f30857Y, i10);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        boolean zOnLevelChange = super.onLevelChange(i10);
        if (P2()) {
            zOnLevelChange |= this.f30836I.setLevel(i10);
        }
        if (O2()) {
            zOnLevelChange |= this.f30868n0.setLevel(i10);
        }
        if (Q2()) {
            zOnLevelChange |= this.f30857Y.setLevel(i10);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // p189o5.g, android.graphics.drawable.Drawable, com.google.android.material.internal.k.b
    public boolean onStateChange(int[] iArr) {
        if (this.f30862b1) {
            super.onStateChange(iArr);
        }
        return y1(iArr, Y0());
    }

    public void p2(int i10) {
        o2(p053e.a.a(this.f30881z0, i10));
    }

    public boolean q1() {
        return this.f30866l0;
    }

    public void q2(boolean z10) {
        if (this.f30855X != z10) {
            boolean zQ2 = Q2();
            this.f30855X = z10;
            boolean zQ3 = Q2();
            if (zQ2 != zQ3) {
                if (zQ3) {
                    m0(this.f30857Y);
                } else {
                    R2(this.f30857Y);
                }
                invalidateSelf();
                x1();
            }
        }
    }

    public boolean r1() {
        return u1(this.f30857Y);
    }

    public void r2(InterfaceC0295a interfaceC0295a) {
        this.f30856X0 = new WeakReference<>(interfaceC0295a);
    }

    float s0() {
        if (Q2()) {
            return this.f30877w0 + this.f30864j0 + this.f30878x0;
        }
        return 0.0f;
    }

    public boolean s1() {
        return this.f30855X;
    }

    public void s2(TextUtils.TruncateAt truncateAt) {
        this.f30858Y0 = truncateAt;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // p189o5.g, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f30845P0 != i10) {
            this.f30845P0 = i10;
            invalidateSelf();
        }
    }

    @Override // p189o5.g, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f30846Q0 != colorFilter) {
            this.f30846Q0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // p189o5.g, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f30848S0 != colorStateList) {
            this.f30848S0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // p189o5.g, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f30849T0 != mode) {
            this.f30849T0 = mode;
            this.f30847R0 = p072f5.a.b(this, this.f30848S0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (P2()) {
            visible |= this.f30836I.setVisible(z10, z11);
        }
        if (O2()) {
            visible |= this.f30868n0.setVisible(z10, z11);
        }
        if (Q2()) {
            visible |= this.f30857Y.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public void t2(h hVar) {
        this.f30871q0 = hVar;
    }

    public void u2(int i10) {
        t2(h.c(this.f30881z0, i10));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    Paint.Align v0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f30832G != null) {
            float fO0 = this.f30872r0 + o0() + this.f30875u0;
            if (p028c0.a.b(this) == 0) {
                pointF.x = rect.left + fO0;
            } else {
                pointF.x = rect.right - fO0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - u0();
        }
        return align;
    }

    public void v2(float f10) {
        if (this.f30874t0 != f10) {
            float fO0 = o0();
            this.f30874t0 = f10;
            float fO1 = o0();
            invalidateSelf();
            if (fO0 != fO1) {
                x1();
            }
        }
    }

    public void w2(int i10) {
        v2(this.f30881z0.getResources().getDimension(i10));
    }

    protected void x1() {
        InterfaceC0295a interfaceC0295a = this.f30856X0.get();
        if (interfaceC0295a != null) {
            interfaceC0295a.a();
        }
    }

    public void x2(float f10) {
        if (this.f30873s0 != f10) {
            float fO0 = o0();
            this.f30873s0 = f10;
            float fO1 = o0();
            invalidateSelf();
            if (fO0 != fO1) {
                x1();
            }
        }
    }

    public void y2(int i10) {
        x2(this.f30881z0.getResources().getDimension(i10));
    }

    public void z1(boolean z10) {
        if (this.f30866l0 != z10) {
            this.f30866l0 = z10;
            float fO0 = o0();
            if (!z10 && this.f30843N0) {
                this.f30843N0 = false;
            }
            float fO1 = o0();
            invalidateSelf();
            if (fO0 != fO1) {
                x1();
            }
        }
    }

    public void z2(int i10) {
        this.f30861a1 = i10;
    }
}
