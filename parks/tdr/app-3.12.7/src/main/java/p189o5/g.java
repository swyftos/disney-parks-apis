package p189o5;

import android.annotation.TargetApi;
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
import android.util.Log;
import com.google.android.material.R$attr;
import java.util.BitSet;

/* JADX INFO: compiled from: MaterialShapeDrawable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class g extends Drawable implements n {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f49333x = "g";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Paint f49334y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f49335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m.g[] f49336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m.g[] f49337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BitSet f49338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f49339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Matrix f49340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f49341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Path f49342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final RectF f49343i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final RectF f49344j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Region f49345k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Region f49346l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private k f49347m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Paint f49348n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Paint f49349o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p176n5.a f49350p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final l.b f49351q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final l f49352r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private PorterDuffColorFilter f49353s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private PorterDuffColorFilter f49354t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f49355u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final RectF f49356v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f49357w;

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    class a implements l.b {
        a() {
        }

        @Override // o5.l.b
        public void a(m mVar, Matrix matrix, int i10) {
            g.this.f49338d.set(i10, mVar.e());
            g.this.f49336b[i10] = mVar.f(matrix);
        }

        @Override // o5.l.b
        public void b(m mVar, Matrix matrix, int i10) {
            g.this.f49338d.set(i10 + 4, mVar.e());
            g.this.f49337c[i10] = mVar.f(matrix);
        }
    }

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    class b implements k.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f49359a;

        b(float f10) {
            this.f49359a = f10;
        }

        @Override // o5.k.c
        public p189o5.c a(p189o5.c cVar) {
            return cVar instanceof i ? cVar : new p189o5.b(this.f49359a, cVar);
        }
    }

    static {
        Paint paint = new Paint(1);
        f49334y = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    /* synthetic */ g(c cVar, a aVar) {
        this(cVar);
    }

    private float F() {
        if (N()) {
            return this.f49349o.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean L() {
        c cVar = this.f49335a;
        int i10 = cVar.f49377q;
        if (i10 == 1 || cVar.f49378r <= 0) {
            return false;
        }
        return i10 == 2 || V();
    }

    private boolean M() {
        Paint.Style style = this.f49335a.f49382v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean N() {
        Paint.Style style = this.f49335a.f49382v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f49349o.getStrokeWidth() > 0.0f;
    }

    private void P() {
        super.invalidateSelf();
    }

    private void S(Canvas canvas) {
        if (L()) {
            canvas.save();
            U(canvas);
            if (!this.f49357w) {
                n(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.f49356v.width() - getBounds().width());
            int iHeight = (int) (this.f49356v.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.f49356v.width()) + (this.f49335a.f49378r * 2) + iWidth, ((int) this.f49356v.height()) + (this.f49335a.f49378r * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f10 = (getBounds().left - this.f49335a.f49378r) - iWidth;
            float f11 = (getBounds().top - this.f49335a.f49378r) - iHeight;
            canvas2.translate(-f10, -f11);
            n(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f10, f11, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    private static int T(int i10, int i11) {
        return (i10 * (i11 + (i11 >>> 7))) >>> 8;
    }

    private void U(Canvas canvas) {
        canvas.translate(B(), C());
    }

    private PorterDuffColorFilter f(Paint paint, boolean z10) {
        if (!z10) {
            return null;
        }
        int color = paint.getColor();
        int iL = l(color);
        this.f49355u = iL;
        if (iL != color) {
            return new PorterDuffColorFilter(iL, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    private void g(RectF rectF, Path path) {
        h(rectF, path);
        if (this.f49335a.f49370j != 1.0f) {
            this.f49340f.reset();
            Matrix matrix = this.f49340f;
            float f10 = this.f49335a.f49370j;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f49340f);
        }
        path.computeBounds(this.f49356v, true);
    }

    private void i() {
        k kVarY = E().y(new b(-F()));
        this.f49347m = kVarY;
        this.f49352r.d(kVarY, this.f49335a.f49371k, v(), this.f49342h);
    }

    private PorterDuffColorFilter j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z10) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z10) {
            colorForState = l(colorForState);
        }
        this.f49355u = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    private boolean j0(int[] iArr) {
        boolean z10;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f49335a.f49364d == null || color2 == (colorForState2 = this.f49335a.f49364d.getColorForState(iArr, (color2 = this.f49348n.getColor())))) {
            z10 = false;
        } else {
            this.f49348n.setColor(colorForState2);
            z10 = true;
        }
        if (this.f49335a.f49365e == null || color == (colorForState = this.f49335a.f49365e.getColorForState(iArr, (color = this.f49349o.getColor())))) {
            return z10;
        }
        this.f49349o.setColor(colorForState);
        return true;
    }

    private PorterDuffColorFilter k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z10) {
        return (colorStateList == null || mode == null) ? f(paint, z10) : j(colorStateList, mode, z10);
    }

    private boolean k0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f49353s;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f49354t;
        c cVar = this.f49335a;
        this.f49353s = k(cVar.f49367g, cVar.f49368h, this.f49348n, true);
        c cVar2 = this.f49335a;
        this.f49354t = k(cVar2.f49366f, cVar2.f49368h, this.f49349o, false);
        c cVar3 = this.f49335a;
        if (cVar3.f49381u) {
            this.f49350p.d(cVar3.f49367g.getColorForState(getState(), 0));
        }
        return (p146l0.c.a(porterDuffColorFilter, this.f49353s) && p146l0.c.a(porterDuffColorFilter2, this.f49354t)) ? false : true;
    }

    private void l0() {
        float fK = K();
        this.f49335a.f49378r = (int) Math.ceil(0.75f * fK);
        this.f49335a.f49379s = (int) Math.ceil(fK * 0.25f);
        k0();
        P();
    }

    public static g m(Context context, float f10) {
        int iC = p046d5.a.c(context, R$attr.colorSurface, g.class.getSimpleName());
        g gVar = new g();
        gVar.O(context);
        gVar.Z(ColorStateList.valueOf(iC));
        gVar.Y(f10);
        return gVar;
    }

    private void n(Canvas canvas) {
        if (this.f49338d.cardinality() > 0) {
            Log.w(f49333x, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f49335a.f49379s != 0) {
            canvas.drawPath(this.f49341g, this.f49350p.c());
        }
        for (int i10 = 0; i10 < 4; i10++) {
            this.f49336b[i10].b(this.f49350p, this.f49335a.f49378r, canvas);
            this.f49337c[i10].b(this.f49350p, this.f49335a.f49378r, canvas);
        }
        if (this.f49357w) {
            int iB = B();
            int iC = C();
            canvas.translate(-iB, -iC);
            canvas.drawPath(this.f49341g, f49334y);
            canvas.translate(iB, iC);
        }
    }

    private void o(Canvas canvas) {
        q(canvas, this.f49348n, this.f49341g, this.f49335a.f49361a, u());
    }

    private void q(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (!kVar.u(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = kVar.t().a(rectF) * this.f49335a.f49371k;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    private RectF v() {
        this.f49344j.set(u());
        float F10 = F();
        this.f49344j.inset(F10, F10);
        return this.f49344j;
    }

    public int A() {
        return this.f49355u;
    }

    public int B() {
        c cVar = this.f49335a;
        return (int) (((double) cVar.f49379s) * Math.sin(Math.toRadians(cVar.f49380t)));
    }

    public int C() {
        c cVar = this.f49335a;
        return (int) (((double) cVar.f49379s) * Math.cos(Math.toRadians(cVar.f49380t)));
    }

    public int D() {
        return this.f49335a.f49378r;
    }

    public k E() {
        return this.f49335a.f49361a;
    }

    public ColorStateList G() {
        return this.f49335a.f49367g;
    }

    public float H() {
        return this.f49335a.f49361a.r().a(u());
    }

    public float I() {
        return this.f49335a.f49361a.t().a(u());
    }

    public float J() {
        return this.f49335a.f49376p;
    }

    public float K() {
        return w() + J();
    }

    public void O(Context context) {
        this.f49335a.f49362b = new p085g5.a(context);
        l0();
    }

    public boolean Q() {
        p085g5.a aVar = this.f49335a.f49362b;
        return aVar != null && aVar.d();
    }

    public boolean R() {
        return this.f49335a.f49361a.u(u());
    }

    public boolean V() {
        if (R()) {
            return false;
        }
        this.f49341g.isConvex();
        return false;
    }

    public void W(float f10) {
        setShapeAppearanceModel(this.f49335a.f49361a.w(f10));
    }

    public void X(p189o5.c cVar) {
        setShapeAppearanceModel(this.f49335a.f49361a.x(cVar));
    }

    public void Y(float f10) {
        c cVar = this.f49335a;
        if (cVar.f49375o != f10) {
            cVar.f49375o = f10;
            l0();
        }
    }

    public void Z(ColorStateList colorStateList) {
        c cVar = this.f49335a;
        if (cVar.f49364d != colorStateList) {
            cVar.f49364d = colorStateList;
            onStateChange(getState());
        }
    }

    public void a0(float f10) {
        c cVar = this.f49335a;
        if (cVar.f49371k != f10) {
            cVar.f49371k = f10;
            this.f49339e = true;
            invalidateSelf();
        }
    }

    public void b0(int i10, int i11, int i12, int i13) {
        c cVar = this.f49335a;
        if (cVar.f49369i == null) {
            cVar.f49369i = new Rect();
        }
        this.f49335a.f49369i.set(i10, i11, i12, i13);
        invalidateSelf();
    }

    public void c0(float f10) {
        c cVar = this.f49335a;
        if (cVar.f49374n != f10) {
            cVar.f49374n = f10;
            l0();
        }
    }

    public void d0(boolean z10) {
        this.f49357w = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f49348n.setColorFilter(this.f49353s);
        int alpha = this.f49348n.getAlpha();
        this.f49348n.setAlpha(T(alpha, this.f49335a.f49373m));
        this.f49349o.setColorFilter(this.f49354t);
        this.f49349o.setStrokeWidth(this.f49335a.f49372l);
        int alpha2 = this.f49349o.getAlpha();
        this.f49349o.setAlpha(T(alpha2, this.f49335a.f49373m));
        if (this.f49339e) {
            i();
            g(u(), this.f49341g);
            this.f49339e = false;
        }
        S(canvas);
        if (M()) {
            o(canvas);
        }
        if (N()) {
            r(canvas);
        }
        this.f49348n.setAlpha(alpha);
        this.f49349o.setAlpha(alpha2);
    }

    public void e0(int i10) {
        this.f49350p.d(i10);
        this.f49335a.f49381u = false;
        P();
    }

    public void f0(float f10, int i10) {
        i0(f10);
        h0(ColorStateList.valueOf(i10));
    }

    public void g0(float f10, ColorStateList colorStateList) {
        i0(f10);
        h0(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f49335a.f49373m;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f49335a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f49335a.f49377q == 2) {
            return;
        }
        if (R()) {
            outline.setRoundRect(getBounds(), H() * this.f49335a.f49371k);
        } else {
            g(u(), this.f49341g);
            this.f49341g.isConvex();
            try {
                outline.setConvexPath(this.f49341g);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f49335a.f49369i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f49345k.set(getBounds());
        g(u(), this.f49341g);
        this.f49346l.setPath(this.f49341g, this.f49345k);
        this.f49345k.op(this.f49346l, Region.Op.DIFFERENCE);
        return this.f49345k;
    }

    protected final void h(RectF rectF, Path path) {
        l lVar = this.f49352r;
        c cVar = this.f49335a;
        lVar.e(cVar.f49361a, cVar.f49371k, rectF, this.f49351q, path);
    }

    public void h0(ColorStateList colorStateList) {
        c cVar = this.f49335a;
        if (cVar.f49365e != colorStateList) {
            cVar.f49365e = colorStateList;
            onStateChange(getState());
        }
    }

    public void i0(float f10) {
        this.f49335a.f49372l = f10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f49339e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f49335a.f49367g;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f49335a.f49366f;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f49335a.f49365e;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.f49335a.f49364d;
        return colorStateList4 != null && colorStateList4.isStateful();
    }

    protected int l(int i10) {
        float fK = K() + z();
        p085g5.a aVar = this.f49335a.f49362b;
        return aVar != null ? aVar.c(i10, fK) : i10;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f49335a = new c(this.f49335a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f49339e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.k.b
    protected boolean onStateChange(int[] iArr) {
        boolean z10 = j0(iArr) || k0();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    protected void p(Canvas canvas, Paint paint, Path path, RectF rectF) {
        q(canvas, paint, path, this.f49335a.f49361a, rectF);
    }

    protected void r(Canvas canvas) {
        q(canvas, this.f49349o, this.f49342h, this.f49347m, v());
    }

    public float s() {
        return this.f49335a.f49361a.j().a(u());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        c cVar = this.f49335a;
        if (cVar.f49373m != i10) {
            cVar.f49373m = i10;
            P();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f49335a.f49363c = colorFilter;
        P();
    }

    @Override // p189o5.n
    public void setShapeAppearanceModel(k kVar) {
        this.f49335a.f49361a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f49335a.f49367g = colorStateList;
        k0();
        P();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f49335a;
        if (cVar.f49368h != mode) {
            cVar.f49368h = mode;
            k0();
            P();
        }
    }

    public float t() {
        return this.f49335a.f49361a.l().a(u());
    }

    protected RectF u() {
        this.f49343i.set(getBounds());
        return this.f49343i;
    }

    public float w() {
        return this.f49335a.f49375o;
    }

    public ColorStateList x() {
        return this.f49335a.f49364d;
    }

    public float y() {
        return this.f49335a.f49371k;
    }

    public float z() {
        return this.f49335a.f49374n;
    }

    public g() {
        this(new k());
    }

    public g(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(k.e(context, attributeSet, i10, i11).m());
    }

    public g(k kVar) {
        this(new c(kVar, null));
    }

    private g(c cVar) {
        l lVar;
        this.f49336b = new m.g[4];
        this.f49337c = new m.g[4];
        this.f49338d = new BitSet(8);
        this.f49340f = new Matrix();
        this.f49341g = new Path();
        this.f49342h = new Path();
        this.f49343i = new RectF();
        this.f49344j = new RectF();
        this.f49345k = new Region();
        this.f49346l = new Region();
        Paint paint = new Paint(1);
        this.f49348n = paint;
        Paint paint2 = new Paint(1);
        this.f49349o = paint2;
        this.f49350p = new p176n5.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            lVar = l.k();
        } else {
            lVar = new l();
        }
        this.f49352r = lVar;
        this.f49356v = new RectF();
        this.f49357w = true;
        this.f49335a = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        k0();
        j0(getState());
        this.f49351q = new a();
    }

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    static final class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public k f49361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p085g5.a f49362b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorFilter f49363c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ColorStateList f49364d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ColorStateList f49365e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ColorStateList f49366f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ColorStateList f49367g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public PorterDuff.Mode f49368h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Rect f49369i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f49370j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f49371k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f49372l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f49373m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f49374n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f49375o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f49376p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f49377q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f49378r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f49379s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f49380t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f49381u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Paint.Style f49382v;

        public c(k kVar, p085g5.a aVar) {
            this.f49364d = null;
            this.f49365e = null;
            this.f49366f = null;
            this.f49367g = null;
            this.f49368h = PorterDuff.Mode.SRC_IN;
            this.f49369i = null;
            this.f49370j = 1.0f;
            this.f49371k = 1.0f;
            this.f49373m = 255;
            this.f49374n = 0.0f;
            this.f49375o = 0.0f;
            this.f49376p = 0.0f;
            this.f49377q = 0;
            this.f49378r = 0;
            this.f49379s = 0;
            this.f49380t = 0;
            this.f49381u = false;
            this.f49382v = Paint.Style.FILL_AND_STROKE;
            this.f49361a = kVar;
            this.f49362b = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g(this, null);
            gVar.f49339e = true;
            return gVar;
        }

        public c(c cVar) {
            this.f49364d = null;
            this.f49365e = null;
            this.f49366f = null;
            this.f49367g = null;
            this.f49368h = PorterDuff.Mode.SRC_IN;
            this.f49369i = null;
            this.f49370j = 1.0f;
            this.f49371k = 1.0f;
            this.f49373m = 255;
            this.f49374n = 0.0f;
            this.f49375o = 0.0f;
            this.f49376p = 0.0f;
            this.f49377q = 0;
            this.f49378r = 0;
            this.f49379s = 0;
            this.f49380t = 0;
            this.f49381u = false;
            this.f49382v = Paint.Style.FILL_AND_STROKE;
            this.f49361a = cVar.f49361a;
            this.f49362b = cVar.f49362b;
            this.f49372l = cVar.f49372l;
            this.f49363c = cVar.f49363c;
            this.f49364d = cVar.f49364d;
            this.f49365e = cVar.f49365e;
            this.f49368h = cVar.f49368h;
            this.f49367g = cVar.f49367g;
            this.f49373m = cVar.f49373m;
            this.f49370j = cVar.f49370j;
            this.f49379s = cVar.f49379s;
            this.f49377q = cVar.f49377q;
            this.f49381u = cVar.f49381u;
            this.f49371k = cVar.f49371k;
            this.f49374n = cVar.f49374n;
            this.f49375o = cVar.f49375o;
            this.f49376p = cVar.f49376p;
            this.f49378r = cVar.f49378r;
            this.f49380t = cVar.f49380t;
            this.f49366f = cVar.f49366f;
            this.f49382v = cVar.f49382v;
            if (cVar.f49369i != null) {
                this.f49369i = new Rect(cVar.f49369i);
            }
        }
    }
}
