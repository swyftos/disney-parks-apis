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
import ge.v;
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
import ud.a0;
import ud.e0;
import ud.j0;
import ud.m0;
import ud.o0;
import ud.z;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class p extends Drawable implements Drawable.Callback, Animatable {
    private static final boolean T = false;
    private static final List<String> U = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
    private static final Executor V = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ie.f());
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
    private ud.a M;
    private final ValueAnimator.AnimatorUpdateListener N;
    private final Semaphore O;
    private Handler P;
    private Runnable Q;
    private final Runnable R;
    private float S;
    private ud.j a;
    private final ie.h b;
    private boolean c;
    private boolean d;
    private boolean e;
    private b f;
    private final ArrayList<a> g;
    private ae.b h;
    private String i;
    private ae.a j;
    private Map<String, Typeface> k;
    String l;
    private final q m;
    private boolean n;
    private boolean o;
    private ee.c p;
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
        void a(ud.j jVar);
    }

    private enum b {
        NONE,
        PLAY,
        RESUME
    }

    public p() {
        ie.h hVar = new ie.h();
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
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: ud.x
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                com.airbnb.lottie.p.h(this.a, valueAnimator);
            }
        };
        this.N = animatorUpdateListener;
        this.O = new Semaphore(1);
        this.R = new Runnable() { // from class: ud.y
            @Override // java.lang.Runnable
            public final void run() {
                com.airbnb.lottie.p.l(this.a);
            }
        };
        this.S = -3.4028235E38f;
        hVar.addUpdateListener(animatorUpdateListener);
    }

    private void B(Canvas canvas, Matrix matrix, ee.c cVar, int i) {
        if (!this.x) {
            cVar.i(canvas, matrix, i, null);
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        p0(canvas, cVar);
        canvas.restore();
    }

    private void C(Canvas canvas) {
        ee.c cVar = this.p;
        ud.j jVar = this.a;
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
        cVar.i(canvas, this.y, this.q, null);
    }

    private void F(int i, int i2) {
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

    private void G() {
        if (this.A != null) {
            return;
        }
        this.A = new Canvas();
        this.H = new RectF();
        this.I = new Matrix();
        this.K = new Matrix();
        this.B = new Rect();
        this.C = new RectF();
        this.D = new vd.a();
        this.E = new Rect();
        this.F = new Rect();
        this.G = new RectF();
    }

    private Context N() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private ae.a O() {
        if (getCallback() == null) {
            return null;
        }
        if (this.j == null) {
            ae.a aVar = new ae.a(getCallback(), null);
            this.j = aVar;
            String str = this.l;
            if (str != null) {
                aVar.c(str);
            }
        }
        return this.j;
    }

    private ae.b Q() {
        ae.b bVar = this.h;
        if (bVar != null && !bVar.b(N())) {
            this.h = null;
        }
        if (this.h == null) {
            this.h = new ae.b(getCallback(), this.i, null, this.a.j());
        }
        return this.h;
    }

    private boolean a1() {
        ud.j jVar = this.a;
        if (jVar == null) {
            return false;
        }
        float f = this.S;
        float fM = this.b.m();
        this.S = fM;
        return Math.abs(fM - f) * jVar.d() >= 50.0f;
    }

    private boolean f0() {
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
        if (pVar.I()) {
            pVar.invalidateSelf();
            return;
        }
        ee.c cVar = pVar.p;
        if (cVar != null) {
            cVar.M(pVar.b.m());
        }
    }

    public static /* synthetic */ void l(final p pVar) {
        ee.c cVar = pVar.p;
        if (cVar == null) {
            return;
        }
        try {
            pVar.O.acquire();
            cVar.M(pVar.b.m());
            if (T && pVar.L) {
                if (pVar.P == null) {
                    pVar.P = new Handler(Looper.getMainLooper());
                    pVar.Q = new Runnable() { // from class: ud.w
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.airbnb.lottie.p.o(this.a);
                        }
                    };
                }
                pVar.P.post(pVar.Q);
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

    private void p0(Canvas canvas, ee.c cVar) {
        if (this.a == null || cVar == null) {
            return;
        }
        G();
        canvas.getMatrix(this.I);
        canvas.getClipBounds(this.B);
        y(this.B, this.C);
        this.I.mapRect(this.C);
        z(this.C, this.B);
        if (this.o) {
            this.H.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            cVar.b(this.H, null, false);
        }
        this.I.mapRect(this.H);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        s0(this.H, fWidth, fHeight);
        if (!f0()) {
            RectF rectF = this.H;
            Rect rect = this.B;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.H.width());
        int iCeil2 = (int) Math.ceil(this.H.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            return;
        }
        F(iCeil, iCeil2);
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
            this.A.setMatrix(ie.l.a);
            this.A.scale(f, f2);
            cVar.i(this.A, this.y, this.q, null);
            this.I.invert(this.K);
            this.K.mapRect(this.G, this.H);
            z(this.G, this.F);
        }
        this.E.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.z, this.E, this.F, this.D);
    }

    private void s0(RectF rectF, float f, float f2) {
        rectF.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
    }

    private void u() {
        ud.j jVar = this.a;
        if (jVar == null) {
            return;
        }
        ee.c cVar = new ee.c(this, v.b(jVar), jVar.k(), jVar);
        this.p = cVar;
        if (this.s) {
            cVar.K(true);
        }
        this.p.Q(this.o);
    }

    private void x() {
        ud.j jVar = this.a;
        if (jVar == null) {
            return;
        }
        this.x = this.w.useSoftwareRendering(Build.VERSION.SDK_INT, jVar.r(), jVar.m());
    }

    private void y(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    private void z(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public void A(Canvas canvas, Matrix matrix) {
        ee.c cVar = this.p;
        ud.j jVar = this.a;
        if (cVar == null || jVar == null) {
            return;
        }
        boolean zI = I();
        if (zI) {
            try {
                this.O.acquire();
                if (a1()) {
                    S0(this.b.m());
                }
            } catch (InterruptedException unused) {
                if (!zI) {
                    return;
                }
                this.O.release();
                if (cVar.P() == this.b.m()) {
                    return;
                }
            } catch (Throwable th) {
                if (zI) {
                    this.O.release();
                    if (cVar.P() != this.b.m()) {
                        V.execute(this.R);
                    }
                }
                throw th;
            }
        }
        if (this.e) {
            try {
                B(canvas, matrix, cVar, this.q);
            } catch (Throwable th2) {
                ie.e.b("Lottie crashed in draw!", th2);
            }
        } else {
            B(canvas, matrix, cVar, this.q);
        }
        this.L = false;
        if (zI) {
            this.O.release();
            if (cVar.P() == this.b.m()) {
                return;
            }
            V.execute(this.R);
        }
    }

    public void A0(ud.c cVar) {
        ae.a aVar = this.j;
        if (aVar != null) {
            aVar.d(cVar);
        }
    }

    public void B0(Map<String, Typeface> map) {
        if (map == this.k) {
            return;
        }
        this.k = map;
        invalidateSelf();
    }

    public void C0(final int i) {
        if (this.a == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.o
                @Override // com.airbnb.lottie.p.a
                public final void a(ud.j jVar) {
                    this.a.C0(i);
                }
            });
        } else {
            this.b.E(i);
        }
    }

    public void D(z zVar, boolean z) {
        boolean zA = this.m.a(zVar, z);
        if (this.a == null || !zA) {
            return;
        }
        u();
    }

    @Deprecated
    public void D0(boolean z) {
        this.d = z;
    }

    public void E() {
        this.g.clear();
        this.b.l();
        if (isVisible()) {
            return;
        }
        this.f = b.NONE;
    }

    public void E0(ud.d dVar) {
        ae.b bVar = this.h;
        if (bVar != null) {
            bVar.d(dVar);
        }
    }

    public void F0(String str) {
        this.i = str;
    }

    public void G0(boolean z) {
        this.n = z;
    }

    public ud.a H() {
        ud.a aVar = this.M;
        return aVar != null ? aVar : ud.f.d();
    }

    public void H0(final int i) {
        if (this.a == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.d
                @Override // com.airbnb.lottie.p.a
                public final void a(ud.j jVar) {
                    this.a.H0(i);
                }
            });
        } else {
            this.b.G(i + 0.99f);
        }
    }

    public boolean I() {
        return H() == ud.a.ENABLED;
    }

    public void I0(final String str) {
        ud.j jVar = this.a;
        if (jVar == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.j
                @Override // com.airbnb.lottie.p.a
                public final void a(ud.j jVar2) {
                    this.a.I0(str);
                }
            });
            return;
        }
        be.h hVarL = jVar.l(str);
        if (hVarL != null) {
            H0((int) (hVarL.b + hVarL.c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public Bitmap J(String str) {
        ae.b bVarQ = Q();
        if (bVarQ != null) {
            return bVarQ.a(str);
        }
        return null;
    }

    public void J0(final float f) {
        ud.j jVar = this.a;
        if (jVar == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.g
                @Override // com.airbnb.lottie.p.a
                public final void a(ud.j jVar2) {
                    this.a.J0(f);
                }
            });
        } else {
            this.b.G(ie.j.i(jVar.p(), this.a.f(), f));
        }
    }

    public boolean K() {
        return this.v;
    }

    public void K0(final int i, final int i2) {
        if (this.a == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.c
                @Override // com.airbnb.lottie.p.a
                public final void a(ud.j jVar) {
                    this.a.K0(i, i2);
                }
            });
        } else {
            this.b.H(i, i2 + 0.99f);
        }
    }

    public boolean L() {
        return this.o;
    }

    public void L0(final String str) {
        ud.j jVar = this.a;
        if (jVar == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.b
                @Override // com.airbnb.lottie.p.a
                public final void a(ud.j jVar2) {
                    this.a.L0(str);
                }
            });
            return;
        }
        be.h hVarL = jVar.l(str);
        if (hVarL != null) {
            int i = (int) hVarL.b;
            K0(i, ((int) hVarL.c) + i);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    public ud.j M() {
        return this.a;
    }

    public void M0(final float f, final float f2) {
        ud.j jVar = this.a;
        if (jVar == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.h
                @Override // com.airbnb.lottie.p.a
                public final void a(ud.j jVar2) {
                    this.a.M0(f, f2);
                }
            });
        } else {
            K0((int) ie.j.i(jVar.p(), this.a.f(), f), (int) ie.j.i(this.a.p(), this.a.f(), f2));
        }
    }

    public void N0(final int i) {
        if (this.a == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.e
                @Override // com.airbnb.lottie.p.a
                public final void a(ud.j jVar) {
                    this.a.N0(i);
                }
            });
        } else {
            this.b.I(i);
        }
    }

    public void O0(final String str) {
        ud.j jVar = this.a;
        if (jVar == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.k
                @Override // com.airbnb.lottie.p.a
                public final void a(ud.j jVar2) {
                    this.a.O0(str);
                }
            });
            return;
        }
        be.h hVarL = jVar.l(str);
        if (hVarL != null) {
            N0((int) hVarL.b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public int P() {
        return (int) this.b.n();
    }

    public void P0(final float f) {
        ud.j jVar = this.a;
        if (jVar == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.m
                @Override // com.airbnb.lottie.p.a
                public final void a(ud.j jVar2) {
                    this.a.P0(f);
                }
            });
        } else {
            N0((int) ie.j.i(jVar.p(), this.a.f(), f));
        }
    }

    public void Q0(boolean z) {
        if (this.s == z) {
            return;
        }
        this.s = z;
        ee.c cVar = this.p;
        if (cVar != null) {
            cVar.K(z);
        }
    }

    public String R() {
        return this.i;
    }

    public void R0(boolean z) {
        this.r = z;
        ud.j jVar = this.a;
        if (jVar != null) {
            jVar.x(z);
        }
    }

    public a0 S(String str) {
        ud.j jVar = this.a;
        if (jVar == null) {
            return null;
        }
        return jVar.j().get(str);
    }

    public void S0(final float f) {
        if (this.a == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.n
                @Override // com.airbnb.lottie.p.a
                public final void a(ud.j jVar) {
                    this.a.S0(f);
                }
            });
            return;
        }
        if (ud.f.h()) {
            ud.f.b("Drawable#setProgress");
        }
        this.b.E(this.a.h(f));
        if (ud.f.h()) {
            ud.f.c("Drawable#setProgress");
        }
    }

    public boolean T() {
        return this.n;
    }

    public void T0(m0 m0Var) {
        this.w = m0Var;
        x();
    }

    public be.h U() {
        Iterator<String> it = U.iterator();
        be.h hVarL = null;
        while (it.hasNext()) {
            hVarL = this.a.l(it.next());
            if (hVarL != null) {
                break;
            }
        }
        return hVarL;
    }

    public void U0(int i) {
        this.b.setRepeatCount(i);
    }

    public float V() {
        return this.b.p();
    }

    public void V0(int i) {
        this.b.setRepeatMode(i);
    }

    public float W() {
        return this.b.r();
    }

    public void W0(boolean z) {
        this.e = z;
    }

    public j0 X() {
        ud.j jVar = this.a;
        if (jVar != null) {
            return jVar.n();
        }
        return null;
    }

    public void X0(float f) {
        this.b.J(f);
    }

    public float Y() {
        return this.b.m();
    }

    public void Y0(o0 o0Var) {
    }

    public m0 Z() {
        return this.x ? m0.SOFTWARE : m0.HARDWARE;
    }

    public void Z0(boolean z) {
        this.b.K(z);
    }

    public int a0() {
        return this.b.getRepeatCount();
    }

    @SuppressLint({"WrongConstant"})
    public int b0() {
        return this.b.getRepeatMode();
    }

    public boolean b1() {
        return this.k == null && this.a.c().p() > 0;
    }

    public float c0() {
        return this.b.s();
    }

    public o0 d0() {
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float fP;
        float fM;
        ee.c cVar = this.p;
        if (cVar == null) {
            return;
        }
        boolean zI = I();
        if (zI) {
            try {
                this.O.acquire();
            } catch (InterruptedException unused) {
                if (!zI) {
                    return;
                } else {
                    if ((fP > fM ? 1 : (fP == fM ? 0 : -1)) == 0) {
                        return;
                    }
                }
            } finally {
                if (ud.f.h()) {
                    ud.f.c("Drawable#draw");
                }
                if (zI) {
                    this.O.release();
                    if (cVar.P() != this.b.m()) {
                        V.execute(this.R);
                    }
                }
            }
        }
        if (ud.f.h()) {
            ud.f.b("Drawable#draw");
        }
        if (zI && a1()) {
            S0(this.b.m());
        }
        if (this.e) {
            try {
                if (this.x) {
                    p0(canvas, cVar);
                } else {
                    C(canvas);
                }
            } catch (Throwable th) {
                ie.e.b("Lottie crashed in draw!", th);
            }
        } else if (this.x) {
            p0(canvas, cVar);
        } else {
            C(canvas);
        }
        this.L = false;
    }

    public Typeface e0(be.c cVar) {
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
        ae.a aVarO = O();
        if (aVarO != null) {
            return aVarO.b(cVar);
        }
        return null;
    }

    public boolean g0() {
        ie.h hVar = this.b;
        if (hVar == null) {
            return false;
        }
        return hVar.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        ud.j jVar = this.a;
        if (jVar == null) {
            return -1;
        }
        return jVar.b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        ud.j jVar = this.a;
        if (jVar == null) {
            return -1;
        }
        return jVar.b().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    boolean h0() {
        if (isVisible()) {
            return this.b.isRunning();
        }
        b bVar = this.f;
        return bVar == b.PLAY || bVar == b.RESUME;
    }

    public boolean i0() {
        return this.t;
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
        if ((!T || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return g0();
    }

    public boolean j0() {
        return this.u;
    }

    public boolean k0(z zVar) {
        return this.m.b(zVar);
    }

    public void l0() {
        this.g.clear();
        this.b.u();
        if (isVisible()) {
            return;
        }
        this.f = b.NONE;
    }

    public void m0() {
        if (this.p == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.l
                @Override // com.airbnb.lottie.p.a
                public final void a(ud.j jVar) {
                    this.a.m0();
                }
            });
            return;
        }
        x();
        if (t(N()) || a0() == 0) {
            if (isVisible()) {
                this.b.v();
                this.f = b.NONE;
            } else {
                this.f = b.PLAY;
            }
        }
        if (t(N())) {
            return;
        }
        be.h hVarU = U();
        if (hVarU != null) {
            C0((int) hVarU.b);
        } else {
            C0((int) (c0() < 0.0f ? W() : V()));
        }
        this.b.l();
        if (isVisible()) {
            return;
        }
        this.f = b.NONE;
    }

    public void n0() {
        this.b.removeAllListeners();
    }

    public void o0(Animator.AnimatorListener animatorListener) {
        this.b.removeListener(animatorListener);
    }

    public List<be.e> q0(be.e eVar) {
        if (this.p == null) {
            ie.e.c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.p.f(eVar, 0, arrayList, new be.e(new String[0]));
        return arrayList;
    }

    public void r(Animator.AnimatorListener animatorListener) {
        this.b.addListener(animatorListener);
    }

    public void r0() {
        if (this.p == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.i
                @Override // com.airbnb.lottie.p.a
                public final void a(ud.j jVar) {
                    this.a.r0();
                }
            });
            return;
        }
        x();
        if (t(N()) || a0() == 0) {
            if (isVisible()) {
                this.b.z();
                this.f = b.NONE;
            } else {
                this.f = b.RESUME;
            }
        }
        if (t(N())) {
            return;
        }
        C0((int) (c0() < 0.0f ? W() : V()));
        this.b.l();
        if (isVisible()) {
            return;
        }
        this.f = b.NONE;
    }

    public <T> void s(final be.e eVar, final T t, final je.c<T> cVar) {
        ee.c cVar2 = this.p;
        if (cVar2 == null) {
            this.g.add(new a() { // from class: com.airbnb.lottie.f
                @Override // com.airbnb.lottie.p.a
                public final void a(ud.j jVar) {
                    this.a.s(eVar, t, cVar);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (eVar == be.e.c) {
            cVar2.h(t, cVar);
        } else if (eVar.d() != null) {
            eVar.d().h(t, cVar);
        } else {
            List<be.e> listQ0 = q0(eVar);
            for (int i = 0; i < listQ0.size(); i++) {
                listQ0.get(i).d().h(t, cVar);
            }
            zIsEmpty = true ^ listQ0.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t == e0.E) {
                S0(Y());
            }
        }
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
        ie.e.c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            b bVar = this.f;
            if (bVar == b.PLAY) {
                m0();
                return visible;
            }
            if (bVar == b.RESUME) {
                r0();
                return visible;
            }
        } else {
            if (this.b.isRunning()) {
                l0();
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
        m0();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        E();
    }

    public boolean t(Context context) {
        if (this.d) {
            return true;
        }
        return this.c && ud.f.f().a(context) == zd.a.STANDARD_MOTION;
    }

    public void t0(boolean z) {
        this.t = z;
    }

    public void u0(boolean z) {
        this.u = z;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public void v() {
        this.g.clear();
        this.b.cancel();
        if (isVisible()) {
            return;
        }
        this.f = b.NONE;
    }

    public void v0(ud.a aVar) {
        this.M = aVar;
    }

    public void w() {
        if (this.b.isRunning()) {
            this.b.cancel();
            if (!isVisible()) {
                this.f = b.NONE;
            }
        }
        this.a = null;
        this.p = null;
        this.h = null;
        this.S = -3.4028235E38f;
        this.b.k();
        invalidateSelf();
    }

    public void w0(boolean z) {
        if (z != this.v) {
            this.v = z;
            invalidateSelf();
        }
    }

    public void x0(boolean z) {
        if (z != this.o) {
            this.o = z;
            ee.c cVar = this.p;
            if (cVar != null) {
                cVar.Q(z);
            }
            invalidateSelf();
        }
    }

    public boolean y0(ud.j jVar) {
        if (this.a == jVar) {
            return false;
        }
        this.L = true;
        w();
        this.a = jVar;
        u();
        this.b.D(jVar);
        S0(this.b.getAnimatedFraction());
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
        x();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public void z0(String str) {
        this.l = str;
        ae.a aVarO = O();
        if (aVarO != null) {
            aVarO.c(str);
        }
    }
}
