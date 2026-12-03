package com.google.android.material.chip;

import Y4.h;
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
import c0.e;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.k;
import com.google.android.material.internal.m;
import com.google.android.material.internal.o;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p034m5.c;
import p034m5.d;
import p037n5.b;
import p043p5.g;

/* JADX INFO: compiled from: ChipDrawable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a extends g implements Drawable.Callback, k.b {
    private static final int[] c1 = {R.attr.state_enabled};
    private static final ShapeDrawable d1 = new ShapeDrawable(new OvalShape());
    private ColorStateList A;
    private final Paint A0;
    private float B;
    private final Paint B0;
    private float C;
    private final Paint.FontMetrics C0;
    private ColorStateList D;
    private final RectF D0;
    private float E;
    private final PointF E0;
    private ColorStateList F;
    private final Path F0;
    private CharSequence G;
    private final k G0;
    private boolean H;
    private int H0;
    private Drawable I;
    private int I0;
    private ColorStateList J;
    private int J0;
    private int K0;
    private int L0;
    private int M0;
    private boolean N0;
    private int O0;
    private int P0;
    private ColorFilter Q0;
    private PorterDuffColorFilter R0;
    private ColorStateList S0;
    private PorterDuff.Mode T0;
    private int[] U0;
    private float V;
    private boolean V0;
    private boolean W;
    private ColorStateList W0;
    private boolean X;
    private WeakReference<InterfaceC0061a> X0;
    private Drawable Y;
    private TextUtils.TruncateAt Y0;
    private Drawable Z;
    private boolean Z0;
    private int a1;
    private boolean b1;
    private ColorStateList i0;
    private float j0;
    private CharSequence k0;
    private boolean l0;
    private boolean m0;
    private Drawable n0;
    private ColorStateList o0;
    private h p0;
    private h q0;
    private float r0;
    private float s0;
    private float t0;
    private float u0;
    private float v0;
    private float w0;
    private float x0;
    private float y0;
    private ColorStateList z;
    private final Context z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChipDrawable.java */
    public interface InterfaceC0061a {
        void a();
    }

    private a(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.C = -1.0f;
        this.A0 = new Paint(1);
        this.C0 = new Paint.FontMetrics();
        this.D0 = new RectF();
        this.E0 = new PointF();
        this.F0 = new Path();
        this.P0 = 255;
        this.T0 = PorterDuff.Mode.SRC_IN;
        this.X0 = new WeakReference<>(null);
        O(context);
        this.z0 = context;
        k kVar = new k(this);
        this.G0 = kVar;
        this.G = "";
        kVar.e().density = context.getResources().getDisplayMetrics().density;
        this.B0 = null;
        int[] iArr = c1;
        setState(iArr);
        n2(iArr);
        this.Z0 = true;
        if (b.a) {
            d1.setTint(-1);
        }
    }

    private void A0(Canvas canvas, Rect rect) {
        if (P2()) {
            n0(rect, this.D0);
            RectF rectF = this.D0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.I.setBounds(0, 0, (int) this.D0.width(), (int) this.D0.height());
            this.I.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    private void B0(Canvas canvas, Rect rect) {
        if (this.E <= 0.0f || this.b1) {
            return;
        }
        this.A0.setColor(this.K0);
        this.A0.setStyle(Paint.Style.STROKE);
        if (!this.b1) {
            this.A0.setColorFilter(n1());
        }
        RectF rectF = this.D0;
        float f = rect.left;
        float f2 = this.E;
        rectF.set(f + (f2 / 2.0f), rect.top + (f2 / 2.0f), rect.right - (f2 / 2.0f), rect.bottom - (f2 / 2.0f));
        float f3 = this.C - (this.E / 2.0f);
        canvas.drawRoundRect(this.D0, f3, f3, this.A0);
    }

    private void C0(Canvas canvas, Rect rect) {
        if (this.b1) {
            return;
        }
        this.A0.setColor(this.H0);
        this.A0.setStyle(Paint.Style.FILL);
        this.D0.set(rect);
        canvas.drawRoundRect(this.D0, K0(), K0(), this.A0);
    }

    private void D0(Canvas canvas, Rect rect) {
        if (Q2()) {
            q0(rect, this.D0);
            RectF rectF = this.D0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.Y.setBounds(0, 0, (int) this.D0.width(), (int) this.D0.height());
            if (b.a) {
                this.Z.setBounds(this.Y.getBounds());
                this.Z.jumpToCurrentState();
                this.Z.draw(canvas);
            } else {
                this.Y.draw(canvas);
            }
            canvas.translate(-f, -f2);
        }
    }

    private void E0(Canvas canvas, Rect rect) {
        this.A0.setColor(this.L0);
        this.A0.setStyle(Paint.Style.FILL);
        this.D0.set(rect);
        if (!this.b1) {
            canvas.drawRoundRect(this.D0, K0(), K0(), this.A0);
        } else {
            h(new RectF(rect), this.F0);
            super.p(canvas, this.A0, this.F0, u());
        }
    }

    private void F0(Canvas canvas, Rect rect) {
        Canvas canvas2;
        Paint paint = this.B0;
        if (paint != null) {
            paint.setColor(e.j(-16777216, 127));
            canvas.drawRect(rect, this.B0);
            if (P2() || O2()) {
                n0(rect, this.D0);
                canvas.drawRect(this.D0, this.B0);
            }
            if (this.G != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.B0);
            } else {
                canvas2 = canvas;
            }
            if (Q2()) {
                q0(rect, this.D0);
                canvas2.drawRect(this.D0, this.B0);
            }
            this.B0.setColor(e.j(-65536, 127));
            p0(rect, this.D0);
            canvas2.drawRect(this.D0, this.B0);
            this.B0.setColor(e.j(-16711936, 127));
            r0(rect, this.D0);
            canvas2.drawRect(this.D0, this.B0);
        }
    }

    private void G0(Canvas canvas, Rect rect) {
        if (this.G != null) {
            Paint.Align alignV0 = v0(rect, this.E0);
            t0(rect, this.D0);
            if (this.G0.d() != null) {
                this.G0.e().drawableState = getState();
                this.G0.j(this.z0);
            }
            this.G0.e().setTextAlign(alignV0);
            int iSave = 0;
            boolean z = Math.round(this.G0.f(j1().toString())) > Math.round(this.D0.width());
            if (z) {
                iSave = canvas.save();
                canvas.clipRect(this.D0);
            }
            CharSequence charSequenceEllipsize = this.G;
            if (z && this.Y0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.G0.e(), this.D0.width(), this.Y0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.E0;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.G0.e());
            if (z) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private boolean O2() {
        return this.m0 && this.n0 != null && this.N0;
    }

    private boolean P2() {
        return this.H && this.I != null;
    }

    private boolean Q2() {
        return this.X && this.Y != null;
    }

    private void R2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void S2() {
        this.W0 = this.V0 ? b.d(this.F) : null;
    }

    @TargetApi(21)
    private void T2() {
        this.Z = new RippleDrawable(b.d(h1()), this.Y, d1);
    }

    private float b1() {
        Drawable drawable = this.N0 ? this.n0 : this.I;
        float f = this.V;
        if (f > 0.0f || drawable == null) {
            return f;
        }
        float fCeil = (float) Math.ceil(o.b(this.z0, 24));
        return ((float) drawable.getIntrinsicHeight()) <= fCeil ? drawable.getIntrinsicHeight() : fCeil;
    }

    private float c1() {
        Drawable drawable = this.N0 ? this.n0 : this.I;
        float f = this.V;
        return (f > 0.0f || drawable == null) ? f : drawable.getIntrinsicWidth();
    }

    private void d2(ColorStateList colorStateList) {
        if (this.z != colorStateList) {
            this.z = colorStateList;
            onStateChange(getState());
        }
    }

    private void m0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        d0.a.g(drawable, d0.a.b(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.Y) {
            if (drawable.isStateful()) {
                drawable.setState(Y0());
            }
            d0.a.i(drawable, this.i0);
            return;
        }
        Drawable drawable2 = this.I;
        if (drawable == drawable2 && this.W) {
            d0.a.i(drawable2, this.J);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    private void n0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (P2() || O2()) {
            float f = this.r0 + this.s0;
            float fC1 = c1();
            if (d0.a.b(this) == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + fC1;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - fC1;
            }
            float fB1 = b1();
            float fExactCenterY = rect.exactCenterY() - (fB1 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fB1;
        }
    }

    private ColorFilter n1() {
        ColorFilter colorFilter = this.Q0;
        return colorFilter != null ? colorFilter : this.R0;
    }

    private void p0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (Q2()) {
            float f = this.y0 + this.x0 + this.j0 + this.w0 + this.v0;
            if (d0.a.b(this) == 0) {
                rectF.right = rect.right - f;
            } else {
                rectF.left = rect.left + f;
            }
        }
    }

    private static boolean p1(int[] iArr, int i) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    private void q0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (Q2()) {
            float f = this.y0 + this.x0;
            if (d0.a.b(this) == 0) {
                float f2 = rect.right - f;
                rectF.right = f2;
                rectF.left = f2 - this.j0;
            } else {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + this.j0;
            }
            float fExactCenterY = rect.exactCenterY();
            float f4 = this.j0;
            float f9 = fExactCenterY - (f4 / 2.0f);
            rectF.top = f9;
            rectF.bottom = f9 + f4;
        }
    }

    private void r0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (Q2()) {
            float f = this.y0 + this.x0 + this.j0 + this.w0 + this.v0;
            if (d0.a.b(this) == 0) {
                float f2 = rect.right;
                rectF.right = f2;
                rectF.left = f2 - f;
            } else {
                int i = rect.left;
                rectF.left = i;
                rectF.right = i + f;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void t0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.G != null) {
            float fO0 = this.r0 + o0() + this.u0;
            float fS0 = this.y0 + s0() + this.v0;
            if (d0.a.b(this) == 0) {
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
        this.G0.e().getFontMetrics(this.C0);
        Paint.FontMetrics fontMetrics = this.C0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private static boolean u1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private static boolean v1(d dVar) {
        return (dVar == null || dVar.i() == null || !dVar.i().isStateful()) ? false : true;
    }

    private boolean w0() {
        return this.m0 && this.n0 != null && this.l0;
    }

    private void w1(AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayH = m.h(this.z0, attributeSet, R$styleable.Chip, i, i2, new int[0]);
        this.b1 = typedArrayH.hasValue(R$styleable.Chip_shapeAppearance);
        d2(c.a(this.z0, typedArrayH, R$styleable.Chip_chipSurfaceColor));
        H1(c.a(this.z0, typedArrayH, R$styleable.Chip_chipBackgroundColor));
        V1(typedArrayH.getDimension(R$styleable.Chip_chipMinHeight, 0.0f));
        if (typedArrayH.hasValue(R$styleable.Chip_chipCornerRadius)) {
            J1(typedArrayH.getDimension(R$styleable.Chip_chipCornerRadius, 0.0f));
        }
        Z1(c.a(this.z0, typedArrayH, R$styleable.Chip_chipStrokeColor));
        b2(typedArrayH.getDimension(R$styleable.Chip_chipStrokeWidth, 0.0f));
        A2(c.a(this.z0, typedArrayH, R$styleable.Chip_rippleColor));
        F2(typedArrayH.getText(R$styleable.Chip_android_text));
        d dVarF = c.f(this.z0, typedArrayH, R$styleable.Chip_android_textAppearance);
        dVarF.l(typedArrayH.getDimension(R$styleable.Chip_android_textSize, dVarF.j()));
        G2(dVarF);
        int i3 = typedArrayH.getInt(R$styleable.Chip_android_ellipsize, 0);
        if (i3 == 1) {
            s2(TextUtils.TruncateAt.START);
        } else if (i3 == 2) {
            s2(TextUtils.TruncateAt.MIDDLE);
        } else if (i3 == 3) {
            s2(TextUtils.TruncateAt.END);
        }
        U1(typedArrayH.getBoolean(R$styleable.Chip_chipIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            U1(typedArrayH.getBoolean(R$styleable.Chip_chipIconEnabled, false));
        }
        N1(c.d(this.z0, typedArrayH, R$styleable.Chip_chipIcon));
        if (typedArrayH.hasValue(R$styleable.Chip_chipIconTint)) {
            R1(c.a(this.z0, typedArrayH, R$styleable.Chip_chipIconTint));
        }
        P1(typedArrayH.getDimension(R$styleable.Chip_chipIconSize, -1.0f));
        q2(typedArrayH.getBoolean(R$styleable.Chip_closeIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            q2(typedArrayH.getBoolean(R$styleable.Chip_closeIconEnabled, false));
        }
        e2(c.d(this.z0, typedArrayH, R$styleable.Chip_closeIcon));
        o2(c.a(this.z0, typedArrayH, R$styleable.Chip_closeIconTint));
        j2(typedArrayH.getDimension(R$styleable.Chip_closeIconSize, 0.0f));
        z1(typedArrayH.getBoolean(R$styleable.Chip_android_checkable, false));
        G1(typedArrayH.getBoolean(R$styleable.Chip_checkedIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            G1(typedArrayH.getBoolean(R$styleable.Chip_checkedIconEnabled, false));
        }
        B1(c.d(this.z0, typedArrayH, R$styleable.Chip_checkedIcon));
        if (typedArrayH.hasValue(R$styleable.Chip_checkedIconTint)) {
            D1(c.a(this.z0, typedArrayH, R$styleable.Chip_checkedIconTint));
        }
        D2(h.b(this.z0, typedArrayH, R$styleable.Chip_showMotionSpec));
        t2(h.b(this.z0, typedArrayH, R$styleable.Chip_hideMotionSpec));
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

    public static a x0(Context context, AttributeSet attributeSet, int i, int i2) {
        a aVar = new a(context, attributeSet, i, i2);
        aVar.w1(attributeSet, i, i2);
        return aVar;
    }

    private void y0(Canvas canvas, Rect rect) {
        if (O2()) {
            n0(rect, this.D0);
            RectF rectF = this.D0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.n0.setBounds(0, 0, (int) this.D0.width(), (int) this.D0.height());
            this.n0.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    private boolean y1(int[] iArr, int[] iArr2) {
        boolean z;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.z;
        int iL = l(colorStateList != null ? colorStateList.getColorForState(iArr, this.H0) : 0);
        boolean state = true;
        if (this.H0 != iL) {
            this.H0 = iL;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.A;
        int iL2 = l(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.I0) : 0);
        if (this.I0 != iL2) {
            this.I0 = iL2;
            zOnStateChange = true;
        }
        int iG = p010e5.a.g(iL, iL2);
        if ((this.J0 != iG) | (x() == null)) {
            this.J0 = iG;
            Z(ColorStateList.valueOf(iG));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.D;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.K0) : 0;
        if (this.K0 != colorForState) {
            this.K0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.W0 == null || !b.e(iArr)) ? 0 : this.W0.getColorForState(iArr, this.L0);
        if (this.L0 != colorForState2) {
            this.L0 = colorForState2;
            if (this.V0) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.G0.d() == null || this.G0.d().i() == null) ? 0 : this.G0.d().i().getColorForState(iArr, this.M0);
        if (this.M0 != colorForState3) {
            this.M0 = colorForState3;
            zOnStateChange = true;
        }
        boolean z2 = p1(getState(), R.attr.state_checked) && this.l0;
        if (this.N0 == z2 || this.n0 == null) {
            z = false;
        } else {
            float fO0 = o0();
            this.N0 = z2;
            if (fO0 != o0()) {
                zOnStateChange = true;
                z = true;
            } else {
                z = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.S0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.O0) : 0;
        if (this.O0 != colorForState4) {
            this.O0 = colorForState4;
            this.R0 = p016g5.a.b(this, this.S0, this.T0);
        } else {
            state = zOnStateChange;
        }
        if (u1(this.I)) {
            state |= this.I.setState(iArr);
        }
        if (u1(this.n0)) {
            state |= this.n0.setState(iArr);
        }
        if (u1(this.Y)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.Y.setState(iArr3);
        }
        if (b.a && u1(this.Z)) {
            state |= this.Z.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z) {
            x1();
        }
        return state;
    }

    private void z0(Canvas canvas, Rect rect) {
        if (this.b1) {
            return;
        }
        this.A0.setColor(this.I0);
        this.A0.setStyle(Paint.Style.FILL);
        this.A0.setColorFilter(n1());
        this.D0.set(rect);
        canvas.drawRoundRect(this.D0, K0(), K0(), this.A0);
    }

    public void A1(int i) {
        z1(this.z0.getResources().getBoolean(i));
    }

    public void A2(ColorStateList colorStateList) {
        if (this.F != colorStateList) {
            this.F = colorStateList;
            S2();
            onStateChange(getState());
        }
    }

    public void B1(Drawable drawable) {
        if (this.n0 != drawable) {
            float fO0 = o0();
            this.n0 = drawable;
            float fO1 = o0();
            R2(this.n0);
            m0(this.n0);
            invalidateSelf();
            if (fO0 != fO1) {
                x1();
            }
        }
    }

    public void B2(int i) {
        A2(e.a.a(this.z0, i));
    }

    public void C1(int i) {
        B1(e.a.b(this.z0, i));
    }

    void C2(boolean z) {
        this.Z0 = z;
    }

    public void D1(ColorStateList colorStateList) {
        if (this.o0 != colorStateList) {
            this.o0 = colorStateList;
            if (w0()) {
                d0.a.i(this.n0, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void D2(h hVar) {
        this.p0 = hVar;
    }

    public void E1(int i) {
        D1(e.a.a(this.z0, i));
    }

    public void E2(int i) {
        D2(h.c(this.z0, i));
    }

    public void F1(int i) {
        G1(this.z0.getResources().getBoolean(i));
    }

    public void F2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.G, charSequence)) {
            return;
        }
        this.G = charSequence;
        this.G0.i(true);
        invalidateSelf();
        x1();
    }

    public void G1(boolean z) {
        if (this.m0 != z) {
            boolean zO2 = O2();
            this.m0 = z;
            boolean zO3 = O2();
            if (zO2 != zO3) {
                if (zO3) {
                    m0(this.n0);
                } else {
                    R2(this.n0);
                }
                invalidateSelf();
                x1();
            }
        }
    }

    public void G2(d dVar) {
        this.G0.h(dVar, this.z0);
    }

    public Drawable H0() {
        return this.n0;
    }

    public void H1(ColorStateList colorStateList) {
        if (this.A != colorStateList) {
            this.A = colorStateList;
            onStateChange(getState());
        }
    }

    public void H2(int i) {
        G2(new d(this.z0, i));
    }

    public ColorStateList I0() {
        return this.o0;
    }

    public void I1(int i) {
        H1(e.a.a(this.z0, i));
    }

    public void I2(float f) {
        if (this.v0 != f) {
            this.v0 = f;
            invalidateSelf();
            x1();
        }
    }

    public ColorStateList J0() {
        return this.A;
    }

    @Deprecated
    public void J1(float f) {
        if (this.C != f) {
            this.C = f;
            setShapeAppearanceModel(E().w(f));
        }
    }

    public void J2(int i) {
        I2(this.z0.getResources().getDimension(i));
    }

    public float K0() {
        return this.b1 ? H() : this.C;
    }

    @Deprecated
    public void K1(int i) {
        J1(this.z0.getResources().getDimension(i));
    }

    public void K2(float f) {
        if (this.u0 != f) {
            this.u0 = f;
            invalidateSelf();
            x1();
        }
    }

    public float L0() {
        return this.y0;
    }

    public void L1(float f) {
        if (this.y0 != f) {
            this.y0 = f;
            invalidateSelf();
            x1();
        }
    }

    public void L2(int i) {
        K2(this.z0.getResources().getDimension(i));
    }

    public Drawable M0() {
        Drawable drawable = this.I;
        if (drawable != null) {
            return d0.a.k(drawable);
        }
        return null;
    }

    public void M1(int i) {
        L1(this.z0.getResources().getDimension(i));
    }

    public void M2(boolean z) {
        if (this.V0 != z) {
            this.V0 = z;
            S2();
            onStateChange(getState());
        }
    }

    public float N0() {
        return this.V;
    }

    public void N1(Drawable drawable) {
        Drawable drawableM0 = M0();
        if (drawableM0 != drawable) {
            float fO0 = o0();
            this.I = drawable != null ? d0.a.l(drawable).mutate() : null;
            float fO1 = o0();
            R2(drawableM0);
            if (P2()) {
                m0(this.I);
            }
            invalidateSelf();
            if (fO0 != fO1) {
                x1();
            }
        }
    }

    boolean N2() {
        return this.Z0;
    }

    public ColorStateList O0() {
        return this.J;
    }

    public void O1(int i) {
        N1(e.a.b(this.z0, i));
    }

    public float P0() {
        return this.B;
    }

    public void P1(float f) {
        if (this.V != f) {
            float fO0 = o0();
            this.V = f;
            float fO1 = o0();
            invalidateSelf();
            if (fO0 != fO1) {
                x1();
            }
        }
    }

    public float Q0() {
        return this.r0;
    }

    public void Q1(int i) {
        P1(this.z0.getResources().getDimension(i));
    }

    public ColorStateList R0() {
        return this.D;
    }

    public void R1(ColorStateList colorStateList) {
        this.W = true;
        if (this.J != colorStateList) {
            this.J = colorStateList;
            if (P2()) {
                d0.a.i(this.I, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float S0() {
        return this.E;
    }

    public void S1(int i) {
        R1(e.a.a(this.z0, i));
    }

    public Drawable T0() {
        Drawable drawable = this.Y;
        if (drawable != null) {
            return d0.a.k(drawable);
        }
        return null;
    }

    public void T1(int i) {
        U1(this.z0.getResources().getBoolean(i));
    }

    public CharSequence U0() {
        return this.k0;
    }

    public void U1(boolean z) {
        if (this.H != z) {
            boolean zP2 = P2();
            this.H = z;
            boolean zP3 = P2();
            if (zP2 != zP3) {
                if (zP3) {
                    m0(this.I);
                } else {
                    R2(this.I);
                }
                invalidateSelf();
                x1();
            }
        }
    }

    public float V0() {
        return this.x0;
    }

    public void V1(float f) {
        if (this.B != f) {
            this.B = f;
            invalidateSelf();
            x1();
        }
    }

    public float W0() {
        return this.j0;
    }

    public void W1(int i) {
        V1(this.z0.getResources().getDimension(i));
    }

    public float X0() {
        return this.w0;
    }

    public void X1(float f) {
        if (this.r0 != f) {
            this.r0 = f;
            invalidateSelf();
            x1();
        }
    }

    public int[] Y0() {
        return this.U0;
    }

    public void Y1(int i) {
        X1(this.z0.getResources().getDimension(i));
    }

    public ColorStateList Z0() {
        return this.i0;
    }

    public void Z1(ColorStateList colorStateList) {
        if (this.D != colorStateList) {
            this.D = colorStateList;
            if (this.b1) {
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

    public void a2(int i) {
        Z1(e.a.a(this.z0, i));
    }

    public void b2(float f) {
        if (this.E != f) {
            this.E = f;
            this.A0.setStrokeWidth(f);
            if (this.b1) {
                super.i0(f);
            }
            invalidateSelf();
        }
    }

    public void c2(int i) {
        b2(this.z0.getResources().getDimension(i));
    }

    public TextUtils.TruncateAt d1() {
        return this.Y0;
    }

    @Override // p043p5.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        int iA;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i = this.P0;
        if (i < 255) {
            canvas2 = canvas;
            iA = p000a5.a.a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i);
        } else {
            canvas2 = canvas;
            iA = 0;
        }
        C0(canvas2, bounds);
        z0(canvas2, bounds);
        if (this.b1) {
            super.draw(canvas2);
        }
        B0(canvas2, bounds);
        E0(canvas2, bounds);
        A0(canvas2, bounds);
        y0(canvas2, bounds);
        if (this.Z0) {
            G0(canvas2, bounds);
        }
        D0(canvas2, bounds);
        F0(canvas2, bounds);
        if (this.P0 < 255) {
            canvas2.restoreToCount(iA);
        }
    }

    public h e1() {
        return this.q0;
    }

    public void e2(Drawable drawable) {
        Drawable drawableT0 = T0();
        if (drawableT0 != drawable) {
            float fS0 = s0();
            this.Y = drawable != null ? d0.a.l(drawable).mutate() : null;
            if (b.a) {
                T2();
            }
            float fS1 = s0();
            R2(drawableT0);
            if (Q2()) {
                m0(this.Y);
            }
            invalidateSelf();
            if (fS0 != fS1) {
                x1();
            }
        }
    }

    public float f1() {
        return this.t0;
    }

    public void f2(CharSequence charSequence) {
        if (this.k0 != charSequence) {
            this.k0 = l0.a.c().h(charSequence);
            invalidateSelf();
        }
    }

    public float g1() {
        return this.s0;
    }

    public void g2(float f) {
        if (this.x0 != f) {
            this.x0 = f;
            invalidateSelf();
            if (Q2()) {
                x1();
            }
        }
    }

    @Override // p043p5.g, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.P0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.Q0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.B;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.r0 + o0() + this.u0 + this.G0.f(j1().toString()) + this.v0 + s0() + this.y0), this.a1);
    }

    @Override // p043p5.g, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // p043p5.g, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        Outline outline2;
        if (this.b1) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.C);
        } else {
            outline.setRoundRect(bounds, this.C);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    public ColorStateList h1() {
        return this.F;
    }

    public void h2(int i) {
        g2(this.z0.getResources().getDimension(i));
    }

    public h i1() {
        return this.p0;
    }

    public void i2(int i) {
        e2(e.a.b(this.z0, i));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // p043p5.g, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (t1(this.z) || t1(this.A) || t1(this.D)) {
            return true;
        }
        return (this.V0 && t1(this.W0)) || v1(this.G0.d()) || w0() || u1(this.I) || u1(this.n0) || t1(this.S0);
    }

    public CharSequence j1() {
        return this.G;
    }

    public void j2(float f) {
        if (this.j0 != f) {
            this.j0 = f;
            invalidateSelf();
            if (Q2()) {
                x1();
            }
        }
    }

    public d k1() {
        return this.G0.d();
    }

    public void k2(int i) {
        j2(this.z0.getResources().getDimension(i));
    }

    public float l1() {
        return this.v0;
    }

    public void l2(float f) {
        if (this.w0 != f) {
            this.w0 = f;
            invalidateSelf();
            if (Q2()) {
                x1();
            }
        }
    }

    public float m1() {
        return this.u0;
    }

    public void m2(int i) {
        l2(this.z0.getResources().getDimension(i));
    }

    public boolean n2(int[] iArr) {
        if (Arrays.equals(this.U0, iArr)) {
            return false;
        }
        this.U0 = iArr;
        if (Q2()) {
            return y1(getState(), iArr);
        }
        return false;
    }

    float o0() {
        if (P2() || O2()) {
            return this.s0 + c1() + this.t0;
        }
        return 0.0f;
    }

    public boolean o1() {
        return this.V0;
    }

    public void o2(ColorStateList colorStateList) {
        if (this.i0 != colorStateList) {
            this.i0 = colorStateList;
            if (Q2()) {
                d0.a.i(this.Y, colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (P2()) {
            zOnLayoutDirectionChanged |= d0.a.g(this.I, i);
        }
        if (O2()) {
            zOnLayoutDirectionChanged |= d0.a.g(this.n0, i);
        }
        if (Q2()) {
            zOnLayoutDirectionChanged |= d0.a.g(this.Y, i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (P2()) {
            zOnLevelChange |= this.I.setLevel(i);
        }
        if (O2()) {
            zOnLevelChange |= this.n0.setLevel(i);
        }
        if (Q2()) {
            zOnLevelChange |= this.Y.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // p043p5.g, android.graphics.drawable.Drawable, com.google.android.material.internal.k.b
    public boolean onStateChange(int[] iArr) {
        if (this.b1) {
            super.onStateChange(iArr);
        }
        return y1(iArr, Y0());
    }

    public void p2(int i) {
        o2(e.a.a(this.z0, i));
    }

    public boolean q1() {
        return this.l0;
    }

    public void q2(boolean z) {
        if (this.X != z) {
            boolean zQ2 = Q2();
            this.X = z;
            boolean zQ3 = Q2();
            if (zQ2 != zQ3) {
                if (zQ3) {
                    m0(this.Y);
                } else {
                    R2(this.Y);
                }
                invalidateSelf();
                x1();
            }
        }
    }

    public boolean r1() {
        return u1(this.Y);
    }

    public void r2(InterfaceC0061a interfaceC0061a) {
        this.X0 = new WeakReference<>(interfaceC0061a);
    }

    float s0() {
        if (Q2()) {
            return this.w0 + this.j0 + this.x0;
        }
        return 0.0f;
    }

    public boolean s1() {
        return this.X;
    }

    public void s2(TextUtils.TruncateAt truncateAt) {
        this.Y0 = truncateAt;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // p043p5.g, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.P0 != i) {
            this.P0 = i;
            invalidateSelf();
        }
    }

    @Override // p043p5.g, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.Q0 != colorFilter) {
            this.Q0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // p043p5.g, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.S0 != colorStateList) {
            this.S0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // p043p5.g, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.T0 != mode) {
            this.T0 = mode;
            this.R0 = p016g5.a.b(this, this.S0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (P2()) {
            visible |= this.I.setVisible(z, z2);
        }
        if (O2()) {
            visible |= this.n0.setVisible(z, z2);
        }
        if (Q2()) {
            visible |= this.Y.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public void t2(h hVar) {
        this.q0 = hVar;
    }

    public void u2(int i) {
        t2(h.c(this.z0, i));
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
        if (this.G != null) {
            float fO0 = this.r0 + o0() + this.u0;
            if (d0.a.b(this) == 0) {
                pointF.x = rect.left + fO0;
            } else {
                pointF.x = rect.right - fO0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - u0();
        }
        return align;
    }

    public void v2(float f) {
        if (this.t0 != f) {
            float fO0 = o0();
            this.t0 = f;
            float fO1 = o0();
            invalidateSelf();
            if (fO0 != fO1) {
                x1();
            }
        }
    }

    public void w2(int i) {
        v2(this.z0.getResources().getDimension(i));
    }

    protected void x1() {
        InterfaceC0061a interfaceC0061a = this.X0.get();
        if (interfaceC0061a != null) {
            interfaceC0061a.a();
        }
    }

    public void x2(float f) {
        if (this.s0 != f) {
            float fO0 = o0();
            this.s0 = f;
            float fO1 = o0();
            invalidateSelf();
            if (fO0 != fO1) {
                x1();
            }
        }
    }

    public void y2(int i) {
        x2(this.z0.getResources().getDimension(i));
    }

    public void z1(boolean z) {
        if (this.l0 != z) {
            this.l0 = z;
            float fO0 = o0();
            if (!z && this.N0) {
                this.N0 = false;
            }
            float fO1 = o0();
            invalidateSelf();
            if (fO0 != fO1) {
                x1();
            }
        }
    }

    public void z2(int i) {
        this.a1 = i;
    }
}
