package com.google.android.material.progressindicator;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.progressindicator.a;
import com.google.android.material.progressindicator.f;

/* JADX INFO: loaded from: classes30.dex */
public final class f<S extends com.google.android.material.progressindicator.a> extends g {
    private static final n5.f<f<?>> C = new a("indicatorLevel");
    private TimeInterpolator A;
    private TimeInterpolator B;
    private h<S> r;
    private final n5.j s;
    private final n5.i t;
    private final h.a u;
    private float v;
    private boolean w;
    private final ValueAnimator x;
    private ValueAnimator y;
    private TimeInterpolator z;

    class a extends n5.f<f<?>> {
        a(String str) {
            super(str);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(f<?> fVar) {
            return fVar.E() * 10000.0f;
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(f<?> fVar, float f) {
            fVar.K(f / 10000.0f);
            fVar.G((int) f);
        }
    }

    f(Context context, final com.google.android.material.progressindicator.a aVar, h<S> hVar) {
        super(context, aVar);
        this.w = false;
        I(hVar);
        h.a aVar2 = new h.a();
        this.u = aVar2;
        aVar2.h = true;
        n5.j jVar = new n5.j();
        this.s = jVar;
        jVar.f(1.0f);
        jVar.h(50.0f);
        n5.i iVar = new n5.i(this, C);
        this.t = iVar;
        iVar.y(jVar);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.x = valueAnimator;
        valueAnimator.setDuration(1000L);
        valueAnimator.setFloatValues(BitmapDescriptorFactory.HUE_RED, 1.0f);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cb0.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                f.v(this.a, aVar, valueAnimator2);
            }
        });
        if (aVar.b(true) && aVar.m != 0) {
            valueAnimator.start();
        }
        p(1.0f);
    }

    static f<e> A(Context context, e eVar, b bVar) {
        return new f<>(context, eVar, bVar);
    }

    static f<n> B(Context context, n nVar, k kVar) {
        return new f<>(context, nVar, kVar);
    }

    private float C(int i) {
        float f = i;
        if (f < 1000.0f || f > 9000.0f) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        return 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float E() {
        return this.u.b;
    }

    private void F() {
        if (this.y != null) {
            return;
        }
        Context context = this.a;
        int i = qa0.c.motionEasingStandardInterpolator;
        TimeInterpolator timeInterpolator = ra0.a.a;
        this.A = bb0.h.g(context, i, timeInterpolator);
        this.B = bb0.h.g(this.a, qa0.c.motionEasingEmphasizedAccelerateInterpolator, timeInterpolator);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.y = valueAnimator;
        valueAnimator.setDuration(500L);
        this.y.setFloatValues(BitmapDescriptorFactory.HUE_RED, 1.0f);
        this.y.setInterpolator(null);
        this.y.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cb0.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                f fVar = this.a;
                fVar.u.e = fVar.z.getInterpolation(fVar.y.getAnimatedFraction());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(int i) {
        if (this.b.b(true)) {
            F();
            float fC = C(i);
            if (fC == this.v) {
                if (this.y.isRunning()) {
                    return;
                }
                H(fC);
                return;
            }
            if (this.y.isRunning()) {
                this.y.cancel();
            }
            this.v = fC;
            if (fC == 1.0f) {
                this.z = this.A;
                this.y.start();
            } else {
                this.z = this.B;
                this.y.reverse();
            }
        }
    }

    private void H(float f) {
        this.u.e = f;
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(float f) {
        this.u.b = f;
        invalidateSelf();
    }

    public static /* synthetic */ void v(f fVar, com.google.android.material.progressindicator.a aVar, ValueAnimator valueAnimator) {
        fVar.getClass();
        if (aVar.b(true) && aVar.m != 0 && fVar.isVisible()) {
            fVar.invalidateSelf();
        }
    }

    h<S> D() {
        return this.r;
    }

    void I(h<S> hVar) {
        this.r = hVar;
    }

    void J(boolean z) {
        if (z && !this.x.isRunning()) {
            this.x.start();
        } else {
            if (z || !this.x.isRunning()) {
                return;
            }
            this.x.cancel();
        }
    }

    void L(float f) {
        setLevel((int) (f * 10000.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(this.p)) {
            canvas.save();
            this.r.h(canvas, getBounds(), h(), m(), l());
            this.u.f = i();
            this.n.setStyle(Paint.Style.FILL);
            this.n.setAntiAlias(true);
            h.a aVar = this.u;
            com.google.android.material.progressindicator.a aVar2 = this.b;
            aVar.c = aVar2.e[0];
            int iB = aVar2.i;
            if (iB > 0) {
                if (!(this.r instanceof k)) {
                    iB = (int) ((iB * r4.a.b(E(), BitmapDescriptorFactory.HUE_RED, 0.01f)) / 0.01f);
                }
                this.r.d(canvas, this.n, E(), 1.0f, this.b.f, getAlpha(), iB);
            } else {
                this.r.d(canvas, this.n, BitmapDescriptorFactory.HUE_RED, 1.0f, aVar2.f, getAlpha(), 0);
            }
            this.r.c(canvas, this.n, this.u, getAlpha());
            this.r.b(canvas, this.n, this.b.e[0], getAlpha());
            canvas.restore();
        }
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.r.e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.r.f();
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // com.google.android.material.progressindicator.g
    public /* bridge */ /* synthetic */ boolean j() {
        return super.j();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.t.z();
        K(getLevel() / 10000.0f);
    }

    @Override // com.google.android.material.progressindicator.g
    public /* bridge */ /* synthetic */ boolean l() {
        return super.l();
    }

    @Override // com.google.android.material.progressindicator.g
    public /* bridge */ /* synthetic */ boolean m() {
        return super.m();
    }

    @Override // com.google.android.material.progressindicator.g
    public /* bridge */ /* synthetic */ void o(androidx.vectordrawable.graphics.drawable.b bVar) {
        super.o(bVar);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        float fC = C(i);
        if (!this.w) {
            this.t.n(E() * 10000.0f);
            this.t.t(i);
            return true;
        }
        this.t.z();
        K(i / 10000.0f);
        H(fC);
        return true;
    }

    @Override // com.google.android.material.progressindicator.g
    public /* bridge */ /* synthetic */ boolean s(boolean z, boolean z2, boolean z3) {
        return super.s(z, z2, z3);
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2);
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    @Override // com.google.android.material.progressindicator.g
    boolean t(boolean z, boolean z2, boolean z3) {
        boolean zT = super.t(z, z2, z3);
        float fA = this.c.a(this.a.getContentResolver());
        if (fA == BitmapDescriptorFactory.HUE_RED) {
            this.w = true;
            return zT;
        }
        this.w = false;
        this.s.h(50.0f / fA);
        return zT;
    }

    @Override // com.google.android.material.progressindicator.g
    public /* bridge */ /* synthetic */ boolean u(androidx.vectordrawable.graphics.drawable.b bVar) {
        return super.u(bVar);
    }
}
