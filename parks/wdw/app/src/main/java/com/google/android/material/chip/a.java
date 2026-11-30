package com.google.android.material.chip;

import android.R;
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
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.internal.j;
import com.google.android.material.internal.l;
import com.google.android.material.internal.o;
import db0.c;
import db0.d;
import gb0.i;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import qa0.m;
import ra0.h;

/* JADX INFO: loaded from: classes30.dex */
public class a extends i implements Drawable.Callback, j.b {
    private static final int[] g1 = {R.attr.state_enabled};
    private static final ShapeDrawable h1 = new ShapeDrawable(new OvalShape());
    private float A0;
    private float B0;
    private float C0;
    private final Context D0;
    private final Paint E0;
    private final Paint F0;
    private final Paint.FontMetrics G0;
    private final RectF H0;
    private final PointF I0;
    private ColorStateList J;
    private final Path J0;
    private ColorStateList K;
    private final j K0;
    private float L;
    private int L0;
    private float M;
    private int M0;
    private ColorStateList N;
    private int N0;
    private float O;
    private int O0;
    private int P0;
    private ColorStateList Q;
    private int Q0;
    private CharSequence R;
    private boolean R0;
    private boolean S;
    private int S0;
    private Drawable T;
    private int T0;
    private ColorFilter U0;
    private ColorStateList V;
    private PorterDuffColorFilter V0;
    private float W;
    private ColorStateList W0;
    private boolean X;
    private PorterDuff.Mode X0;
    private boolean Y;
    private int[] Y0;
    private Drawable Z;
    private boolean Z0;
    private ColorStateList a1;
    private WeakReference<InterfaceC0021a> b1;
    private TextUtils.TruncateAt c1;
    private boolean d1;
    private int e1;
    private boolean f1;
    private Drawable h0;
    private ColorStateList m0;
    private float n0;
    private CharSequence o0;
    private boolean p0;
    private boolean q0;
    private Drawable r0;
    private ColorStateList s0;
    private h t0;
    private h u0;
    private float v0;
    private float w0;
    private float x0;
    private float y0;
    private float z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    public interface InterfaceC0021a {
        void a();
    }

    private a(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.M = -1.0f;
        this.E0 = new Paint(1);
        this.G0 = new Paint.FontMetrics();
        this.H0 = new RectF();
        this.I0 = new PointF();
        this.J0 = new Path();
        this.T0 = 255;
        this.X0 = PorterDuff.Mode.SRC_IN;
        this.b1 = new WeakReference<>(null);
        W(context);
        this.D0 = context;
        j jVar = new j(this);
        this.K0 = jVar;
        this.R = "";
        jVar.g().density = context.getResources().getDisplayMetrics().density;
        this.F0 = null;
        int[] iArr = g1;
        setState(iArr);
        E2(iArr);
        this.d1 = true;
        h1.setTint(-1);
    }

    private void C0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        n4.a.m(drawable, n4.a.f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.Z) {
            if (drawable.isStateful()) {
                drawable.setState(o1());
            }
            drawable.setTintList(this.m0);
            return;
        }
        Drawable drawable2 = this.T;
        if (drawable == drawable2 && this.X) {
            drawable2.setTintList(this.V);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    private void D0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (h3() || g3()) {
            float f = this.v0 + this.w0;
            float fS1 = s1();
            if (n4.a.f(this) == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + fS1;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - fS1;
            }
            float fR1 = r1();
            float fExactCenterY = rect.exactCenterY() - (fR1 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fR1;
        }
    }

    private ColorFilter D1() {
        ColorFilter colorFilter = this.U0;
        return colorFilter != null ? colorFilter : this.V0;
    }

    private void F0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (i3()) {
            float f = this.C0 + this.B0 + this.n0 + this.A0 + this.z0;
            if (n4.a.f(this) == 0) {
                rectF.right = rect.right - f;
            } else {
                rectF.left = rect.left + f;
            }
        }
    }

    private static boolean F1(int[] iArr, int i) {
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

    private void G0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (i3()) {
            float f = this.C0 + this.B0;
            if (n4.a.f(this) == 0) {
                float f2 = rect.right - f;
                rectF.right = f2;
                rectF.left = f2 - this.n0;
            } else {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + this.n0;
            }
            float fExactCenterY = rect.exactCenterY();
            float f4 = this.n0;
            float f5 = fExactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    private void H0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (i3()) {
            float f = this.C0 + this.B0 + this.n0 + this.A0 + this.z0;
            if (n4.a.f(this) == 0) {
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

    private void J0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.R != null) {
            float fE0 = this.v0 + E0() + this.y0;
            float fI0 = this.C0 + I0() + this.z0;
            if (n4.a.f(this) == 0) {
                rectF.left = rect.left + fE0;
                rectF.right = rect.right - fI0;
            } else {
                rectF.left = rect.left + fI0;
                rectF.right = rect.right - fE0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private static boolean J1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private float K0() {
        this.K0.g().getFontMetrics(this.G0);
        Paint.FontMetrics fontMetrics = this.G0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private static boolean K1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private static boolean L1(d dVar) {
        return (dVar == null || dVar.j() == null || !dVar.j().isStateful()) ? false : true;
    }

    private boolean M0() {
        return this.q0 && this.r0 != null && this.p0;
    }

    private void M1(AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayI = l.i(this.D0, attributeSet, m.Chip, i, i2, new int[0]);
        this.f1 = typedArrayI.hasValue(m.Chip_shapeAppearance);
        u2(c.a(this.D0, typedArrayI, m.Chip_chipSurfaceColor));
        Y1(c.a(this.D0, typedArrayI, m.Chip_chipBackgroundColor));
        m2(typedArrayI.getDimension(m.Chip_chipMinHeight, BitmapDescriptorFactory.HUE_RED));
        if (typedArrayI.hasValue(m.Chip_chipCornerRadius)) {
            a2(typedArrayI.getDimension(m.Chip_chipCornerRadius, BitmapDescriptorFactory.HUE_RED));
        }
        q2(c.a(this.D0, typedArrayI, m.Chip_chipStrokeColor));
        s2(typedArrayI.getDimension(m.Chip_chipStrokeWidth, BitmapDescriptorFactory.HUE_RED));
        R2(c.a(this.D0, typedArrayI, m.Chip_rippleColor));
        W2(typedArrayI.getText(m.Chip_android_text));
        d dVarG = c.g(this.D0, typedArrayI, m.Chip_android_textAppearance);
        dVarG.o(typedArrayI.getDimension(m.Chip_android_textSize, dVarG.k()));
        X2(dVarG);
        int i3 = typedArrayI.getInt(m.Chip_android_ellipsize, 0);
        if (i3 == 1) {
            J2(TextUtils.TruncateAt.START);
        } else if (i3 == 2) {
            J2(TextUtils.TruncateAt.MIDDLE);
        } else if (i3 == 3) {
            J2(TextUtils.TruncateAt.END);
        }
        l2(typedArrayI.getBoolean(m.Chip_chipIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            l2(typedArrayI.getBoolean(m.Chip_chipIconEnabled, false));
        }
        e2(c.d(this.D0, typedArrayI, m.Chip_chipIcon));
        if (typedArrayI.hasValue(m.Chip_chipIconTint)) {
            i2(c.a(this.D0, typedArrayI, m.Chip_chipIconTint));
        }
        g2(typedArrayI.getDimension(m.Chip_chipIconSize, -1.0f));
        H2(typedArrayI.getBoolean(m.Chip_closeIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            H2(typedArrayI.getBoolean(m.Chip_closeIconEnabled, false));
        }
        v2(c.d(this.D0, typedArrayI, m.Chip_closeIcon));
        F2(c.a(this.D0, typedArrayI, m.Chip_closeIconTint));
        A2(typedArrayI.getDimension(m.Chip_closeIconSize, BitmapDescriptorFactory.HUE_RED));
        Q1(typedArrayI.getBoolean(m.Chip_android_checkable, false));
        X1(typedArrayI.getBoolean(m.Chip_checkedIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            X1(typedArrayI.getBoolean(m.Chip_checkedIconEnabled, false));
        }
        S1(c.d(this.D0, typedArrayI, m.Chip_checkedIcon));
        if (typedArrayI.hasValue(m.Chip_checkedIconTint)) {
            U1(c.a(this.D0, typedArrayI, m.Chip_checkedIconTint));
        }
        U2(h.b(this.D0, typedArrayI, m.Chip_showMotionSpec));
        K2(h.b(this.D0, typedArrayI, m.Chip_hideMotionSpec));
        o2(typedArrayI.getDimension(m.Chip_chipStartPadding, BitmapDescriptorFactory.HUE_RED));
        O2(typedArrayI.getDimension(m.Chip_iconStartPadding, BitmapDescriptorFactory.HUE_RED));
        M2(typedArrayI.getDimension(m.Chip_iconEndPadding, BitmapDescriptorFactory.HUE_RED));
        c3(typedArrayI.getDimension(m.Chip_textStartPadding, BitmapDescriptorFactory.HUE_RED));
        Z2(typedArrayI.getDimension(m.Chip_textEndPadding, BitmapDescriptorFactory.HUE_RED));
        C2(typedArrayI.getDimension(m.Chip_closeIconStartPadding, BitmapDescriptorFactory.HUE_RED));
        x2(typedArrayI.getDimension(m.Chip_closeIconEndPadding, BitmapDescriptorFactory.HUE_RED));
        c2(typedArrayI.getDimension(m.Chip_chipEndPadding, BitmapDescriptorFactory.HUE_RED));
        Q2(typedArrayI.getDimensionPixelSize(m.Chip_android_maxWidth, Integer.MAX_VALUE));
        typedArrayI.recycle();
    }

    public static a N0(Context context, AttributeSet attributeSet, int i, int i2) {
        a aVar = new a(context, attributeSet, i, i2);
        aVar.M1(attributeSet, i, i2);
        return aVar;
    }

    private void O0(Canvas canvas, Rect rect) {
        if (g3()) {
            D0(rect, this.H0);
            RectF rectF = this.H0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.r0.setBounds(0, 0, (int) this.H0.width(), (int) this.H0.height());
            this.r0.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    private boolean O1(int[] iArr, int[] iArr2) {
        boolean z;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.J;
        int iQ = q(colorStateList != null ? colorStateList.getColorForState(iArr, this.L0) : 0);
        boolean state = true;
        if (this.L0 != iQ) {
            this.L0 = iQ;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.K;
        int iQ2 = q(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.M0) : 0);
        if (this.M0 != iQ2) {
            this.M0 = iQ2;
            zOnStateChange = true;
        }
        int i = wa0.a.i(iQ, iQ2);
        if ((this.N0 != i) | (D() == null)) {
            this.N0 = i;
            i0(ColorStateList.valueOf(i));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.N;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.O0) : 0;
        if (this.O0 != colorForState) {
            this.O0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.a1 == null || !eb0.a.e(iArr)) ? 0 : this.a1.getColorForState(iArr, this.P0);
        if (this.P0 != colorForState2) {
            this.P0 = colorForState2;
            if (this.Z0) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.K0.e() == null || this.K0.e().j() == null) ? 0 : this.K0.e().j().getColorForState(iArr, this.Q0);
        if (this.Q0 != colorForState3) {
            this.Q0 = colorForState3;
            zOnStateChange = true;
        }
        boolean z2 = F1(getState(), R.attr.state_checked) && this.p0;
        if (this.R0 == z2 || this.r0 == null) {
            z = false;
        } else {
            float fE0 = E0();
            this.R0 = z2;
            if (fE0 != E0()) {
                zOnStateChange = true;
                z = true;
            } else {
                z = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.W0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.S0) : 0;
        if (this.S0 != colorForState4) {
            this.S0 = colorForState4;
            this.V0 = com.google.android.material.drawable.a.m(this, this.W0, this.X0);
        } else {
            state = zOnStateChange;
        }
        if (K1(this.T)) {
            state |= this.T.setState(iArr);
        }
        if (K1(this.r0)) {
            state |= this.r0.setState(iArr);
        }
        if (K1(this.Z)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.Z.setState(iArr3);
        }
        if (K1(this.h0)) {
            state |= this.h0.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z) {
            N1();
        }
        return state;
    }

    private void P0(Canvas canvas, Rect rect) {
        if (this.f1) {
            return;
        }
        this.E0.setColor(this.M0);
        this.E0.setStyle(Paint.Style.FILL);
        this.E0.setColorFilter(D1());
        this.H0.set(rect);
        canvas.drawRoundRect(this.H0, a1(), a1(), this.E0);
    }

    private void Q0(Canvas canvas, Rect rect) {
        if (h3()) {
            D0(rect, this.H0);
            RectF rectF = this.H0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.T.setBounds(0, 0, (int) this.H0.width(), (int) this.H0.height());
            this.T.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    private void R0(Canvas canvas, Rect rect) {
        if (this.O <= BitmapDescriptorFactory.HUE_RED || this.f1) {
            return;
        }
        this.E0.setColor(this.O0);
        this.E0.setStyle(Paint.Style.STROKE);
        if (!this.f1) {
            this.E0.setColorFilter(D1());
        }
        RectF rectF = this.H0;
        float f = rect.left;
        float f2 = this.O;
        rectF.set(f + (f2 / 2.0f), rect.top + (f2 / 2.0f), rect.right - (f2 / 2.0f), rect.bottom - (f2 / 2.0f));
        float f3 = this.M - (this.O / 2.0f);
        canvas.drawRoundRect(this.H0, f3, f3, this.E0);
    }

    private void S0(Canvas canvas, Rect rect) {
        if (this.f1) {
            return;
        }
        this.E0.setColor(this.L0);
        this.E0.setStyle(Paint.Style.FILL);
        this.H0.set(rect);
        canvas.drawRoundRect(this.H0, a1(), a1(), this.E0);
    }

    private void T0(Canvas canvas, Rect rect) {
        if (i3()) {
            G0(rect, this.H0);
            RectF rectF = this.H0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.Z.setBounds(0, 0, (int) this.H0.width(), (int) this.H0.height());
            this.h0.setBounds(this.Z.getBounds());
            this.h0.jumpToCurrentState();
            this.h0.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    private void U0(Canvas canvas, Rect rect) {
        this.E0.setColor(this.P0);
        this.E0.setStyle(Paint.Style.FILL);
        this.H0.set(rect);
        if (!this.f1) {
            canvas.drawRoundRect(this.H0, a1(), a1(), this.E0);
        } else {
            l(new RectF(rect), this.J0);
            super.u(canvas, this.E0, this.J0, z());
        }
    }

    private void V0(Canvas canvas, Rect rect) {
        Canvas canvas2;
        Paint paint = this.F0;
        if (paint != null) {
            paint.setColor(m4.d.l(-16777216, 127));
            canvas.drawRect(rect, this.F0);
            if (h3() || g3()) {
                D0(rect, this.H0);
                canvas.drawRect(this.H0, this.F0);
            }
            if (this.R != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.F0);
            } else {
                canvas2 = canvas;
            }
            if (i3()) {
                G0(rect, this.H0);
                canvas2.drawRect(this.H0, this.F0);
            }
            this.F0.setColor(m4.d.l(-65536, 127));
            F0(rect, this.H0);
            canvas2.drawRect(this.H0, this.F0);
            this.F0.setColor(m4.d.l(-16711936, 127));
            H0(rect, this.H0);
            canvas2.drawRect(this.H0, this.F0);
        }
    }

    private void W0(Canvas canvas, Rect rect) {
        if (this.R != null) {
            Paint.Align alignL0 = L0(rect, this.I0);
            J0(rect, this.H0);
            if (this.K0.e() != null) {
                this.K0.g().drawableState = getState();
                this.K0.n(this.D0);
            }
            this.K0.g().setTextAlign(alignL0);
            int iSave = 0;
            boolean z = Math.round(this.K0.h(z1().toString())) > Math.round(this.H0.width());
            if (z) {
                iSave = canvas.save();
                canvas.clipRect(this.H0);
            }
            CharSequence charSequenceEllipsize = this.R;
            if (z && this.c1 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.K0.g(), this.H0.width(), this.c1);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.I0;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.K0.g());
            if (z) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private boolean g3() {
        return this.q0 && this.r0 != null && this.R0;
    }

    private boolean h3() {
        return this.S && this.T != null;
    }

    private boolean i3() {
        return this.Y && this.Z != null;
    }

    private void j3(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void k3() {
        this.a1 = this.Z0 ? eb0.a.d(this.Q) : null;
    }

    private void l3() {
        this.h0 = new RippleDrawable(eb0.a.d(x1()), this.Z, h1);
    }

    private float r1() {
        Drawable drawable = this.R0 ? this.r0 : this.T;
        float f = this.W;
        if (f > BitmapDescriptorFactory.HUE_RED || drawable == null) {
            return f;
        }
        float fCeil = (float) Math.ceil(o.d(this.D0, 24));
        return ((float) drawable.getIntrinsicHeight()) <= fCeil ? drawable.getIntrinsicHeight() : fCeil;
    }

    private float s1() {
        Drawable drawable = this.R0 ? this.r0 : this.T;
        float f = this.W;
        return (f > BitmapDescriptorFactory.HUE_RED || drawable == null) ? f : drawable.getIntrinsicWidth();
    }

    private void u2(ColorStateList colorStateList) {
        if (this.J != colorStateList) {
            this.J = colorStateList;
            onStateChange(getState());
        }
    }

    public d A1() {
        return this.K0.e();
    }

    public void A2(float f) {
        if (this.n0 != f) {
            this.n0 = f;
            invalidateSelf();
            if (i3()) {
                N1();
            }
        }
    }

    public float B1() {
        return this.z0;
    }

    public void B2(int i) {
        A2(this.D0.getResources().getDimension(i));
    }

    public float C1() {
        return this.y0;
    }

    public void C2(float f) {
        if (this.A0 != f) {
            this.A0 = f;
            invalidateSelf();
            if (i3()) {
                N1();
            }
        }
    }

    public void D2(int i) {
        C2(this.D0.getResources().getDimension(i));
    }

    float E0() {
        return (h3() || g3()) ? this.w0 + s1() + this.x0 : BitmapDescriptorFactory.HUE_RED;
    }

    public boolean E1() {
        return this.Z0;
    }

    public boolean E2(int[] iArr) {
        if (Arrays.equals(this.Y0, iArr)) {
            return false;
        }
        this.Y0 = iArr;
        if (i3()) {
            return O1(getState(), iArr);
        }
        return false;
    }

    public void F2(ColorStateList colorStateList) {
        if (this.m0 != colorStateList) {
            this.m0 = colorStateList;
            if (i3()) {
                this.Z.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public boolean G1() {
        return this.p0;
    }

    public void G2(int i) {
        F2(j.a.a(this.D0, i));
    }

    public boolean H1() {
        return K1(this.Z);
    }

    public void H2(boolean z) {
        if (this.Y != z) {
            boolean zI3 = i3();
            this.Y = z;
            boolean zI4 = i3();
            if (zI3 != zI4) {
                if (zI4) {
                    C0(this.Z);
                } else {
                    j3(this.Z);
                }
                invalidateSelf();
                N1();
            }
        }
    }

    float I0() {
        return i3() ? this.A0 + this.n0 + this.B0 : BitmapDescriptorFactory.HUE_RED;
    }

    public boolean I1() {
        return this.Y;
    }

    public void I2(InterfaceC0021a interfaceC0021a) {
        this.b1 = new WeakReference<>(interfaceC0021a);
    }

    public void J2(TextUtils.TruncateAt truncateAt) {
        this.c1 = truncateAt;
    }

    public void K2(h hVar) {
        this.u0 = hVar;
    }

    Paint.Align L0(Rect rect, PointF pointF) {
        pointF.set(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
        Paint.Align align = Paint.Align.LEFT;
        if (this.R != null) {
            float fE0 = this.v0 + E0() + this.y0;
            if (n4.a.f(this) == 0) {
                pointF.x = rect.left + fE0;
            } else {
                pointF.x = rect.right - fE0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - K0();
        }
        return align;
    }

    public void L2(int i) {
        K2(h.c(this.D0, i));
    }

    public void M2(float f) {
        if (this.x0 != f) {
            float fE0 = E0();
            this.x0 = f;
            float fE1 = E0();
            invalidateSelf();
            if (fE0 != fE1) {
                N1();
            }
        }
    }

    protected void N1() {
        InterfaceC0021a interfaceC0021a = this.b1.get();
        if (interfaceC0021a != null) {
            interfaceC0021a.a();
        }
    }

    public void N2(int i) {
        M2(this.D0.getResources().getDimension(i));
    }

    public void O2(float f) {
        if (this.w0 != f) {
            float fE0 = E0();
            this.w0 = f;
            float fE1 = E0();
            invalidateSelf();
            if (fE0 != fE1) {
                N1();
            }
        }
    }

    boolean P1(boolean z) {
        if (this.Z != null) {
            return E2(z ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : g1);
        }
        return false;
    }

    public void P2(int i) {
        O2(this.D0.getResources().getDimension(i));
    }

    public void Q1(boolean z) {
        if (this.p0 != z) {
            this.p0 = z;
            float fE0 = E0();
            if (!z && this.R0) {
                this.R0 = false;
            }
            float fE1 = E0();
            invalidateSelf();
            if (fE0 != fE1) {
                N1();
            }
        }
    }

    public void Q2(int i) {
        this.e1 = i;
    }

    public void R1(int i) {
        Q1(this.D0.getResources().getBoolean(i));
    }

    public void R2(ColorStateList colorStateList) {
        if (this.Q != colorStateList) {
            this.Q = colorStateList;
            k3();
            onStateChange(getState());
        }
    }

    public void S1(Drawable drawable) {
        if (this.r0 != drawable) {
            float fE0 = E0();
            this.r0 = drawable;
            float fE1 = E0();
            j3(this.r0);
            C0(this.r0);
            invalidateSelf();
            if (fE0 != fE1) {
                N1();
            }
        }
    }

    public void S2(int i) {
        R2(j.a.a(this.D0, i));
    }

    public void T1(int i) {
        S1(j.a.b(this.D0, i));
    }

    void T2(boolean z) {
        this.d1 = z;
    }

    public void U1(ColorStateList colorStateList) {
        if (this.s0 != colorStateList) {
            this.s0 = colorStateList;
            if (M0()) {
                this.r0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void U2(h hVar) {
        this.t0 = hVar;
    }

    public void V1(int i) {
        U1(j.a.a(this.D0, i));
    }

    public void V2(int i) {
        U2(h.c(this.D0, i));
    }

    public void W1(int i) {
        X1(this.D0.getResources().getBoolean(i));
    }

    public void W2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.R, charSequence)) {
            return;
        }
        this.R = charSequence;
        this.K0.m(true);
        invalidateSelf();
        N1();
    }

    public Drawable X0() {
        return this.r0;
    }

    public void X1(boolean z) {
        if (this.q0 != z) {
            boolean zG3 = g3();
            this.q0 = z;
            boolean zG4 = g3();
            if (zG3 != zG4) {
                if (zG4) {
                    C0(this.r0);
                } else {
                    j3(this.r0);
                }
                invalidateSelf();
                N1();
            }
        }
    }

    public void X2(d dVar) {
        this.K0.k(dVar, this.D0);
    }

    public ColorStateList Y0() {
        return this.s0;
    }

    public void Y1(ColorStateList colorStateList) {
        if (this.K != colorStateList) {
            this.K = colorStateList;
            onStateChange(getState());
        }
    }

    public void Y2(int i) {
        X2(new d(this.D0, i));
    }

    public ColorStateList Z0() {
        return this.K;
    }

    public void Z1(int i) {
        Y1(j.a.a(this.D0, i));
    }

    public void Z2(float f) {
        if (this.z0 != f) {
            this.z0 = f;
            invalidateSelf();
            N1();
        }
    }

    @Override // com.google.android.material.internal.j.b
    public void a() {
        N1();
        invalidateSelf();
    }

    public float a1() {
        return this.f1 ? P() : this.M;
    }

    @Deprecated
    public void a2(float f) {
        if (this.M != f) {
            this.M = f;
            setShapeAppearanceModel(K().x(f));
        }
    }

    public void a3(int i) {
        Z2(this.D0.getResources().getDimension(i));
    }

    public float b1() {
        return this.C0;
    }

    @Deprecated
    public void b2(int i) {
        a2(this.D0.getResources().getDimension(i));
    }

    public void b3(float f) {
        d dVarA1 = A1();
        if (dVarA1 != null) {
            dVarA1.o(f);
            this.K0.g().setTextSize(f);
            a();
        }
    }

    public Drawable c1() {
        Drawable drawable = this.T;
        if (drawable != null) {
            return n4.a.q(drawable);
        }
        return null;
    }

    public void c2(float f) {
        if (this.C0 != f) {
            this.C0 = f;
            invalidateSelf();
            N1();
        }
    }

    public void c3(float f) {
        if (this.y0 != f) {
            this.y0 = f;
            invalidateSelf();
            N1();
        }
    }

    public float d1() {
        return this.W;
    }

    public void d2(int i) {
        c2(this.D0.getResources().getDimension(i));
    }

    public void d3(int i) {
        c3(this.D0.getResources().getDimension(i));
    }

    @Override // gb0.i, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        int iA;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i = this.T0;
        if (i < 255) {
            canvas2 = canvas;
            iA = ta0.a.a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i);
        } else {
            canvas2 = canvas;
            iA = 0;
        }
        S0(canvas2, bounds);
        P0(canvas2, bounds);
        if (this.f1) {
            super.draw(canvas2);
        }
        R0(canvas2, bounds);
        U0(canvas2, bounds);
        Q0(canvas2, bounds);
        O0(canvas2, bounds);
        if (this.d1) {
            W0(canvas2, bounds);
        }
        T0(canvas2, bounds);
        V0(canvas2, bounds);
        if (this.T0 < 255) {
            canvas2.restoreToCount(iA);
        }
    }

    public ColorStateList e1() {
        return this.V;
    }

    public void e2(Drawable drawable) {
        Drawable drawableC1 = c1();
        if (drawableC1 != drawable) {
            float fE0 = E0();
            this.T = drawable != null ? n4.a.r(drawable).mutate() : null;
            float fE1 = E0();
            j3(drawableC1);
            if (h3()) {
                C0(this.T);
            }
            invalidateSelf();
            if (fE0 != fE1) {
                N1();
            }
        }
    }

    public void e3(boolean z) {
        if (this.Z0 != z) {
            this.Z0 = z;
            k3();
            onStateChange(getState());
        }
    }

    public float f1() {
        return this.L;
    }

    public void f2(int i) {
        e2(j.a.b(this.D0, i));
    }

    boolean f3() {
        return this.d1;
    }

    public float g1() {
        return this.v0;
    }

    public void g2(float f) {
        if (this.W != f) {
            float fE0 = E0();
            this.W = f;
            float fE1 = E0();
            invalidateSelf();
            if (fE0 != fE1) {
                N1();
            }
        }
    }

    @Override // gb0.i, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.T0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.U0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.L;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.v0 + E0() + this.y0 + this.K0.h(z1().toString()) + this.z0 + I0() + this.C0), this.e1);
    }

    @Override // gb0.i, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // gb0.i, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Outline outline2;
        if (this.f1) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.M);
        } else {
            outline.setRoundRect(bounds, this.M);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    public ColorStateList h1() {
        return this.N;
    }

    public void h2(int i) {
        g2(this.D0.getResources().getDimension(i));
    }

    public float i1() {
        return this.O;
    }

    public void i2(ColorStateList colorStateList) {
        this.X = true;
        if (this.V != colorStateList) {
            this.V = colorStateList;
            if (h3()) {
                this.T.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // gb0.i, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (J1(this.J) || J1(this.K) || J1(this.N)) {
            return true;
        }
        return (this.Z0 && J1(this.a1)) || L1(this.K0.e()) || M0() || K1(this.T) || K1(this.r0) || J1(this.W0);
    }

    public Drawable j1() {
        Drawable drawable = this.Z;
        if (drawable != null) {
            return n4.a.q(drawable);
        }
        return null;
    }

    public void j2(int i) {
        i2(j.a.a(this.D0, i));
    }

    public CharSequence k1() {
        return this.o0;
    }

    public void k2(int i) {
        l2(this.D0.getResources().getBoolean(i));
    }

    public float l1() {
        return this.B0;
    }

    public void l2(boolean z) {
        if (this.S != z) {
            boolean zH3 = h3();
            this.S = z;
            boolean zH4 = h3();
            if (zH3 != zH4) {
                if (zH4) {
                    C0(this.T);
                } else {
                    j3(this.T);
                }
                invalidateSelf();
                N1();
            }
        }
    }

    public float m1() {
        return this.n0;
    }

    public void m2(float f) {
        if (this.L != f) {
            this.L = f;
            invalidateSelf();
            N1();
        }
    }

    public float n1() {
        return this.A0;
    }

    public void n2(int i) {
        m2(this.D0.getResources().getDimension(i));
    }

    public int[] o1() {
        return this.Y0;
    }

    public void o2(float f) {
        if (this.v0 != f) {
            this.v0 = f;
            invalidateSelf();
            N1();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (h3()) {
            zOnLayoutDirectionChanged |= n4.a.m(this.T, i);
        }
        if (g3()) {
            zOnLayoutDirectionChanged |= n4.a.m(this.r0, i);
        }
        if (i3()) {
            zOnLayoutDirectionChanged |= n4.a.m(this.Z, i);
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
        if (h3()) {
            zOnLevelChange |= this.T.setLevel(i);
        }
        if (g3()) {
            zOnLevelChange |= this.r0.setLevel(i);
        }
        if (i3()) {
            zOnLevelChange |= this.Z.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // gb0.i, android.graphics.drawable.Drawable, com.google.android.material.internal.j.b
    public boolean onStateChange(int[] iArr) {
        if (this.f1) {
            super.onStateChange(iArr);
        }
        return O1(iArr, o1());
    }

    public ColorStateList p1() {
        return this.m0;
    }

    public void p2(int i) {
        o2(this.D0.getResources().getDimension(i));
    }

    public void q1(RectF rectF) {
        H0(getBounds(), rectF);
    }

    public void q2(ColorStateList colorStateList) {
        if (this.N != colorStateList) {
            this.N = colorStateList;
            if (this.f1) {
                u0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void r2(int i) {
        q2(j.a.a(this.D0, i));
    }

    public void s2(float f) {
        if (this.O != f) {
            this.O = f;
            this.E0.setStrokeWidth(f);
            if (this.f1) {
                super.v0(f);
            }
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // gb0.i, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.T0 != i) {
            this.T0 = i;
            invalidateSelf();
        }
    }

    @Override // gb0.i, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.U0 != colorFilter) {
            this.U0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // gb0.i, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.W0 != colorStateList) {
            this.W0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // gb0.i, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.X0 != mode) {
            this.X0 = mode;
            this.V0 = com.google.android.material.drawable.a.m(this, this.W0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (h3()) {
            visible |= this.T.setVisible(z, z2);
        }
        if (g3()) {
            visible |= this.r0.setVisible(z, z2);
        }
        if (i3()) {
            visible |= this.Z.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public TextUtils.TruncateAt t1() {
        return this.c1;
    }

    public void t2(int i) {
        s2(this.D0.getResources().getDimension(i));
    }

    public h u1() {
        return this.u0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public float v1() {
        return this.x0;
    }

    public void v2(Drawable drawable) {
        Drawable drawableJ1 = j1();
        if (drawableJ1 != drawable) {
            float fI0 = I0();
            this.Z = drawable != null ? n4.a.r(drawable).mutate() : null;
            l3();
            float fI1 = I0();
            j3(drawableJ1);
            if (i3()) {
                C0(this.Z);
            }
            invalidateSelf();
            if (fI0 != fI1) {
                N1();
            }
        }
    }

    public float w1() {
        return this.w0;
    }

    public void w2(CharSequence charSequence) {
        if (this.o0 != charSequence) {
            this.o0 = v4.a.c().h(charSequence);
            invalidateSelf();
        }
    }

    public ColorStateList x1() {
        return this.Q;
    }

    public void x2(float f) {
        if (this.B0 != f) {
            this.B0 = f;
            invalidateSelf();
            if (i3()) {
                N1();
            }
        }
    }

    public h y1() {
        return this.t0;
    }

    public void y2(int i) {
        x2(this.D0.getResources().getDimension(i));
    }

    public CharSequence z1() {
        return this.R;
    }

    public void z2(int i) {
        v2(j.a.b(this.D0, i));
    }
}
