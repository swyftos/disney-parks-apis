package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import be.a0;
import be.e0;
import be.j0;
import be.m0;
import be.o0;
import be.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import ne.v;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class p extends Drawable implements Drawable.Callback, Animatable {
    private static final boolean V = false;
    private static final List<String> W = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
    private static final Executor X = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new pe.f());
    private Canvas A;
    private Rect B;
    private RectF C;
    private Paint D;
    private Rect E;
    private Rect F;
    private RectF G;
    private RectF H;
    private Matrix I;
    private float[] J;
    private Matrix K;
    private boolean L;
    private be.a M;
    private final ValueAnimator.AnimatorUpdateListener N;
    private final Semaphore O;
    private Handler Q;
    private Runnable R;
    private final Runnable S;
    private float T;
    private be.j a;
    private final pe.h b;
    private boolean c;
    private boolean d;
    private boolean e;
    private b f;
    private final ArrayList<a> g;
    private he.b h;
    private String i;
    private he.a j;
    private Map<String, Typeface> k;
    String l;
    private final q m;
    private boolean n;
    private boolean o;
    private le.c p;
    private int q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private boolean v;
    private m0 w;
    private boolean x;
    private final Matrix y;
    private Bitmap z;

    /* JADX INFO: Access modifiers changed from: private */
    interface a {
        void a(be.j jVar);
    }

    private enum b {
        NONE,
        PLAY,
        RESUME
    }

    public p() {
        pe.h hVar = new pe.h();
        this.b = hVar;
        this.c = true;
        this.d = false;
        this.e = false;
        this.f = b.NONE;
        this.g = new ArrayList<>();
        this.m = new q();
        this.n = false;
        this.o = true;
        this.q = 255;
        this.v = false;
        this.w = m0.AUTOMATIC;
        this.x = false;
        this.y = new Matrix();
        this.J = new float[9];
        this.L = false;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: be.x
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                com.airbnb.lottie.p.h(this.a, valueAnimator);
            }
        };
        this.N = animatorUpdateListener;
        this.O = new Semaphore(1);
        this.S = new Runnable() { // from class: be.y
            @Override // java.lang.Runnable
            public final void run() {
                com.airbnb.lottie.p.l(this.a);
            }
        };
        this.T = -3.4028235E38f;
        hVar.addUpdateListener(animatorUpdateListener);
    }

    private void A(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    private void C(Canvas canvas, Matrix matrix, le.c cVar, int i) {
        if (!this.x) {
            cVar.d(canvas, matrix, i, null);
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        q0(canvas, cVar);
        canvas.restore();
    }

    private void D(Canvas canvas) {
        le.c cVar = this.p;
        be.j jVar = this.a;
        if (cVar == null || jVar == null) {
            return;
        }
        this.y.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            float fWidth = bounds.width() / jVar.b().width();
            float fHeight = bounds.height() / jVar.b().height();
            this.y.preTranslate(bounds.left, bounds.top);
            this.y.preScale(fWidth, fHeight);
        }
        cVar.d(canvas, this.y, this.q, null);
    }

    private void G(int i, int i2) {
        Bitmap bitmap = this.z;
        if (bitmap == null || bitmap.getWidth() < i || this.z.getHeight() < i2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            this.z = bitmapCreateBitmap;
            this.A.setBitmap(bitmapCreateBitmap);
            this.L = true;
            return;
        }
        if (this.z.getWidth() > i || this.z.getHeight() > i2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.z, 0, 0, i, i2);
            this.z = bitmapCreateBitmap2;
            this.A.setBitmap(bitmapCreateBitmap2);
            this.L = true;
        }
    }

    private void H() {
        if (this.A != null) {
            return;
        }
        this.A = new Canvas();
        this.H = new RectF();
        this.I = new Matrix();
        this.K = new Matrix();
        this.B = new Rect();
        this.C = new RectF();
        this.D = new ce.a();
        this.E = new Rect();
        this.F = new Rect();
        this.G = new RectF();
    }

    private Context O() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private he.a P() {
        if (getCallback() == null) {
            return null;
        }
        if (this.j == null) {
            he.a aVar = new he.a(getCallback(), null);
            this.j = aVar;
            String str = this.l;
            if (str != null) {
                aVar.c(str);
            }
        }
        return this.j;
    }

    private he.b R() {
        he.b bVar = this.h;
        if (bVar != null && !bVar.b(O())) {
            this.h = null;
        }
        if (this.h == null) {
            this.h = new he.b(getCallback(), this.i, null, this.a.j());
        }
        return this.h;
    }

    private boolean b1() {
        be.j jVar = this.a;
        if (jVar == null) {
            return false;
        }
        float f = this.T;
        float fK = this.b.k();
        this.T = fK;
        return Math.abs(fK - f) * jVar.d() >= 50.0f;
    }

    private boolean g0() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        if (parent instanceof ViewGroup) {
            return !((ViewGroup) parent).getClipChildren();
        }
        return false;
    }

    public static /* synthetic */ void h(p pVar, ValueAnimator valueAnimator) {
        if (pVar.J()) {
            pVar.invalidateSelf();
            return;
        }
        le.c cVar = pVar.p;
        if (cVar != null) {
            cVar.M(pVar.b.k());
        }
    }

    public static /* synthetic */ void l(final p pVar) {
        le.c cVar = pVar.p;
        if (cVar == null) {
            return;
        }
        try {
            pVar.O.acquire();
            cVar.M(pVar.b.k());
            if (V && pVar.L) {
                if (pVar.Q == null) {
                    pVar.Q = new Handler(Looper.getMainLooper());
                    pVar.R = new Runnable() { // from class: be.w
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.airbnb.lottie.p.o(this.a);
                        }
                    };
                }
                pVar.Q.post(pVar.R);
            }
        } catch (InterruptedException unused) {
        } finally {
            pVar.O.release();
        }
    }

    public static /* synthetic */ void o(p pVar) {
        Drawable.Callback callback = pVar.getCallback();
        if (callback != null) {
            callback.invalidateDrawable(pVar);
        }
    }

    private void q0(Canvas canvas, le.c cVar) {
        if (this.a == null || cVar == null) {
            return;
        }
        H();
        canvas.getMatrix(this.I);
        canvas.getClipBounds(this.B);
        z(this.B, this.C);
        this.I.mapRect(this.C);
        A(this.C, this.B);
        if (this.o) {
            this.H.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            cVar.e(this.H, null, false);
        }
        this.I.mapRect(this.H);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        t0(this.H, fWidth, fHeight);
        if (!g0()) {
            RectF rectF = this.H;
            Rect rect = this.B;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.H.width());
        int iCeil2 = (int) Math.ceil(this.H.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            return;
        }
        G(iCeil, iCeil2);
        if (this.L) {
            this.I.getValues(this.J);
            float[] fArr = this.J;
            float f = fArr[0];
            float f2 = fArr[4];
            this.y.set(this.I);
            this.y.preScale(fWidth, fHeight);
            Matrix matrix = this.y;
            RectF rectF2 = this.H;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.y.postScale(1.0f / f, 1.0f / f2);
            this.z.eraseColor(0);
            this.A.setMatrix(pe.l.a);
            this.A.scale(f, f2);
            cVar.d(this.A, this.y, this.q, null);
            this.I.invert(this.K);
            this.K.mapRect(this.G, this.H);
            A(this.G, this.F);
        }
        this.E.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.z, this.E, this.F, this.D);
    }

    private void t0(RectF rectF, float f, float f2) {
        rectF.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
    }

    private void v() {
        be.j jVar = this.a;
        if (jVar == null) {
            return;
        }
        le.c cVar = new le.c(this, v.a(jVar), jVar.k(), jVar);
        this.p = cVar;
        if (this.s) {
            cVar.K(true);
        }
        this.p.Q(this.o);
    }

    private void y() {
        be.j jVar = this.a;
        if (jVar == null) {
            return;
        }
        this.x = this.w.useSoftwareRendering(Build.VERSION.SDK_INT, jVar.r(), jVar.m());
    }

    private void z(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void A0(String str) {
        this.l = str;
        he.a aVarP = P();
        if (aVarP != null) {
            aVarP.c(str);
        }
    }

    public void B(Canvas canvas, Matrix matrix) {
        le.c cVar = this.p;
        be.j jVar = this.a;
        if (cVar == null || jVar == null) {
            return;
        }
        boolean zJ = J();
        if (zJ) {
            try {
                this.O.acquire();
                if (b1()) {
                    T0(this.b.k());
                }
            } catch (InterruptedException unused) {
                if (!zJ) {
                    return;
                }
                this.O.release();
                if (cVar.P() == this.b.k()) {
                    return;
                }
            } catch (Throwable th) {
                if (zJ) {
                    this.O.release();
                    if (cVar.P() != this.b.k()) {
                        X.execute(this.S);
                    }
                }
                throw th;
            }
        }
        if (this.e) {
            try {
                C(canvas, matrix, cVar, this.q);
            } catch (Throwable th2) {
                pe.e.b("Lottie crashed in draw!", th2);
            }
        } else {
            C(canvas, matrix, cVar, this.q);
        }
        this.L = false;
        if (zJ) {
            this.O.release();
            if (cVar.P() == this.b.k()) {
                return;
            }
            X.execute(this.S);
        }
    }

    public void B0(be.c cVar) {
        he.a aVar = this.j;
        if (aVar != null) {
            aVar.d(cVar);
        }
    }

    public void C0(Map<String, Typeface> map) {
        if (map == this.k) {
            return;
        }
        this.k = map;
        invalidateSelf();
    }

    public void D0(final int i) {
        if (this.a == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.o
                @Override // com.airbnb.lottie.p.a
                public final void a(be.j jVar) {
                    this.a.D0(i);
                }
            });
        } else {
            this.b.B(i);
        }
    }

    public void E(z zVar, boolean z) {
        boolean zA = this.m.a(zVar, z);
        if (this.a == null || !zA) {
            return;
        }
        v();
    }

    @Deprecated
    public void E0(boolean z) {
        this.d = z;
    }

    public void F() {
        this.g.clear();
        this.b.j();
        if (isVisible()) {
            return;
        }
        this.f = b.NONE;
    }

    public void F0(be.d dVar) {
        he.b bVar = this.h;
        if (bVar != null) {
            bVar.d(dVar);
        }
    }

    public void G0(String str) {
        this.i = str;
    }

    public void H0(boolean z) {
        this.n = z;
    }

    public be.a I() {
        be.a aVar = this.M;
        return aVar != null ? aVar : be.f.d();
    }

    public void I0(final int i) {
        if (this.a == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.e
                @Override // com.airbnb.lottie.p.a
                public final void a(be.j jVar) {
                    this.a.I0(i);
                }
            });
        } else {
            this.b.C(i + 0.99f);
        }
    }

    public boolean J() {
        return I() == be.a.ENABLED;
    }

    public void J0(final String str) {
        be.j jVar = this.a;
        if (jVar == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.j
                @Override // com.airbnb.lottie.p.a
                public final void a(be.j jVar2) {
                    this.a.J0(str);
                }
            });
            return;
        }
        ie.h hVarL = jVar.l(str);
        if (hVarL != null) {
            I0((int) (hVarL.b + hVarL.c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public Bitmap K(String str) {
        he.b bVarR = R();
        if (bVarR != null) {
            return bVarR.a(str);
        }
        return null;
    }

    public void K0(final float f) {
        be.j jVar = this.a;
        if (jVar == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.h
                @Override // com.airbnb.lottie.p.a
                public final void a(be.j jVar2) {
                    this.a.K0(f);
                }
            });
        } else {
            this.b.C(pe.j.i(jVar.p(), this.a.f(), f));
        }
    }

    public boolean L() {
        return this.v;
    }

    public void L0(final int i, final int i2) {
        if (this.a == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.d
                @Override // com.airbnb.lottie.p.a
                public final void a(be.j jVar) {
                    this.a.L0(i, i2);
                }
            });
        } else {
            this.b.E(i, i2 + 0.99f);
        }
    }

    public boolean M() {
        return this.o;
    }

    public void M0(final String str) {
        be.j jVar = this.a;
        if (jVar == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.b
                @Override // com.airbnb.lottie.p.a
                public final void a(be.j jVar2) {
                    this.a.M0(str);
                }
            });
            return;
        }
        ie.h hVarL = jVar.l(str);
        if (hVarL != null) {
            int i = (int) hVarL.b;
            L0(i, ((int) hVarL.c) + i);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    public be.j N() {
        return this.a;
    }

    public void N0(final float f, final float f2) {
        be.j jVar = this.a;
        if (jVar == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.c
                @Override // com.airbnb.lottie.p.a
                public final void a(be.j jVar2) {
                    this.a.N0(f, f2);
                }
            });
        } else {
            L0((int) pe.j.i(jVar.p(), this.a.f(), f), (int) pe.j.i(this.a.p(), this.a.f(), f2));
        }
    }

    public void O0(final int i) {
        if (this.a == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.f
                @Override // com.airbnb.lottie.p.a
                public final void a(be.j jVar) {
                    this.a.O0(i);
                }
            });
        } else {
            this.b.F(i);
        }
    }

    public void P0(final String str) {
        be.j jVar = this.a;
        if (jVar == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.k
                @Override // com.airbnb.lottie.p.a
                public final void a(be.j jVar2) {
                    this.a.P0(str);
                }
            });
            return;
        }
        ie.h hVarL = jVar.l(str);
        if (hVarL != null) {
            O0((int) hVarL.b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public int Q() {
        return (int) this.b.l();
    }

    public void Q0(final float f) {
        be.j jVar = this.a;
        if (jVar == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.m
                @Override // com.airbnb.lottie.p.a
                public final void a(be.j jVar2) {
                    this.a.Q0(f);
                }
            });
        } else {
            O0((int) pe.j.i(jVar.p(), this.a.f(), f));
        }
    }

    public void R0(boolean z) {
        if (this.s == z) {
            return;
        }
        this.s = z;
        le.c cVar = this.p;
        if (cVar != null) {
            cVar.K(z);
        }
    }

    public String S() {
        return this.i;
    }

    public void S0(boolean z) {
        this.r = z;
        be.j jVar = this.a;
        if (jVar != null) {
            jVar.x(z);
        }
    }

    public a0 T(String str) {
        be.j jVar = this.a;
        if (jVar == null) {
            return null;
        }
        return jVar.j().get(str);
    }

    public void T0(final float f) {
        if (this.a == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.n
                @Override // com.airbnb.lottie.p.a
                public final void a(be.j jVar) {
                    this.a.T0(f);
                }
            });
            return;
        }
        if (be.f.h()) {
            be.f.b("Drawable#setProgress");
        }
        this.b.B(this.a.h(f));
        if (be.f.h()) {
            be.f.c("Drawable#setProgress");
        }
    }

    public boolean U() {
        return this.n;
    }

    public void U0(m0 m0Var) {
        this.w = m0Var;
        y();
    }

    public ie.h V() {
        Iterator<String> it = W.iterator();
        ie.h hVarL = null;
        while (it.hasNext()) {
            hVarL = this.a.l(it.next());
            if (hVarL != null) {
                break;
            }
        }
        return hVarL;
    }

    public void V0(int i) {
        this.b.setRepeatCount(i);
    }

    public float W() {
        return this.b.o();
    }

    public void W0(int i) {
        this.b.setRepeatMode(i);
    }

    public float X() {
        return this.b.p();
    }

    public void X0(boolean z) {
        this.e = z;
    }

    public j0 Y() {
        be.j jVar = this.a;
        if (jVar != null) {
            return jVar.n();
        }
        return null;
    }

    public void Y0(float f) {
        this.b.G(f);
    }

    public float Z() {
        return this.b.k();
    }

    public void Z0(o0 o0Var) {
    }

    public m0 a0() {
        return this.x ? m0.SOFTWARE : m0.HARDWARE;
    }

    public void a1(boolean z) {
        this.b.I(z);
    }

    public int b0() {
        return this.b.getRepeatCount();
    }

    @SuppressLint({"WrongConstant"})
    public int c0() {
        return this.b.getRepeatMode();
    }

    public boolean c1() {
        return this.k == null && this.a.c().o() > 0;
    }

    public float d0() {
        return this.b.r();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float fP;
        float fK;
        le.c cVar = this.p;
        if (cVar == null) {
            return;
        }
        boolean zJ = J();
        if (zJ) {
            try {
                this.O.acquire();
            } catch (InterruptedException unused) {
                if (!zJ) {
                    return;
                } else {
                    if ((fP > fK ? 1 : (fP == fK ? 0 : -1)) == 0) {
                        return;
                    }
                }
            } finally {
                if (be.f.h()) {
                    be.f.c("Drawable#draw");
                }
                if (zJ) {
                    this.O.release();
                    if (cVar.P() != this.b.k()) {
                        X.execute(this.S);
                    }
                }
            }
        }
        if (be.f.h()) {
            be.f.b("Drawable#draw");
        }
        if (zJ && b1()) {
            T0(this.b.k());
        }
        if (this.e) {
            try {
                if (this.x) {
                    q0(canvas, cVar);
                } else {
                    D(canvas);
                }
            } catch (Throwable th) {
                pe.e.b("Lottie crashed in draw!", th);
            }
        } else if (this.x) {
            q0(canvas, cVar);
        } else {
            D(canvas);
        }
        this.L = false;
    }

    public o0 e0() {
        return null;
    }

    public Typeface f0(ie.c cVar) {
        Map<String, Typeface> map = this.k;
        if (map != null) {
            String strA = cVar.a();
            if (map.containsKey(strA)) {
                return map.get(strA);
            }
            String strB = cVar.b();
            if (map.containsKey(strB)) {
                return map.get(strB);
            }
            String str = cVar.a() + "-" + cVar.c();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        he.a aVarP = P();
        if (aVarP != null) {
            return aVarP.b(cVar);
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        be.j jVar = this.a;
        if (jVar == null) {
            return -1;
        }
        return jVar.b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        be.j jVar = this.a;
        if (jVar == null) {
            return -1;
        }
        return jVar.b().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public boolean h0() {
        pe.h hVar = this.b;
        if (hVar == null) {
            return false;
        }
        return hVar.isRunning();
    }

    boolean i0() {
        if (isVisible()) {
            return this.b.isRunning();
        }
        b bVar = this.f;
        return bVar == b.PLAY || bVar == b.RESUME;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable.Callback callback;
        if (this.L) {
            return;
        }
        this.L = true;
        if ((!V || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return h0();
    }

    public boolean j0() {
        return this.t;
    }

    public boolean k0() {
        return this.u;
    }

    public boolean l0(z zVar) {
        return this.m.b(zVar);
    }

    public void m0() {
        this.g.clear();
        this.b.t();
        if (isVisible()) {
            return;
        }
        this.f = b.NONE;
    }

    public void n0() {
        if (this.p == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.l
                @Override // com.airbnb.lottie.p.a
                public final void a(be.j jVar) {
                    this.a.n0();
                }
            });
            return;
        }
        y();
        if (u(O()) || b0() == 0) {
            if (isVisible()) {
                this.b.u();
                this.f = b.NONE;
            } else {
                this.f = b.PLAY;
            }
        }
        if (u(O())) {
            return;
        }
        ie.h hVarV = V();
        if (hVarV != null) {
            D0((int) hVarV.b);
        } else {
            D0((int) (d0() < 0.0f ? X() : W()));
        }
        this.b.j();
        if (isVisible()) {
            return;
        }
        this.f = b.NONE;
    }

    public void o0() {
        this.b.removeAllListeners();
    }

    public void p0(Animator.AnimatorListener animatorListener) {
        this.b.removeListener(animatorListener);
    }

    public void r(Animator.AnimatorListener animatorListener) {
        this.b.addListener(animatorListener);
    }

    public List<ie.e> r0(ie.e eVar) {
        if (this.p == null) {
            pe.e.c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.p.c(eVar, 0, arrayList, new ie.e(new String[0]));
        return arrayList;
    }

    public void s(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.b.addUpdateListener(animatorUpdateListener);
    }

    public void s0() {
        if (this.p == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.i
                @Override // com.airbnb.lottie.p.a
                public final void a(be.j jVar) {
                    this.a.s0();
                }
            });
            return;
        }
        y();
        if (u(O()) || b0() == 0) {
            if (isVisible()) {
                this.b.y();
                this.f = b.NONE;
            } else {
                this.f = b.RESUME;
            }
        }
        if (u(O())) {
            return;
        }
        D0((int) (d0() < 0.0f ? X() : W()));
        this.b.j();
        if (isVisible()) {
            return;
        }
        this.f = b.NONE;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.q = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        pe.e.c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            b bVar = this.f;
            if (bVar == b.PLAY) {
                n0();
                return visible;
            }
            if (bVar == b.RESUME) {
                s0();
                return visible;
            }
        } else {
            if (this.b.isRunning()) {
                m0();
                this.f = b.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.f = b.NONE;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        n0();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        F();
    }

    public <T> void t(final ie.e eVar, final T t, final qe.c<T> cVar) {
        le.c cVar2 = this.p;
        if (cVar2 == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.g
                @Override // com.airbnb.lottie.p.a
                public final void a(be.j jVar) {
                    this.a.t(eVar, t, cVar);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (eVar == ie.e.c) {
            cVar2.i(t, cVar);
        } else if (eVar.d() != null) {
            eVar.d().i(t, cVar);
        } else {
            List<ie.e> listR0 = r0(eVar);
            for (int i = 0; i < listR0.size(); i++) {
                listR0.get(i).d().i(t, cVar);
            }
            zIsEmpty = true ^ listR0.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t == e0.E) {
                T0(Z());
            }
        }
    }

    public boolean u(Context context) {
        if (this.d) {
            return true;
        }
        return this.c && be.f.f().a(context) == ge.a.STANDARD_MOTION;
    }

    public void u0(boolean z) {
        this.t = z;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public void v0(boolean z) {
        this.u = z;
    }

    public void w() {
        this.g.clear();
        this.b.cancel();
        if (isVisible()) {
            return;
        }
        this.f = b.NONE;
    }

    public void w0(be.a aVar) {
        this.M = aVar;
    }

    public void x() {
        if (this.b.isRunning()) {
            this.b.cancel();
            if (!isVisible()) {
                this.f = b.NONE;
            }
        }
        this.a = null;
        this.p = null;
        this.h = null;
        this.T = -3.4028235E38f;
        this.b.i();
        invalidateSelf();
    }

    public void x0(boolean z) {
        if (z != this.v) {
            this.v = z;
            invalidateSelf();
        }
    }

    public void y0(boolean z) {
        if (z != this.o) {
            this.o = z;
            le.c cVar = this.p;
            if (cVar != null) {
                cVar.Q(z);
            }
            invalidateSelf();
        }
    }

    public boolean z0(be.j jVar) {
        if (this.a == jVar) {
            return false;
        }
        this.L = true;
        x();
        this.a = jVar;
        v();
        this.b.A(jVar);
        T0(this.b.getAnimatedFraction());
        Iterator it = new ArrayList(this.g).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                aVar.a(jVar);
            }
            it.remove();
        }
        this.g.clear();
        jVar.x(this.r);
        y();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }
}
