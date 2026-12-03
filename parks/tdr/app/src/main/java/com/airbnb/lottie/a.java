package com.airbnb.lottie;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p120y2.s;

/* JADX INFO: compiled from: LottieDrawable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f13890a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p072o2.d f13891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A2.e f13892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f13893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f13894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f13895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f13896g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ArrayList<o> f13897h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ValueAnimator.AnimatorUpdateListener f13898i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p092s2.b f13899j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f13900k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private p092s2.a f13901l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f13902m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p110w2.b f13903n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f13904o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f13905p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f13906q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f13907r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f13908s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f13909t;

    /* JADX INFO: renamed from: com.airbnb.lottie.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LottieDrawable.java */
    class C0148a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f13910a;

        C0148a(String str) {
            this.f13910a = str;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p072o2.d dVar) {
            a.this.Y(this.f13910a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class b implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f13912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f13913b;

        b(int i5, int i6) {
            this.f13912a = i5;
            this.f13913b = i6;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p072o2.d dVar) {
            a.this.X(this.f13912a, this.f13913b);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class c implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f13915a;

        c(int i5) {
            this.f13915a = i5;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p072o2.d dVar) {
            a.this.Q(this.f13915a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class d implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f13917a;

        d(float f5) {
            this.f13917a = f5;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p072o2.d dVar) {
            a.this.e0(this.f13917a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class e implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p097t2.e f13919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f13920b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ B2.c f13921c;

        e(p097t2.e eVar, Object obj, B2.c cVar) {
            this.f13919a = eVar;
            this.f13920b = obj;
            this.f13921c = cVar;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p072o2.d dVar) {
            a.this.c(this.f13919a, this.f13920b, this.f13921c);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class f implements ValueAnimator.AnimatorUpdateListener {
        f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (a.this.f13903n != null) {
                a.this.f13903n.H(a.this.f13892c.m());
            }
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class g implements o {
        g() {
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p072o2.d dVar) {
            a.this.K();
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class h implements o {
        h() {
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p072o2.d dVar) {
            a.this.M();
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class i implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f13926a;

        i(int i5) {
            this.f13926a = i5;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p072o2.d dVar) {
            a.this.Z(this.f13926a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class j implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f13928a;

        j(float f5) {
            this.f13928a = f5;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p072o2.d dVar) {
            a.this.b0(this.f13928a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class k implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f13930a;

        k(int i5) {
            this.f13930a = i5;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p072o2.d dVar) {
            a.this.U(this.f13930a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class l implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f13932a;

        l(float f5) {
            this.f13932a = f5;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p072o2.d dVar) {
            a.this.W(this.f13932a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class m implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f13934a;

        m(String str) {
            this.f13934a = str;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p072o2.d dVar) {
            a.this.a0(this.f13934a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class n implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f13936a;

        n(String str) {
            this.f13936a = str;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p072o2.d dVar) {
            a.this.V(this.f13936a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    private interface o {
        void a(p072o2.d dVar);
    }

    public a() {
        A2.e eVar = new A2.e();
        this.f13892c = eVar;
        this.f13893d = 1.0f;
        this.f13894e = true;
        this.f13895f = false;
        this.f13896g = false;
        this.f13897h = new ArrayList<>();
        f fVar = new f();
        this.f13898i = fVar;
        this.f13904o = 255;
        this.f13908s = true;
        this.f13909t = false;
        eVar.addUpdateListener(fVar);
    }

    private boolean d() {
        return this.f13894e || this.f13895f;
    }

    private float e(Rect rect) {
        return rect.width() / rect.height();
    }

    private boolean f() {
        p072o2.d dVar = this.f13891b;
        return dVar == null || getBounds().isEmpty() || e(getBounds()) == e(dVar.b());
    }

    private void g() {
        p110w2.b bVar = new p110w2.b(this, s.a(this.f13891b), this.f13891b.k(), this.f13891b);
        this.f13903n = bVar;
        if (this.f13906q) {
            bVar.F(true);
        }
    }

    private void j(Canvas canvas) {
        if (f()) {
            l(canvas);
        } else {
            k(canvas);
        }
    }

    private void k(Canvas canvas) {
        float f5;
        if (this.f13903n == null) {
            return;
        }
        Rect bounds = getBounds();
        float fWidth = bounds.width() / this.f13891b.b().width();
        float fHeight = bounds.height() / this.f13891b.b().height();
        int iSave = -1;
        if (this.f13908s) {
            float fMin = Math.min(fWidth, fHeight);
            if (fMin < 1.0f) {
                f5 = 1.0f / fMin;
                fWidth /= f5;
                fHeight /= f5;
            } else {
                f5 = 1.0f;
            }
            if (f5 > 1.0f) {
                iSave = canvas.save();
                float fWidth2 = bounds.width() / 2.0f;
                float fHeight2 = bounds.height() / 2.0f;
                float f6 = fWidth2 * fMin;
                float f7 = fMin * fHeight2;
                canvas.translate(fWidth2 - f6, fHeight2 - f7);
                canvas.scale(f5, f5, f6, f7);
            }
        }
        this.f13890a.reset();
        this.f13890a.preScale(fWidth, fHeight);
        this.f13903n.g(canvas, this.f13890a, this.f13904o);
        if (iSave > 0) {
            canvas.restoreToCount(iSave);
        }
    }

    private void l(Canvas canvas) {
        float f5;
        int iSave;
        if (this.f13903n == null) {
            return;
        }
        float f6 = this.f13893d;
        float fX = x(canvas);
        if (f6 > fX) {
            f5 = this.f13893d / fX;
        } else {
            fX = f6;
            f5 = 1.0f;
        }
        if (f5 > 1.0f) {
            iSave = canvas.save();
            float fWidth = this.f13891b.b().width() / 2.0f;
            float fHeight = this.f13891b.b().height() / 2.0f;
            float f7 = fWidth * fX;
            float f8 = fHeight * fX;
            canvas.translate((D() * fWidth) - f7, (D() * fHeight) - f8);
            canvas.scale(f5, f5, f7, f8);
        } else {
            iSave = -1;
        }
        this.f13890a.reset();
        this.f13890a.preScale(fX, fX);
        this.f13903n.g(canvas, this.f13890a, this.f13904o);
        if (iSave > 0) {
            canvas.restoreToCount(iSave);
        }
    }

    private Context q() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private p092s2.a r() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f13901l == null) {
            this.f13901l = new p092s2.a(getCallback(), null);
        }
        return this.f13901l;
    }

    private p092s2.b u() {
        if (getCallback() == null) {
            return null;
        }
        p092s2.b bVar = this.f13899j;
        if (bVar != null && !bVar.b(q())) {
            this.f13899j = null;
        }
        if (this.f13899j == null) {
            this.f13899j = new p092s2.b(getCallback(), this.f13900k, null, this.f13891b.j());
        }
        return this.f13899j;
    }

    private float x(Canvas canvas) {
        return Math.min(canvas.getWidth() / this.f13891b.b().width(), canvas.getHeight() / this.f13891b.b().height());
    }

    public float A() {
        return this.f13892c.m();
    }

    public int B() {
        return this.f13892c.getRepeatCount();
    }

    @SuppressLint({"WrongConstant"})
    public int C() {
        return this.f13892c.getRepeatMode();
    }

    public float D() {
        return this.f13893d;
    }

    public float E() {
        return this.f13892c.r();
    }

    public p072o2.o F() {
        return null;
    }

    public Typeface G(String str, String str2) {
        p092s2.a aVarR = r();
        if (aVarR != null) {
            return aVarR.b(str, str2);
        }
        return null;
    }

    public boolean H() {
        A2.e eVar = this.f13892c;
        if (eVar == null) {
            return false;
        }
        return eVar.isRunning();
    }

    public boolean I() {
        return this.f13907r;
    }

    public void J() {
        this.f13897h.clear();
        this.f13892c.t();
    }

    public void K() {
        if (this.f13903n == null) {
            this.f13897h.add(new g());
            return;
        }
        if (d() || B() == 0) {
            this.f13892c.u();
        }
        if (d()) {
            return;
        }
        Q((int) (E() < 0.0f ? y() : w()));
        this.f13892c.l();
    }

    public List<p097t2.e> L(p097t2.e eVar) {
        if (this.f13903n == null) {
            A2.d.c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.f13903n.d(eVar, 0, arrayList, new p097t2.e(new String[0]));
        return arrayList;
    }

    public void M() {
        if (this.f13903n == null) {
            this.f13897h.add(new h());
            return;
        }
        if (d() || B() == 0) {
            this.f13892c.y();
        }
        if (d()) {
            return;
        }
        Q((int) (E() < 0.0f ? y() : w()));
        this.f13892c.l();
    }

    public void N(boolean z4) {
        this.f13907r = z4;
    }

    public boolean O(p072o2.d dVar) {
        if (this.f13891b == dVar) {
            return false;
        }
        this.f13909t = false;
        i();
        this.f13891b = dVar;
        g();
        this.f13892c.A(dVar);
        e0(this.f13892c.getAnimatedFraction());
        i0(this.f13893d);
        Iterator it = new ArrayList(this.f13897h).iterator();
        while (it.hasNext()) {
            o oVar = (o) it.next();
            if (oVar != null) {
                oVar.a(dVar);
            }
            it.remove();
        }
        this.f13897h.clear();
        dVar.v(this.f13905p);
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof ImageView)) {
            return true;
        }
        ImageView imageView = (ImageView) callback;
        imageView.setImageDrawable(null);
        imageView.setImageDrawable(this);
        return true;
    }

    public void P(p072o2.a aVar) {
        p092s2.a aVar2 = this.f13901l;
        if (aVar2 != null) {
            aVar2.c(aVar);
        }
    }

    public void Q(int i5) {
        if (this.f13891b == null) {
            this.f13897h.add(new c(i5));
        } else {
            this.f13892c.B(i5);
        }
    }

    public void R(boolean z4) {
        this.f13895f = z4;
    }

    public void S(p072o2.b bVar) {
        p092s2.b bVar2 = this.f13899j;
        if (bVar2 != null) {
            bVar2.d(bVar);
        }
    }

    public void T(String str) {
        this.f13900k = str;
    }

    public void U(int i5) {
        if (this.f13891b == null) {
            this.f13897h.add(new k(i5));
        } else {
            this.f13892c.C(i5 + 0.99f);
        }
    }

    public void V(String str) {
        p072o2.d dVar = this.f13891b;
        if (dVar == null) {
            this.f13897h.add(new n(str));
            return;
        }
        p097t2.h hVarL = dVar.l(str);
        if (hVarL != null) {
            U((int) (hVarL.f19889b + hVarL.f19890c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void W(float f5) {
        p072o2.d dVar = this.f13891b;
        if (dVar == null) {
            this.f13897h.add(new l(f5));
        } else {
            U((int) A2.g.k(dVar.p(), this.f13891b.f(), f5));
        }
    }

    public void X(int i5, int i6) {
        if (this.f13891b == null) {
            this.f13897h.add(new b(i5, i6));
        } else {
            this.f13892c.D(i5, i6 + 0.99f);
        }
    }

    public void Y(String str) {
        p072o2.d dVar = this.f13891b;
        if (dVar == null) {
            this.f13897h.add(new C0148a(str));
            return;
        }
        p097t2.h hVarL = dVar.l(str);
        if (hVarL != null) {
            int i5 = (int) hVarL.f19889b;
            X(i5, ((int) hVarL.f19890c) + i5);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    public void Z(int i5) {
        if (this.f13891b == null) {
            this.f13897h.add(new i(i5));
        } else {
            this.f13892c.F(i5);
        }
    }

    public void a0(String str) {
        p072o2.d dVar = this.f13891b;
        if (dVar == null) {
            this.f13897h.add(new m(str));
            return;
        }
        p097t2.h hVarL = dVar.l(str);
        if (hVarL != null) {
            Z((int) hVarL.f19889b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void b0(float f5) {
        p072o2.d dVar = this.f13891b;
        if (dVar == null) {
            this.f13897h.add(new j(f5));
        } else {
            Z((int) A2.g.k(dVar.p(), this.f13891b.f(), f5));
        }
    }

    public <T> void c(p097t2.e eVar, T t5, B2.c<T> cVar) {
        p110w2.b bVar = this.f13903n;
        if (bVar == null) {
            this.f13897h.add(new e(eVar, t5, cVar));
            return;
        }
        boolean zIsEmpty = true;
        if (eVar == p097t2.e.f19882c) {
            bVar.c(t5, cVar);
        } else if (eVar.d() != null) {
            eVar.d().c(t5, cVar);
        } else {
            List<p097t2.e> listL = L(eVar);
            for (int i5 = 0; i5 < listL.size(); i5++) {
                listL.get(i5).d().c(t5, cVar);
            }
            zIsEmpty = true ^ listL.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t5 == p072o2.j.f19189C) {
                e0(A());
            }
        }
    }

    public void c0(boolean z4) {
        if (this.f13906q == z4) {
            return;
        }
        this.f13906q = z4;
        p110w2.b bVar = this.f13903n;
        if (bVar != null) {
            bVar.F(z4);
        }
    }

    public void d0(boolean z4) {
        this.f13905p = z4;
        p072o2.d dVar = this.f13891b;
        if (dVar != null) {
            dVar.v(z4);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f13909t = false;
        p072o2.c.a("Drawable#draw");
        if (this.f13896g) {
            try {
                j(canvas);
            } catch (Throwable th) {
                A2.d.b("Lottie crashed in draw!", th);
            }
        } else {
            j(canvas);
        }
        p072o2.c.b("Drawable#draw");
    }

    public void e0(float f5) {
        if (this.f13891b == null) {
            this.f13897h.add(new d(f5));
            return;
        }
        p072o2.c.a("Drawable#setProgress");
        this.f13892c.B(this.f13891b.h(f5));
        p072o2.c.b("Drawable#setProgress");
    }

    public void f0(int i5) {
        this.f13892c.setRepeatCount(i5);
    }

    public void g0(int i5) {
        this.f13892c.setRepeatMode(i5);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f13904o;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        p072o2.d dVar = this.f13891b;
        if (dVar == null) {
            return -1;
        }
        return (int) (dVar.b().height() * D());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        p072o2.d dVar = this.f13891b;
        if (dVar == null) {
            return -1;
        }
        return (int) (dVar.b().width() * D());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void h() {
        this.f13897h.clear();
        this.f13892c.cancel();
    }

    public void h0(boolean z4) {
        this.f13896g = z4;
    }

    public void i() {
        if (this.f13892c.isRunning()) {
            this.f13892c.cancel();
        }
        this.f13891b = null;
        this.f13903n = null;
        this.f13899j = null;
        this.f13892c.j();
        invalidateSelf();
    }

    public void i0(float f5) {
        this.f13893d = f5;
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
        if (this.f13909t) {
            return;
        }
        this.f13909t = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return H();
    }

    public void j0(float f5) {
        this.f13892c.H(f5);
    }

    void k0(Boolean bool) {
        this.f13894e = bool.booleanValue();
    }

    public void m(boolean z4) {
        if (this.f13902m == z4) {
            return;
        }
        this.f13902m = z4;
        if (this.f13891b != null) {
            g();
        }
    }

    public boolean m0() {
        return this.f13891b.c().r() > 0;
    }

    public boolean n() {
        return this.f13902m;
    }

    public void o() {
        this.f13897h.clear();
        this.f13892c.l();
    }

    public p072o2.d p() {
        return this.f13891b;
    }

    public int s() {
        return (int) this.f13892c.n();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j5) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j5);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i5) {
        this.f13904o = i5;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        A2.d.c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View) || ((View) callback).isInEditMode()) {
            return;
        }
        K();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        o();
    }

    public Bitmap t(String str) {
        p092s2.b bVarU = u();
        if (bVarU != null) {
            return bVarU.a(str);
        }
        p072o2.d dVar = this.f13891b;
        p072o2.f fVar = dVar == null ? null : dVar.j().get(str);
        if (fVar != null) {
            return fVar.a();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public String v() {
        return this.f13900k;
    }

    public float w() {
        return this.f13892c.p();
    }

    public float y() {
        return this.f13892c.q();
    }

    public p072o2.l z() {
        p072o2.d dVar = this.f13891b;
        if (dVar != null) {
            return dVar.n();
        }
        return null;
    }

    public void l0(p072o2.o oVar) {
    }
}
