package com.google.android.material.chip;

import aa0.h;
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
import com.google.android.material.internal.j;
import com.google.android.material.internal.l;
import com.google.android.material.internal.o;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import ma0.c;
import ma0.d;
import pa0.i;
import z90.m;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public class a extends i implements Drawable.Callback, j.b {
    private static final int[] g1 = {R.attr.state_enabled};
    private static final ShapeDrawable h1 = new ShapeDrawable(new OvalShape());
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
    private ColorStateList P;
    private int P0;
    private CharSequence Q;
    private int Q0;
    private boolean R;
    private boolean R0;
    private Drawable S;
    private int S0;
    private ColorStateList T;
    private int T0;
    private float U;
    private ColorFilter U0;
    private boolean V;
    private PorterDuffColorFilter V0;
    private boolean W;
    private ColorStateList W0;
    private Drawable X;
    private PorterDuff.Mode X0;
    private Drawable Y;
    private int[] Y0;
    private ColorStateList Z;
    private boolean Z0;
    private float a0;
    private ColorStateList a1;
    private CharSequence b0;
    private WeakReference<InterfaceC0003a> b1;
    private boolean c0;
    private TextUtils.TruncateAt c1;
    private boolean d0;
    private boolean d1;
    private Drawable e0;
    private int e1;
    private ColorStateList f0;
    private boolean f1;
    private h g0;
    private h h0;
    private float i0;
    private float j0;
    private float k0;
    private float l0;
    private float m0;
    private float n0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    public interface InterfaceC0003a {
        void a();
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        this.Q = "";
        jVar.g().density = context.getResources().getDisplayMetrics().density;
        this.F0 = null;
        int[] iArr = g1;
        setState(iArr);
        E2(iArr);
        this.d1 = true;
        h1.setTint(-1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void C0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        j4.a.m(drawable, j4.a.f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.X) {
            if (drawable.isStateful()) {
                drawable.setState(o1());
            }
            drawable.setTintList(this.Z);
            return;
        }
        Drawable drawable2 = this.S;
        if (drawable == drawable2 && this.V) {
            drawable2.setTintList(this.T);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void D0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (h3() || g3()) {
            float f = this.i0 + this.j0;
            float fS1 = s1();
            if (j4.a.f(this) == 0) {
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

    /* JADX WARN: Multi-variable type inference failed */
    private void F0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (i3()) {
            float f = this.C0 + this.B0 + this.a0 + this.n0 + this.m0;
            if (j4.a.f(this) == 0) {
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

    /* JADX WARN: Multi-variable type inference failed */
    private void G0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (i3()) {
            float f = this.C0 + this.B0;
            if (j4.a.f(this) == 0) {
                float f2 = rect.right - f;
                rectF.right = f2;
                rectF.left = f2 - this.a0;
            } else {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + this.a0;
            }
            float fExactCenterY = rect.exactCenterY();
            float f4 = this.a0;
            float f5 = fExactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void H0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (i3()) {
            float f = this.C0 + this.B0 + this.a0 + this.n0 + this.m0;
            if (j4.a.f(this) == 0) {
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

    /* JADX WARN: Multi-variable type inference failed */
    private void J0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.Q != null) {
            float fE0 = this.i0 + E0() + this.l0;
            float fI0 = this.C0 + I0() + this.m0;
            if (j4.a.f(this) == 0) {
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
        return this.d0 && this.e0 != null && this.c0;
    }

    private void M1(AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayI = l.i(this.D0, attributeSet, m.L0, i, i2, new int[0]);
        this.f1 = typedArrayI.hasValue(m.w1);
        u2(c.a(this.D0, typedArrayI, m.j1));
        Y1(c.a(this.D0, typedArrayI, m.W0));
        m2(typedArrayI.getDimension(m.e1, 0.0f));
        if (typedArrayI.hasValue(m.X0)) {
            a2(typedArrayI.getDimension(m.X0, 0.0f));
        }
        q2(c.a(this.D0, typedArrayI, m.h1));
        s2(typedArrayI.getDimension(m.i1, 0.0f));
        R2(c.a(this.D0, typedArrayI, m.v1));
        W2(typedArrayI.getText(m.Q0));
        d dVarG = c.g(this.D0, typedArrayI, m.M0);
        dVarG.o(typedArrayI.getDimension(m.N0, dVarG.k()));
        X2(dVarG);
        int i3 = typedArrayI.getInt(m.O0, 0);
        if (i3 == 1) {
            J2(TextUtils.TruncateAt.START);
        } else if (i3 == 2) {
            J2(TextUtils.TruncateAt.MIDDLE);
        } else if (i3 == 3) {
            J2(TextUtils.TruncateAt.END);
        }
        l2(typedArrayI.getBoolean(m.d1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            l2(typedArrayI.getBoolean(m.a1, false));
        }
        e2(c.d(this.D0, typedArrayI, m.Z0));
        if (typedArrayI.hasValue(m.c1)) {
            i2(c.a(this.D0, typedArrayI, m.c1));
        }
        g2(typedArrayI.getDimension(m.b1, -1.0f));
        H2(typedArrayI.getBoolean(m.q1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            H2(typedArrayI.getBoolean(m.l1, false));
        }
        v2(c.d(this.D0, typedArrayI, m.k1));
        F2(c.a(this.D0, typedArrayI, m.p1));
        A2(typedArrayI.getDimension(m.n1, 0.0f));
        Q1(typedArrayI.getBoolean(m.R0, false));
        X1(typedArrayI.getBoolean(m.V0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            X1(typedArrayI.getBoolean(m.T0, false));
        }
        S1(c.d(this.D0, typedArrayI, m.S0));
        if (typedArrayI.hasValue(m.U0)) {
            U1(c.a(this.D0, typedArrayI, m.U0));
        }
        U2(h.c(this.D0, typedArrayI, m.x1));
        K2(h.c(this.D0, typedArrayI, m.s1));
        o2(typedArrayI.getDimension(m.g1, 0.0f));
        O2(typedArrayI.getDimension(m.u1, 0.0f));
        M2(typedArrayI.getDimension(m.t1, 0.0f));
        c3(typedArrayI.getDimension(m.z1, 0.0f));
        Z2(typedArrayI.getDimension(m.y1, 0.0f));
        C2(typedArrayI.getDimension(m.o1, 0.0f));
        x2(typedArrayI.getDimension(m.m1, 0.0f));
        c2(typedArrayI.getDimension(m.Y0, 0.0f));
        Q2(typedArrayI.getDimensionPixelSize(m.P0, Integer.MAX_VALUE));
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
            this.e0.setBounds(0, 0, (int) this.H0.width(), (int) this.H0.height());
            this.e0.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        int i = fa0.a.i(iQ, iQ2);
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
        int colorForState2 = (this.a1 == null || !na0.a.e(iArr)) ? 0 : this.a1.getColorForState(iArr, this.P0);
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
        boolean z2 = F1(getState(), R.attr.state_checked) && this.c0;
        if (this.R0 == z2 || this.e0 == null) {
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
        if (K1(this.S)) {
            state |= this.S.setState(iArr);
        }
        if (K1(this.e0)) {
            state |= this.e0.setState(iArr);
        }
        if (K1(this.X)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.X.setState(iArr3);
        }
        if (K1(this.Y)) {
            state |= this.Y.setState(iArr2);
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
            this.S.setBounds(0, 0, (int) this.H0.width(), (int) this.H0.height());
            this.S.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    private void R0(Canvas canvas, Rect rect) {
        if (this.O <= 0.0f || this.f1) {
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
            this.X.setBounds(0, 0, (int) this.H0.width(), (int) this.H0.height());
            this.Y.setBounds(this.X.getBounds());
            this.Y.jumpToCurrentState();
            this.Y.draw(canvas);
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
            paint.setColor(i4.d.l(-16777216, 127));
            canvas.drawRect(rect, this.F0);
            if (h3() || g3()) {
                D0(rect, this.H0);
                canvas.drawRect(this.H0, this.F0);
            }
            if (this.Q != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.F0);
            } else {
                canvas2 = canvas;
            }
            if (i3()) {
                G0(rect, this.H0);
                canvas2.drawRect(this.H0, this.F0);
            }
            this.F0.setColor(i4.d.l(-65536, 127));
            F0(rect, this.H0);
            canvas2.drawRect(this.H0, this.F0);
            this.F0.setColor(i4.d.l(-16711936, 127));
            H0(rect, this.H0);
            canvas2.drawRect(this.H0, this.F0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void W0(Canvas canvas, Rect rect) {
        if (this.Q != null) {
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
            CharSequence charSequenceEllipsize = this.Q;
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
        return this.d0 && this.e0 != null && this.R0;
    }

    private boolean h3() {
        return this.R && this.S != null;
    }

    private boolean i3() {
        return this.W && this.X != null;
    }

    private void j3(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void k3() {
        this.a1 = this.Z0 ? na0.a.d(this.P) : null;
    }

    private void l3() {
        this.Y = new RippleDrawable(na0.a.d(x1()), this.X, h1);
    }

    private float r1() {
        Drawable drawable = this.R0 ? this.e0 : this.S;
        float f = this.U;
        if (f > 0.0f || drawable == null) {
            return f;
        }
        float fCeil = (float) Math.ceil(o.c(this.D0, 24));
        return ((float) drawable.getIntrinsicHeight()) <= fCeil ? drawable.getIntrinsicHeight() : fCeil;
    }

    private float s1() {
        Drawable drawable = this.R0 ? this.e0 : this.S;
        float f = this.U;
        return (f > 0.0f || drawable == null) ? f : drawable.getIntrinsicWidth();
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        if (this.a0 != f) {
            this.a0 = f;
            invalidateSelf();
            if (i3()) {
                N1();
            }
        }
    }

    public float B1() {
        return this.m0;
    }

    public void B2(int i) {
        A2(this.D0.getResources().getDimension(i));
    }

    public float C1() {
        return this.l0;
    }

    public void C2(float f) {
        if (this.n0 != f) {
            this.n0 = f;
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
        if (h3() || g3()) {
            return this.j0 + s1() + this.k0;
        }
        return 0.0f;
    }

    public boolean E1() {
        return this.Z0;
    }

    /* JADX WARN: Multi-variable type inference failed */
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

    /* JADX WARN: Multi-variable type inference failed */
    public void F2(ColorStateList colorStateList) {
        if (this.Z != colorStateList) {
            this.Z = colorStateList;
            if (i3()) {
                this.X.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public boolean G1() {
        return this.c0;
    }

    public void G2(int i) {
        F2(j.a.a(this.D0, i));
    }

    public boolean H1() {
        return K1(this.X);
    }

    public void H2(boolean z) {
        if (this.W != z) {
            boolean zI3 = i3();
            this.W = z;
            boolean zI4 = i3();
            if (zI3 != zI4) {
                if (zI4) {
                    C0(this.X);
                } else {
                    j3(this.X);
                }
                invalidateSelf();
                N1();
            }
        }
    }

    float I0() {
        if (i3()) {
            return this.n0 + this.a0 + this.B0;
        }
        return 0.0f;
    }

    public boolean I1() {
        return this.W;
    }

    public void I2(InterfaceC0003a interfaceC0003a) {
        this.b1 = new WeakReference<>(interfaceC0003a);
    }

    public void J2(TextUtils.TruncateAt truncateAt) {
        this.c1 = truncateAt;
    }

    public void K2(h hVar) {
        this.h0 = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    Paint.Align L0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.Q != null) {
            float fE0 = this.i0 + E0() + this.l0;
            if (j4.a.f(this) == 0) {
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
        K2(h.d(this.D0, i));
    }

    public void M2(float f) {
        if (this.k0 != f) {
            float fE0 = E0();
            this.k0 = f;
            float fE1 = E0();
            invalidateSelf();
            if (fE0 != fE1) {
                N1();
            }
        }
    }

    protected void N1() {
        InterfaceC0003a interfaceC0003a = this.b1.get();
        if (interfaceC0003a != null) {
            interfaceC0003a.a();
        }
    }

    public void N2(int i) {
        M2(this.D0.getResources().getDimension(i));
    }

    public void O2(float f) {
        if (this.j0 != f) {
            float fE0 = E0();
            this.j0 = f;
            float fE1 = E0();
            invalidateSelf();
            if (fE0 != fE1) {
                N1();
            }
        }
    }

    boolean P1(boolean z) {
        if (this.X != null) {
            return E2(z ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : g1);
        }
        return false;
    }

    public void P2(int i) {
        O2(this.D0.getResources().getDimension(i));
    }

    public void Q1(boolean z) {
        if (this.c0 != z) {
            this.c0 = z;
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

    /* JADX WARN: Multi-variable type inference failed */
    public void R2(ColorStateList colorStateList) {
        if (this.P != colorStateList) {
            this.P = colorStateList;
            k3();
            onStateChange(getState());
        }
    }

    public void S1(Drawable drawable) {
        if (this.e0 != drawable) {
            float fE0 = E0();
            this.e0 = drawable;
            float fE1 = E0();
            j3(this.e0);
            C0(this.e0);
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

    /* JADX WARN: Multi-variable type inference failed */
    public void U1(ColorStateList colorStateList) {
        if (this.f0 != colorStateList) {
            this.f0 = colorStateList;
            if (M0()) {
                this.e0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void U2(h hVar) {
        this.g0 = hVar;
    }

    public void V1(int i) {
        U1(j.a.a(this.D0, i));
    }

    public void V2(int i) {
        U2(h.d(this.D0, i));
    }

    public void W1(int i) {
        X1(this.D0.getResources().getBoolean(i));
    }

    public void W2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.Q, charSequence)) {
            return;
        }
        this.Q = charSequence;
        this.K0.m(true);
        invalidateSelf();
        N1();
    }

    public Drawable X0() {
        return this.e0;
    }

    public void X1(boolean z) {
        if (this.d0 != z) {
            boolean zG3 = g3();
            this.d0 = z;
            boolean zG4 = g3();
            if (zG3 != zG4) {
                if (zG4) {
                    C0(this.e0);
                } else {
                    j3(this.e0);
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
        return this.f0;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        if (this.m0 != f) {
            this.m0 = f;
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
        Drawable drawable = this.S;
        if (drawable != null) {
            return j4.a.q(drawable);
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
        if (this.l0 != f) {
            this.l0 = f;
            invalidateSelf();
            N1();
        }
    }

    public float d1() {
        return this.U;
    }

    public void d2(int i) {
        c2(this.D0.getResources().getDimension(i));
    }

    public void d3(int i) {
        c3(this.D0.getResources().getDimension(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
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
            iA = ca0.a.a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i);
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
        return this.T;
    }

    public void e2(Drawable drawable) {
        Drawable drawableC1 = c1();
        if (drawableC1 != drawable) {
            float fE0 = E0();
            this.S = drawable != null ? j4.a.r(drawable).mutate() : null;
            float fE1 = E0();
            j3(drawableC1);
            if (h3()) {
                C0(this.S);
            }
            invalidateSelf();
            if (fE0 != fE1) {
                N1();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        return this.i0;
    }

    public void g2(float f) {
        if (this.U != f) {
            float fE0 = E0();
            this.U = f;
            float fE1 = E0();
            invalidateSelf();
            if (fE0 != fE1) {
                N1();
            }
        }
    }

    public int getAlpha() {
        return this.T0;
    }

    public ColorFilter getColorFilter() {
        return this.U0;
    }

    public int getIntrinsicHeight() {
        return (int) this.L;
    }

    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.i0 + E0() + this.l0 + this.K0.h(z1().toString()) + this.m0 + I0() + this.C0), this.e1);
    }

    public int getOpacity() {
        return -3;
    }

    /* JADX WARN: Multi-variable type inference failed */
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

    /* JADX WARN: Multi-variable type inference failed */
    public void i2(ColorStateList colorStateList) {
        this.V = true;
        if (this.T != colorStateList) {
            this.T = colorStateList;
            if (h3()) {
                this.S.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    public boolean isStateful() {
        if (J1(this.J) || J1(this.K) || J1(this.N)) {
            return true;
        }
        return (this.Z0 && J1(this.a1)) || L1(this.K0.e()) || M0() || K1(this.S) || K1(this.e0) || J1(this.W0);
    }

    public Drawable j1() {
        Drawable drawable = this.X;
        if (drawable != null) {
            return j4.a.q(drawable);
        }
        return null;
    }

    public void j2(int i) {
        i2(j.a.a(this.D0, i));
    }

    public CharSequence k1() {
        return this.b0;
    }

    public void k2(int i) {
        l2(this.D0.getResources().getBoolean(i));
    }

    public float l1() {
        return this.B0;
    }

    public void l2(boolean z) {
        if (this.R != z) {
            boolean zH3 = h3();
            this.R = z;
            boolean zH4 = h3();
            if (zH3 != zH4) {
                if (zH4) {
                    C0(this.S);
                } else {
                    j3(this.S);
                }
                invalidateSelf();
                N1();
            }
        }
    }

    public float m1() {
        return this.a0;
    }

    public void m2(float f) {
        if (this.L != f) {
            this.L = f;
            invalidateSelf();
            N1();
        }
    }

    public float n1() {
        return this.n0;
    }

    public void n2(int i) {
        m2(this.D0.getResources().getDimension(i));
    }

    public int[] o1() {
        return this.Y0;
    }

    public void o2(float f) {
        if (this.i0 != f) {
            this.i0 = f;
            invalidateSelf();
            N1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super/*android.graphics.drawable.Drawable*/.onLayoutDirectionChanged(i);
        if (h3()) {
            zOnLayoutDirectionChanged |= j4.a.m(this.S, i);
        }
        if (g3()) {
            zOnLayoutDirectionChanged |= j4.a.m(this.e0, i);
        }
        if (i3()) {
            zOnLayoutDirectionChanged |= j4.a.m(this.X, i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected boolean onLevelChange(int i) {
        boolean zOnLevelChange = super/*android.graphics.drawable.Drawable*/.onLevelChange(i);
        if (h3()) {
            zOnLevelChange |= this.S.setLevel(i);
        }
        if (g3()) {
            zOnLevelChange |= this.e0.setLevel(i);
        }
        if (i3()) {
            zOnLevelChange |= this.X.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // com.google.android.material.internal.j.b
    public boolean onStateChange(int[] iArr) {
        if (this.f1) {
            super.onStateChange(iArr);
        }
        return O1(iArr, o1());
    }

    public ColorStateList p1() {
        return this.Z;
    }

    public void p2(int i) {
        o2(this.D0.getResources().getDimension(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void q1(RectF rectF) {
        H0(getBounds(), rectF);
    }

    /* JADX WARN: Multi-variable type inference failed */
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    public void setAlpha(int i) {
        if (this.T0 != i) {
            this.T0 = i;
            invalidateSelf();
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        if (this.U0 != colorFilter) {
            this.U0 = colorFilter;
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTintList(ColorStateList colorStateList) {
        if (this.W0 != colorStateList) {
            this.W0 = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.X0 != mode) {
            this.X0 = mode;
            this.V0 = com.google.android.material.drawable.a.m(this, this.W0, mode);
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super/*android.graphics.drawable.Drawable*/.setVisible(z, z2);
        if (h3()) {
            visible |= this.S.setVisible(z, z2);
        }
        if (g3()) {
            visible |= this.e0.setVisible(z, z2);
        }
        if (i3()) {
            visible |= this.X.setVisible(z, z2);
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
        return this.h0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public float v1() {
        return this.k0;
    }

    public void v2(Drawable drawable) {
        Drawable drawableJ1 = j1();
        if (drawableJ1 != drawable) {
            float fI0 = I0();
            this.X = drawable != null ? j4.a.r(drawable).mutate() : null;
            l3();
            float fI1 = I0();
            j3(drawableJ1);
            if (i3()) {
                C0(this.X);
            }
            invalidateSelf();
            if (fI0 != fI1) {
                N1();
            }
        }
    }

    public float w1() {
        return this.j0;
    }

    public void w2(CharSequence charSequence) {
        if (this.b0 != charSequence) {
            this.b0 = r4.a.c().h(charSequence);
            invalidateSelf();
        }
    }

    public ColorStateList x1() {
        return this.P;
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
        return this.g0;
    }

    public void y2(int i) {
        x2(this.D0.getResources().getDimension(i));
    }

    public CharSequence z1() {
        return this.Q;
    }

    public void z2(int i) {
        v2(j.a.b(this.D0, i));
    }
}
