package gb0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.BitSet;

/* JADX INFO: loaded from: classes30.dex */
@Instrumented
public class i extends Drawable implements q {
    private static final String F = "i";
    static final n G = n.a().q(0, BitmapDescriptorFactory.HUE_RED).m();
    private static final Paint H;
    private static final e[] I;
    private n5.j A;
    n5.i[] B;
    private float[] C;
    private float[] D;
    private d E;
    private final n.c a;
    private c b;
    private final p.g[] c;
    private final p.g[] d;
    private final BitSet e;
    private boolean f;
    private boolean g;
    private final Matrix h;
    private final Path i;
    private final Path j;
    private final RectF k;
    private final RectF l;
    private final Region m;
    private final Region n;
    private final Paint o;
    private final Paint p;
    private final fb0.a q;
    private final o.b r;
    private final o s;
    private PorterDuffColorFilter t;
    private PorterDuffColorFilter u;
    private int v;
    private final RectF w;
    private boolean x;
    private boolean y;
    private n z;

    class a implements n.c {
        a() {
        }

        @Override // gb0.n.c
        public gb0.d a(gb0.d dVar) {
            return dVar instanceof l ? dVar : new gb0.b(-i.this.M(), dVar);
        }
    }

    class b implements o.b {
        b() {
        }

        @Override // gb0.o.b
        public void a(p pVar, Matrix matrix, int i) {
            i.this.e.set(i + 4, pVar.e());
            i.this.d[i] = pVar.f(matrix);
        }

        @Override // gb0.o.b
        public void b(p pVar, Matrix matrix, int i) {
            i.this.e.set(i, pVar.e());
            i.this.c[i] = pVar.f(matrix);
        }
    }

    public interface d {
        void a(float f);
    }

    private static class e extends n5.f<i> {
        private final int b;

        e(int i) {
            super("cornerSizeAtIndex" + i);
            this.b = i;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(i iVar) {
            return iVar.C != null ? iVar.C[this.b] : BitmapDescriptorFactory.HUE_RED;
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(i iVar, float f) {
            if (iVar.C == null || iVar.C[this.b] == f) {
                return;
            }
            iVar.C[this.b] = f;
            if (iVar.E != null) {
                iVar.E.a(iVar.B());
            }
            iVar.invalidateSelf();
        }
    }

    static {
        int i = 0;
        Paint paint = new Paint(1);
        H = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        I = new e[4];
        while (true) {
            e[] eVarArr = I;
            if (i >= eVarArr.length) {
                return;
            }
            eVarArr[i] = new e(i);
            i++;
        }
    }

    public i() {
        this(new n());
    }

    private RectF A() {
        this.l.set(z());
        float fM = M();
        this.l.inset(fM, fM);
        return this.l;
    }

    private boolean A0() {
        PorterDuffColorFilter porterDuffColorFilter = this.t;
        PorterDuffColorFilter porterDuffColorFilter2 = this.u;
        c cVar = this.b;
        this.t = p(cVar.h, cVar.i, this.o, true);
        c cVar2 = this.b;
        this.u = p(cVar2.g, cVar2.i, this.p, false);
        c cVar3 = this.b;
        if (cVar3.v) {
            this.q.d(cVar3.h.getColorForState(getState(), 0));
        }
        return (x4.d.a(porterDuffColorFilter, this.t) && x4.d.a(porterDuffColorFilter2, this.u)) ? false : true;
    }

    private void B0() {
        float fS = S();
        this.b.s = (int) Math.ceil(0.75f * fS);
        this.b.t = (int) Math.ceil(fS * 0.25f);
        A0();
        X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float M() {
        return V() ? this.p.getStrokeWidth() / 2.0f : BitmapDescriptorFactory.HUE_RED;
    }

    private boolean T() {
        c cVar = this.b;
        int i = cVar.r;
        if (i == 1 || cVar.s <= 0) {
            return false;
        }
        return i == 2 || d0();
    }

    private boolean U() {
        Paint.Style style = this.b.w;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean V() {
        Paint.Style style = this.b.w;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.p.getStrokeWidth() > BitmapDescriptorFactory.HUE_RED;
    }

    private void X() {
        super.invalidateSelf();
    }

    private void a0(Canvas canvas) {
        if (T()) {
            canvas.save();
            c0(canvas);
            if (!this.x) {
                s(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.w.width() - getBounds().width());
            int iHeight = (int) (this.w.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.w.width()) + (this.b.s * 2) + iWidth, ((int) this.w.height()) + (this.b.s * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f = (getBounds().left - this.b.s) - iWidth;
            float f2 = (getBounds().top - this.b.s) - iHeight;
            canvas2.translate(-f, -f2);
            s(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f, f2, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    private static int b0(int i, int i2) {
        return (i * (i2 + (i2 >>> 7))) >>> 8;
    }

    private void c0(Canvas canvas) {
        canvas.translate(H(), I());
    }

    private PorterDuffColorFilter j(Paint paint, boolean z) {
        if (!z) {
            return null;
        }
        int color = paint.getColor();
        int iQ = q(color);
        this.v = iQ;
        if (iQ != color) {
            return new PorterDuffColorFilter(iQ, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    private void k(RectF rectF, Path path) {
        l(rectF, path);
        if (this.b.k != 1.0f) {
            this.h.reset();
            Matrix matrix = this.h;
            float f = this.b.k;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.h);
        }
        path.computeBounds(this.w, true);
    }

    private float m(RectF rectF, n nVar, float[] fArr) {
        if (fArr == null) {
            if (nVar.v(rectF)) {
                return nVar.r().a(rectF);
            }
            return -1.0f;
        }
        if (ab0.a.a(fArr) && nVar.u()) {
            return fArr[0];
        }
        return -1.0f;
    }

    private void n() {
        z0();
        this.s.f(this.z, this.D, this.b.l, A(), null, this.j);
    }

    private PorterDuffColorFilter o(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = q(colorForState);
        }
        this.v = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    private PorterDuffColorFilter p(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        return (colorStateList == null || mode == null) ? j(paint, z) : o(colorStateList, mode, z);
    }

    public static i r(Context context, float f, ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(wa0.a.c(context, qa0.c.colorSurface, i.class.getSimpleName()));
        }
        i iVar = new i();
        iVar.W(context);
        iVar.i0(colorStateList);
        iVar.h0(f);
        return iVar;
    }

    private void s(Canvas canvas) {
        if (this.e.cardinality() > 0) {
            LogInstrumentation.w(F, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.b.t != 0) {
            canvas.drawPath(this.i, this.q.c());
        }
        for (int i = 0; i < 4; i++) {
            this.c[i].b(this.q, this.b.s, canvas);
            this.d[i].b(this.q, this.b.s, canvas);
        }
        if (this.x) {
            int iH = H();
            int I2 = I();
            canvas.translate(-iH, -I2);
            canvas.drawPath(this.i, H);
            canvas.translate(iH, I2);
        }
    }

    private void t(Canvas canvas) {
        v(canvas, this.o, this.i, this.b.a, this.C, z());
    }

    private void v(Canvas canvas, Paint paint, Path path, n nVar, float[] fArr, RectF rectF) {
        float fM = m(rectF, nVar, fArr);
        if (fM < BitmapDescriptorFactory.HUE_RED) {
            canvas.drawPath(path, paint);
        } else {
            float f = fM * this.b.l;
            canvas.drawRoundRect(rectF, f, f, paint);
        }
    }

    private boolean w0(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.b.e == null || color2 == (colorForState2 = this.b.e.getColorForState(iArr, (color2 = this.o.getColor())))) {
            z = false;
        } else {
            this.o.setColor(colorForState2);
            z = true;
        }
        if (this.b.f == null || color == (colorForState = this.b.f.getColorForState(iArr, (color = this.p.getColor())))) {
            return z;
        }
        this.p.setColor(colorForState);
        return true;
    }

    private void x0(int[] iArr) {
        y0(iArr, false);
    }

    private void y0(int[] iArr, boolean z) {
        RectF rectFZ = z();
        if (this.b.b == null || rectFZ.isEmpty()) {
            return;
        }
        boolean z2 = z | (this.A == null);
        if (this.C == null) {
            this.C = new float[4];
        }
        n nVarD = this.b.b.d(iArr);
        for (int i = 0; i < 4; i++) {
            float fA = this.s.h(i, nVarD).a(rectFZ);
            if (z2) {
                this.C[i] = fA;
            }
            n5.i iVar = this.B[i];
            if (iVar != null) {
                iVar.t(fA);
                if (z2) {
                    this.B[i].z();
                }
            }
        }
        if (z2) {
            invalidateSelf();
        }
    }

    private void z0() {
        this.z = K().z(this.a);
        float[] fArr = this.C;
        if (fArr == null) {
            this.D = null;
            return;
        }
        if (this.D == null) {
            this.D = new float[fArr.length];
        }
        float fM = M();
        int i = 0;
        while (true) {
            float[] fArr2 = this.C;
            if (i >= fArr2.length) {
                return;
            }
            this.D[i] = Math.max(BitmapDescriptorFactory.HUE_RED, fArr2[i] - fM);
            i++;
        }
    }

    public float B() {
        float[] fArr = this.C;
        if (fArr != null) {
            return (((fArr[3] + fArr[2]) - fArr[1]) - fArr[0]) / 2.0f;
        }
        RectF rectFZ = z();
        return (((this.s.h(3, K()).a(rectFZ) + this.s.h(2, K()).a(rectFZ)) - this.s.h(1, K()).a(rectFZ)) - this.s.h(0, K()).a(rectFZ)) / 2.0f;
    }

    public float C() {
        return this.b.p;
    }

    public ColorStateList D() {
        return this.b.e;
    }

    public float E() {
        return this.b.l;
    }

    public float F() {
        return this.b.o;
    }

    public int G() {
        return this.v;
    }

    public int H() {
        c cVar = this.b;
        return (int) (((double) cVar.t) * Math.sin(Math.toRadians(cVar.u)));
    }

    public int I() {
        c cVar = this.b;
        return (int) (((double) cVar.t) * Math.cos(Math.toRadians(cVar.u)));
    }

    public int J() {
        return this.b.s;
    }

    public n K() {
        return this.b.a;
    }

    public ColorStateList L() {
        return this.b.f;
    }

    public float N() {
        return this.b.m;
    }

    public ColorStateList O() {
        return this.b.h;
    }

    public float P() {
        float[] fArr = this.C;
        return fArr != null ? fArr[3] : this.b.a.r().a(z());
    }

    public float Q() {
        float[] fArr = this.C;
        return fArr != null ? fArr[0] : this.b.a.t().a(z());
    }

    public float R() {
        return this.b.q;
    }

    public float S() {
        return C() + R();
    }

    public void W(Context context) {
        this.b.c = new ya0.a(context);
        B0();
    }

    public boolean Y() {
        ya0.a aVar = this.b.c;
        return aVar != null && aVar.e();
    }

    public boolean Z() {
        if (this.b.a.v(z())) {
            return true;
        }
        float[] fArr = this.C;
        return fArr != null && ab0.a.a(fArr) && this.b.a.u();
    }

    public boolean d0() {
        if (Z()) {
            return false;
        }
        this.i.isConvex();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.o.setColorFilter(this.t);
        int alpha = this.o.getAlpha();
        this.o.setAlpha(b0(alpha, this.b.n));
        this.p.setColorFilter(this.u);
        this.p.setStrokeWidth(this.b.m);
        int alpha2 = this.p.getAlpha();
        this.p.setAlpha(b0(alpha2, this.b.n));
        if (U()) {
            if (this.f) {
                k(z(), this.i);
                this.f = false;
            }
            a0(canvas);
            t(canvas);
        }
        if (V()) {
            if (this.g) {
                n();
                this.g = false;
            }
            w(canvas);
        }
        this.o.setAlpha(alpha);
        this.p.setAlpha(alpha2);
    }

    public void e0(float f) {
        setShapeAppearanceModel(this.b.a.x(f));
    }

    public void f0(gb0.d dVar) {
        setShapeAppearanceModel(this.b.a.y(dVar));
    }

    public void g0(n5.j jVar) {
        if (this.A == jVar) {
            return;
        }
        this.A = jVar;
        int i = 0;
        while (true) {
            n5.i[] iVarArr = this.B;
            if (i >= iVarArr.length) {
                y0(getState(), true);
                invalidateSelf();
                return;
            } else {
                if (iVarArr[i] == null) {
                    iVarArr[i] = new n5.i(this, I[i]);
                }
                this.B[i].y(new n5.j().f(jVar.a()).h(jVar.c()));
                i++;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.b.n;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.b.r == 2) {
            return;
        }
        RectF rectFZ = z();
        if (rectFZ.isEmpty()) {
            return;
        }
        float fM = m(rectFZ, this.b.a, this.C);
        if (fM >= BitmapDescriptorFactory.HUE_RED) {
            outline.setRoundRect(getBounds(), fM * this.b.l);
            return;
        }
        if (this.f) {
            k(rectFZ, this.i);
            this.f = false;
        }
        com.google.android.material.drawable.a.j(outline, this.i);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.b.j;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.m.set(getBounds());
        k(z(), this.i);
        this.n.setPath(this.i, this.m);
        this.m.op(this.n, Region.Op.DIFFERENCE);
        return this.m;
    }

    public void h0(float f) {
        c cVar = this.b;
        if (cVar.p != f) {
            cVar.p = f;
            B0();
        }
    }

    public void i0(ColorStateList colorStateList) {
        c cVar = this.b;
        if (cVar.e != colorStateList) {
            cVar.e = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f = true;
        this.g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.b.h;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.b.g;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.b.f;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.b.e;
        if (colorStateList4 != null && colorStateList4.isStateful()) {
            return true;
        }
        s sVar = this.b.b;
        return sVar != null && sVar.f();
    }

    public void j0(float f) {
        c cVar = this.b;
        if (cVar.l != f) {
            cVar.l = f;
            this.f = true;
            this.g = true;
            invalidateSelf();
        }
    }

    public void k0(d dVar) {
        this.E = dVar;
    }

    protected final void l(RectF rectF, Path path) {
        o oVar = this.s;
        c cVar = this.b;
        oVar.f(cVar.a, this.C, cVar.l, rectF, this.r, path);
    }

    public void l0(int i, int i2, int i3, int i4) {
        c cVar = this.b;
        if (cVar.j == null) {
            cVar.j = new Rect();
        }
        this.b.j.set(i, i2, i3, i4);
        invalidateSelf();
    }

    public void m0(float f) {
        c cVar = this.b;
        if (cVar.o != f) {
            cVar.o = f;
            B0();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.b = new c(this.b);
        return this;
    }

    public void n0(boolean z) {
        this.x = z;
    }

    public void o0(int i) {
        this.q.d(i);
        this.b.v = false;
        X();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f = true;
        this.g = true;
        super.onBoundsChange(rect);
        if (this.b.b != null && !rect.isEmpty()) {
            y0(getState(), this.y);
        }
        this.y = rect.isEmpty();
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.j.b
    protected boolean onStateChange(int[] iArr) {
        if (this.b.b != null) {
            x0(iArr);
        }
        boolean z = w0(iArr) || A0();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public void p0(int i) {
        c cVar = this.b;
        if (cVar.r != i) {
            cVar.r = i;
            X();
        }
    }

    protected int q(int i) {
        float fS = S() + F();
        ya0.a aVar = this.b.c;
        return aVar != null ? aVar.c(i, fS) : i;
    }

    @Deprecated
    public void q0(int i) {
        this.b.s = i;
    }

    public void r0(s sVar) {
        c cVar = this.b;
        if (cVar.b != sVar) {
            cVar.b = sVar;
            y0(getState(), true);
            invalidateSelf();
        }
    }

    public void s0(float f, int i) {
        v0(f);
        u0(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        c cVar = this.b;
        if (cVar.n != i) {
            cVar.n = i;
            X();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.b.d = colorFilter;
        X();
    }

    @Override // gb0.q
    public void setShapeAppearanceModel(n nVar) {
        c cVar = this.b;
        cVar.a = nVar;
        cVar.b = null;
        this.C = null;
        this.D = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.b.h = colorStateList;
        A0();
        X();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.b;
        if (cVar.i != mode) {
            cVar.i = mode;
            A0();
            X();
        }
    }

    public void t0(float f, ColorStateList colorStateList) {
        v0(f);
        u0(colorStateList);
    }

    protected void u(Canvas canvas, Paint paint, Path path, RectF rectF) {
        v(canvas, paint, path, this.b.a, this.C, rectF);
    }

    public void u0(ColorStateList colorStateList) {
        c cVar = this.b;
        if (cVar.f != colorStateList) {
            cVar.f = colorStateList;
            onStateChange(getState());
        }
    }

    public void v0(float f) {
        this.b.m = f;
        invalidateSelf();
    }

    protected void w(Canvas canvas) {
        v(canvas, this.p, this.j, this.z, this.D, A());
    }

    public float x() {
        float[] fArr = this.C;
        return fArr != null ? fArr[2] : this.b.a.j().a(z());
    }

    public float y() {
        float[] fArr = this.C;
        return fArr != null ? fArr[1] : this.b.a.l().a(z());
    }

    protected RectF z() {
        this.k.set(getBounds());
        return this.k;
    }

    public i(Context context, AttributeSet attributeSet, int i, int i2) {
        this(n.e(context, attributeSet, i, i2).m());
    }

    public i(n nVar) {
        this(new c(nVar, null));
    }

    protected i(c cVar) {
        o oVar;
        this.a = new a();
        this.c = new p.g[4];
        this.d = new p.g[4];
        this.e = new BitSet(8);
        this.h = new Matrix();
        this.i = new Path();
        this.j = new Path();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new Region();
        this.n = new Region();
        Paint paint = new Paint(1);
        this.o = paint;
        Paint paint2 = new Paint(1);
        this.p = paint2;
        this.q = new fb0.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            oVar = o.l();
        } else {
            oVar = new o();
        }
        this.s = oVar;
        this.w = new RectF();
        this.x = true;
        this.y = true;
        this.B = new n5.i[4];
        this.b = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        A0();
        w0(getState());
        this.r = new b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static class c extends Drawable.ConstantState {
        n a;
        s b;
        ya0.a c;
        ColorFilter d;
        ColorStateList e;
        ColorStateList f;
        ColorStateList g;
        ColorStateList h;
        PorterDuff.Mode i;
        Rect j;
        float k;
        float l;
        float m;
        int n;
        float o;
        float p;
        float q;
        int r;
        int s;
        int t;
        int u;
        boolean v;
        Paint.Style w;

        public c(n nVar, ya0.a aVar) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = PorterDuff.Mode.SRC_IN;
            this.j = null;
            this.k = 1.0f;
            this.l = 1.0f;
            this.n = 255;
            this.o = BitmapDescriptorFactory.HUE_RED;
            this.p = BitmapDescriptorFactory.HUE_RED;
            this.q = BitmapDescriptorFactory.HUE_RED;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = 0;
            this.v = false;
            this.w = Paint.Style.FILL_AND_STROKE;
            this.a = nVar;
            this.c = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            i iVar = new i(this);
            iVar.f = true;
            iVar.g = true;
            return iVar;
        }

        public c(c cVar) {
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = PorterDuff.Mode.SRC_IN;
            this.j = null;
            this.k = 1.0f;
            this.l = 1.0f;
            this.n = 255;
            this.o = BitmapDescriptorFactory.HUE_RED;
            this.p = BitmapDescriptorFactory.HUE_RED;
            this.q = BitmapDescriptorFactory.HUE_RED;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = 0;
            this.v = false;
            this.w = Paint.Style.FILL_AND_STROKE;
            this.a = cVar.a;
            this.b = cVar.b;
            this.c = cVar.c;
            this.m = cVar.m;
            this.d = cVar.d;
            this.e = cVar.e;
            this.f = cVar.f;
            this.i = cVar.i;
            this.h = cVar.h;
            this.n = cVar.n;
            this.k = cVar.k;
            this.t = cVar.t;
            this.r = cVar.r;
            this.v = cVar.v;
            this.l = cVar.l;
            this.o = cVar.o;
            this.p = cVar.p;
            this.q = cVar.q;
            this.s = cVar.s;
            this.u = cVar.u;
            this.g = cVar.g;
            this.w = cVar.w;
            if (cVar.j != null) {
                this.j = new Rect(cVar.j);
            }
        }
    }
}
