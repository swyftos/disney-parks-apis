package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import p146l0.h;

/* JADX INFO: compiled from: CircularProgressDrawable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b extends Drawable implements Animatable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Interpolator f22112g = new LinearInterpolator();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Interpolator f22113h = new E0.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f22114i = {-16777216};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f22115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f22116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Resources f22117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Animator f22118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f22119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f22120f;

    /* JADX INFO: compiled from: CircularProgressDrawable.java */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f22121a;

        a(c cVar) {
            this.f22121a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.n(fFloatValue, this.f22121a);
            b.this.b(fFloatValue, this.f22121a, false);
            b.this.invalidateSelf();
        }
    }

    /* JADX INFO: compiled from: CircularProgressDrawable.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final RectF f22125a = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Paint f22126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Paint f22127c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Paint f22128d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f22129e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f22130f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f22131g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float f22132h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int[] f22133i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f22134j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f22135k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f22136l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        float f22137m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f22138n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Path f22139o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f22140p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        float f22141q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f22142r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f22143s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f22144t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f22145u;

        c() {
            Paint paint = new Paint();
            this.f22126b = paint;
            Paint paint2 = new Paint();
            this.f22127c = paint2;
            Paint paint3 = new Paint();
            this.f22128d = paint3;
            this.f22129e = 0.0f;
            this.f22130f = 0.0f;
            this.f22131g = 0.0f;
            this.f22132h = 5.0f;
            this.f22140p = 1.0f;
            this.f22144t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        void A() {
            this.f22135k = this.f22129e;
            this.f22136l = this.f22130f;
            this.f22137m = this.f22131g;
        }

        void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f22125a;
            float f10 = this.f22141q;
            float fMin = (this.f22132h / 2.0f) + f10;
            if (f10 <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f22142r * this.f22140p) / 2.0f, this.f22132h / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f11 = this.f22129e;
            float f12 = this.f22131g;
            float f13 = (f11 + f12) * 360.0f;
            float f14 = ((this.f22130f + f12) * 360.0f) - f13;
            this.f22126b.setColor(this.f22145u);
            this.f22126b.setAlpha(this.f22144t);
            float f15 = this.f22132h / 2.0f;
            rectF.inset(f15, f15);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f22128d);
            float f16 = -f15;
            rectF.inset(f16, f16);
            canvas.drawArc(rectF, f13, f14, false, this.f22126b);
            b(canvas, f13, f14, rectF);
        }

        void b(Canvas canvas, float f10, float f11, RectF rectF) {
            if (this.f22138n) {
                Path path = this.f22139o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f22139o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f12 = (this.f22142r * this.f22140p) / 2.0f;
                this.f22139o.moveTo(0.0f, 0.0f);
                this.f22139o.lineTo(this.f22142r * this.f22140p, 0.0f);
                Path path3 = this.f22139o;
                float f13 = this.f22142r;
                float f14 = this.f22140p;
                path3.lineTo((f13 * f14) / 2.0f, this.f22143s * f14);
                this.f22139o.offset((fMin + rectF.centerX()) - f12, rectF.centerY() + (this.f22132h / 2.0f));
                this.f22139o.close();
                this.f22127c.setColor(this.f22145u);
                this.f22127c.setAlpha(this.f22144t);
                canvas.save();
                canvas.rotate(f10 + f11, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f22139o, this.f22127c);
                canvas.restore();
            }
        }

        int c() {
            return this.f22144t;
        }

        float d() {
            return this.f22130f;
        }

        int e() {
            return this.f22133i[f()];
        }

        int f() {
            return (this.f22134j + 1) % this.f22133i.length;
        }

        float g() {
            return this.f22129e;
        }

        int h() {
            return this.f22133i[this.f22134j];
        }

        float i() {
            return this.f22136l;
        }

        float j() {
            return this.f22137m;
        }

        float k() {
            return this.f22135k;
        }

        void l() {
            t(f());
        }

        void m() {
            this.f22135k = 0.0f;
            this.f22136l = 0.0f;
            this.f22137m = 0.0f;
            y(0.0f);
            v(0.0f);
            w(0.0f);
        }

        void n(int i10) {
            this.f22144t = i10;
        }

        void o(float f10, float f11) {
            this.f22142r = (int) f10;
            this.f22143s = (int) f11;
        }

        void p(float f10) {
            if (f10 != this.f22140p) {
                this.f22140p = f10;
            }
        }

        void q(float f10) {
            this.f22141q = f10;
        }

        void r(int i10) {
            this.f22145u = i10;
        }

        void s(ColorFilter colorFilter) {
            this.f22126b.setColorFilter(colorFilter);
        }

        void t(int i10) {
            this.f22134j = i10;
            this.f22145u = this.f22133i[i10];
        }

        void u(int[] iArr) {
            this.f22133i = iArr;
            t(0);
        }

        void v(float f10) {
            this.f22130f = f10;
        }

        void w(float f10) {
            this.f22131g = f10;
        }

        void x(boolean z10) {
            if (this.f22138n != z10) {
                this.f22138n = z10;
            }
        }

        void y(float f10) {
            this.f22129e = f10;
        }

        void z(float f10) {
            this.f22132h = f10;
            this.f22126b.setStrokeWidth(f10);
        }
    }

    public b(Context context) {
        this.f22117c = ((Context) h.g(context)).getResources();
        c cVar = new c();
        this.f22115a = cVar;
        cVar.u(f22114i);
        k(2.5f);
        m();
    }

    private void a(float f10, c cVar) {
        n(f10, cVar);
        float fFloor = (float) (Math.floor(cVar.j() / 0.8f) + 1.0d);
        cVar.y(cVar.k() + (((cVar.i() - 0.01f) - cVar.k()) * f10));
        cVar.v(cVar.i());
        cVar.w(cVar.j() + ((fFloor - cVar.j()) * f10));
    }

    private int c(float f10, int i10, int i11) {
        int i12 = (i10 >> 24) & 255;
        int i13 = (i10 >> 16) & 255;
        int i14 = (i10 >> 8) & 255;
        int i15 = i10 & 255;
        return ((i12 + ((int) ((((i11 >> 24) & 255) - i12) * f10))) << 24) | ((i13 + ((int) ((((i11 >> 16) & 255) - i13) * f10))) << 16) | ((i14 + ((int) ((((i11 >> 8) & 255) - i14) * f10))) << 8) | (i15 + ((int) (f10 * ((i11 & 255) - i15))));
    }

    private void h(float f10) {
        this.f22116b = f10;
    }

    private void i(float f10, float f11, float f12, float f13) {
        c cVar = this.f22115a;
        float f14 = this.f22117c.getDisplayMetrics().density;
        cVar.z(f11 * f14);
        cVar.q(f10 * f14);
        cVar.t(0);
        cVar.o(f12 * f14, f13 * f14);
    }

    private void m() {
        c cVar = this.f22115a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a(cVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f22112g);
        valueAnimatorOfFloat.addListener(new C0248b(cVar));
        this.f22118d = valueAnimatorOfFloat;
    }

    void b(float f10, c cVar, boolean z10) {
        float interpolation;
        float interpolation2;
        if (this.f22120f) {
            a(f10, cVar);
            return;
        }
        if (f10 != 1.0f || z10) {
            float fJ = cVar.j();
            if (f10 < 0.5f) {
                interpolation = cVar.k();
                interpolation2 = (f22113h.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float fK = cVar.k() + 0.79f;
                interpolation = fK - (((1.0f - f22113h.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = fK;
            }
            float f11 = fJ + (0.20999998f * f10);
            float f12 = (f10 + this.f22119e) * 216.0f;
            cVar.y(interpolation);
            cVar.v(interpolation2);
            cVar.w(f11);
            h(f12);
        }
    }

    public void d(boolean z10) {
        this.f22115a.x(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f22116b, bounds.exactCenterX(), bounds.exactCenterY());
        this.f22115a.a(canvas, bounds);
        canvas.restore();
    }

    public void e(float f10) {
        this.f22115a.p(f10);
        invalidateSelf();
    }

    public void f(int... iArr) {
        this.f22115a.u(iArr);
        this.f22115a.t(0);
        invalidateSelf();
    }

    public void g(float f10) {
        this.f22115a.w(f10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f22115a.c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f22118d.isRunning();
    }

    public void j(float f10, float f11) {
        this.f22115a.y(f10);
        this.f22115a.v(f11);
        invalidateSelf();
    }

    public void k(float f10) {
        this.f22115a.z(f10);
        invalidateSelf();
    }

    public void l(int i10) {
        if (i10 == 0) {
            i(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            i(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    void n(float f10, c cVar) {
        if (f10 > 0.75f) {
            cVar.r(c((f10 - 0.75f) / 0.25f, cVar.h(), cVar.e()));
        } else {
            cVar.r(cVar.h());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f22115a.n(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f22115a.s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f22118d.cancel();
        this.f22115a.A();
        if (this.f22115a.d() != this.f22115a.g()) {
            this.f22120f = true;
            this.f22118d.setDuration(666L);
            this.f22118d.start();
        } else {
            this.f22115a.t(0);
            this.f22115a.m();
            this.f22118d.setDuration(1332L);
            this.f22118d.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f22118d.cancel();
        h(0.0f);
        this.f22115a.x(false);
        this.f22115a.t(0);
        this.f22115a.m();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CircularProgressDrawable.java */
    class C0248b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f22123a;

        C0248b(c cVar) {
            this.f22123a = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            b.this.b(1.0f, this.f22123a, true);
            this.f22123a.A();
            this.f22123a.l();
            b bVar = b.this;
            if (!bVar.f22120f) {
                bVar.f22119e += 1.0f;
                return;
            }
            bVar.f22120f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f22123a.x(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.f22119e = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }
    }
}
