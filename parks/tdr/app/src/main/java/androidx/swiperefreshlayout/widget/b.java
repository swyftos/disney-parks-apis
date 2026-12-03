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
import p062m0.h;

/* JADX INFO: compiled from: CircularProgressDrawable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b extends Drawable implements Animatable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Interpolator f12760g = new LinearInterpolator();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Interpolator f12761h = new F0.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f12762i = {-16777216};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f12763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f12764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Resources f12765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Animator f12766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f12767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f12768f;

    /* JADX INFO: compiled from: CircularProgressDrawable.java */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f12769a;

        a(c cVar) {
            this.f12769a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.n(fFloatValue, this.f12769a);
            b.this.b(fFloatValue, this.f12769a, false);
            b.this.invalidateSelf();
        }
    }

    /* JADX INFO: compiled from: CircularProgressDrawable.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final RectF f12773a = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Paint f12774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Paint f12775c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Paint f12776d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f12777e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f12778f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f12779g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float f12780h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int[] f12781i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12782j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f12783k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f12784l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        float f12785m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f12786n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Path f12787o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f12788p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        float f12789q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f12790r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f12791s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f12792t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f12793u;

        c() {
            Paint paint = new Paint();
            this.f12774b = paint;
            Paint paint2 = new Paint();
            this.f12775c = paint2;
            Paint paint3 = new Paint();
            this.f12776d = paint3;
            this.f12777e = 0.0f;
            this.f12778f = 0.0f;
            this.f12779g = 0.0f;
            this.f12780h = 5.0f;
            this.f12788p = 1.0f;
            this.f12792t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        void A() {
            this.f12783k = this.f12777e;
            this.f12784l = this.f12778f;
            this.f12785m = this.f12779g;
        }

        void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f12773a;
            float f5 = this.f12789q;
            float fMin = (this.f12780h / 2.0f) + f5;
            if (f5 <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f12790r * this.f12788p) / 2.0f, this.f12780h / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f6 = this.f12777e;
            float f7 = this.f12779g;
            float f8 = (f6 + f7) * 360.0f;
            float f9 = ((this.f12778f + f7) * 360.0f) - f8;
            this.f12774b.setColor(this.f12793u);
            this.f12774b.setAlpha(this.f12792t);
            float f10 = this.f12780h / 2.0f;
            rectF.inset(f10, f10);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f12776d);
            float f11 = -f10;
            rectF.inset(f11, f11);
            canvas.drawArc(rectF, f8, f9, false, this.f12774b);
            b(canvas, f8, f9, rectF);
        }

        void b(Canvas canvas, float f5, float f6, RectF rectF) {
            if (this.f12786n) {
                Path path = this.f12787o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f12787o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f7 = (this.f12790r * this.f12788p) / 2.0f;
                this.f12787o.moveTo(0.0f, 0.0f);
                this.f12787o.lineTo(this.f12790r * this.f12788p, 0.0f);
                Path path3 = this.f12787o;
                float f8 = this.f12790r;
                float f9 = this.f12788p;
                path3.lineTo((f8 * f9) / 2.0f, this.f12791s * f9);
                this.f12787o.offset((fMin + rectF.centerX()) - f7, rectF.centerY() + (this.f12780h / 2.0f));
                this.f12787o.close();
                this.f12775c.setColor(this.f12793u);
                this.f12775c.setAlpha(this.f12792t);
                canvas.save();
                canvas.rotate(f5 + f6, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f12787o, this.f12775c);
                canvas.restore();
            }
        }

        int c() {
            return this.f12792t;
        }

        float d() {
            return this.f12778f;
        }

        int e() {
            return this.f12781i[f()];
        }

        int f() {
            return (this.f12782j + 1) % this.f12781i.length;
        }

        float g() {
            return this.f12777e;
        }

        int h() {
            return this.f12781i[this.f12782j];
        }

        float i() {
            return this.f12784l;
        }

        float j() {
            return this.f12785m;
        }

        float k() {
            return this.f12783k;
        }

        void l() {
            t(f());
        }

        void m() {
            this.f12783k = 0.0f;
            this.f12784l = 0.0f;
            this.f12785m = 0.0f;
            y(0.0f);
            v(0.0f);
            w(0.0f);
        }

        void n(int i5) {
            this.f12792t = i5;
        }

        void o(float f5, float f6) {
            this.f12790r = (int) f5;
            this.f12791s = (int) f6;
        }

        void p(float f5) {
            if (f5 != this.f12788p) {
                this.f12788p = f5;
            }
        }

        void q(float f5) {
            this.f12789q = f5;
        }

        void r(int i5) {
            this.f12793u = i5;
        }

        void s(ColorFilter colorFilter) {
            this.f12774b.setColorFilter(colorFilter);
        }

        void t(int i5) {
            this.f12782j = i5;
            this.f12793u = this.f12781i[i5];
        }

        void u(int[] iArr) {
            this.f12781i = iArr;
            t(0);
        }

        void v(float f5) {
            this.f12778f = f5;
        }

        void w(float f5) {
            this.f12779g = f5;
        }

        void x(boolean z4) {
            if (this.f12786n != z4) {
                this.f12786n = z4;
            }
        }

        void y(float f5) {
            this.f12777e = f5;
        }

        void z(float f5) {
            this.f12780h = f5;
            this.f12774b.setStrokeWidth(f5);
        }
    }

    public b(Context context) {
        this.f12765c = ((Context) h.g(context)).getResources();
        c cVar = new c();
        this.f12763a = cVar;
        cVar.u(f12762i);
        k(2.5f);
        m();
    }

    private void a(float f5, c cVar) {
        n(f5, cVar);
        float fFloor = (float) (Math.floor(cVar.j() / 0.8f) + 1.0d);
        cVar.y(cVar.k() + (((cVar.i() - 0.01f) - cVar.k()) * f5));
        cVar.v(cVar.i());
        cVar.w(cVar.j() + ((fFloor - cVar.j()) * f5));
    }

    private int c(float f5, int i5, int i6) {
        int i7 = (i5 >> 24) & 255;
        int i8 = (i5 >> 16) & 255;
        int i9 = (i5 >> 8) & 255;
        int i10 = i5 & 255;
        return ((i7 + ((int) ((((i6 >> 24) & 255) - i7) * f5))) << 24) | ((i8 + ((int) ((((i6 >> 16) & 255) - i8) * f5))) << 16) | ((i9 + ((int) ((((i6 >> 8) & 255) - i9) * f5))) << 8) | (i10 + ((int) (f5 * ((i6 & 255) - i10))));
    }

    private void h(float f5) {
        this.f12764b = f5;
    }

    private void i(float f5, float f6, float f7, float f8) {
        c cVar = this.f12763a;
        float f9 = this.f12765c.getDisplayMetrics().density;
        cVar.z(f6 * f9);
        cVar.q(f5 * f9);
        cVar.t(0);
        cVar.o(f7 * f9, f8 * f9);
    }

    private void m() {
        c cVar = this.f12763a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a(cVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f12760g);
        valueAnimatorOfFloat.addListener(new C0132b(cVar));
        this.f12766d = valueAnimatorOfFloat;
    }

    void b(float f5, c cVar, boolean z4) {
        float interpolation;
        float interpolation2;
        if (this.f12768f) {
            a(f5, cVar);
            return;
        }
        if (f5 != 1.0f || z4) {
            float fJ = cVar.j();
            if (f5 < 0.5f) {
                interpolation = cVar.k();
                interpolation2 = (f12761h.getInterpolation(f5 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float fK = cVar.k() + 0.79f;
                interpolation = fK - (((1.0f - f12761h.getInterpolation((f5 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = fK;
            }
            float f6 = fJ + (0.20999998f * f5);
            float f7 = (f5 + this.f12767e) * 216.0f;
            cVar.y(interpolation);
            cVar.v(interpolation2);
            cVar.w(f6);
            h(f7);
        }
    }

    public void d(boolean z4) {
        this.f12763a.x(z4);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f12764b, bounds.exactCenterX(), bounds.exactCenterY());
        this.f12763a.a(canvas, bounds);
        canvas.restore();
    }

    public void e(float f5) {
        this.f12763a.p(f5);
        invalidateSelf();
    }

    public void f(int... iArr) {
        this.f12763a.u(iArr);
        this.f12763a.t(0);
        invalidateSelf();
    }

    public void g(float f5) {
        this.f12763a.w(f5);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f12763a.c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f12766d.isRunning();
    }

    public void j(float f5, float f6) {
        this.f12763a.y(f5);
        this.f12763a.v(f6);
        invalidateSelf();
    }

    public void k(float f5) {
        this.f12763a.z(f5);
        invalidateSelf();
    }

    public void l(int i5) {
        if (i5 == 0) {
            i(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            i(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    void n(float f5, c cVar) {
        if (f5 > 0.75f) {
            cVar.r(c((f5 - 0.75f) / 0.25f, cVar.h(), cVar.e()));
        } else {
            cVar.r(cVar.h());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i5) {
        this.f12763a.n(i5);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f12763a.s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f12766d.cancel();
        this.f12763a.A();
        if (this.f12763a.d() != this.f12763a.g()) {
            this.f12768f = true;
            this.f12766d.setDuration(666L);
            this.f12766d.start();
        } else {
            this.f12763a.t(0);
            this.f12763a.m();
            this.f12766d.setDuration(1332L);
            this.f12766d.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f12766d.cancel();
        h(0.0f);
        this.f12763a.x(false);
        this.f12763a.t(0);
        this.f12763a.m();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CircularProgressDrawable.java */
    class C0132b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f12771a;

        C0132b(c cVar) {
            this.f12771a = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            b.this.b(1.0f, this.f12771a, true);
            this.f12771a.A();
            this.f12771a.l();
            b bVar = b.this;
            if (!bVar.f12768f) {
                bVar.f12767e += 1.0f;
                return;
            }
            bVar.f12768f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f12771a.x(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.f12767e = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }
    }
}
