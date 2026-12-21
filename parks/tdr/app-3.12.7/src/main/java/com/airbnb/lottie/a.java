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
import p303x2.s;

/* JADX INFO: compiled from: LottieDrawable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f23368a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p173n2.d f23369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p329z2.e f23370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f23371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f23372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f23373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f23374g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ArrayList<o> f23375h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ValueAnimator.AnimatorUpdateListener f23376i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p225r2.b f23377j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f23378k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private p225r2.a f23379l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f23380m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p277v2.b f23381n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f23382o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f23383p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f23384q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f23385r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f23386s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f23387t;

    /* JADX INFO: renamed from: com.airbnb.lottie.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LottieDrawable.java */
    class C0269a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23388a;

        C0269a(String str) {
            this.f23388a = str;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p173n2.d dVar) {
            a.this.Y(this.f23388a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class b implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23390a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f23391b;

        b(int i10, int i11) {
            this.f23390a = i10;
            this.f23391b = i11;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p173n2.d dVar) {
            a.this.X(this.f23390a, this.f23391b);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class c implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23393a;

        c(int i10) {
            this.f23393a = i10;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p173n2.d dVar) {
            a.this.Q(this.f23393a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class d implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f23395a;

        d(float f10) {
            this.f23395a = f10;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p173n2.d dVar) {
            a.this.e0(this.f23395a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class e implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p238s2.e f23397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f23398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ A2.c f23399c;

        e(p238s2.e eVar, Object obj, A2.c cVar) {
            this.f23397a = eVar;
            this.f23398b = obj;
            this.f23399c = cVar;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p173n2.d dVar) {
            a.this.c(this.f23397a, this.f23398b, this.f23399c);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class f implements ValueAnimator.AnimatorUpdateListener {
        f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (a.this.f23381n != null) {
                a.this.f23381n.H(a.this.f23370c.m());
            }
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class g implements o {
        g() {
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p173n2.d dVar) {
            a.this.K();
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class h implements o {
        h() {
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p173n2.d dVar) {
            a.this.M();
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class i implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23404a;

        i(int i10) {
            this.f23404a = i10;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p173n2.d dVar) {
            a.this.Z(this.f23404a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class j implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f23406a;

        j(float f10) {
            this.f23406a = f10;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p173n2.d dVar) {
            a.this.b0(this.f23406a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class k implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23408a;

        k(int i10) {
            this.f23408a = i10;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p173n2.d dVar) {
            a.this.U(this.f23408a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class l implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f23410a;

        l(float f10) {
            this.f23410a = f10;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p173n2.d dVar) {
            a.this.W(this.f23410a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class m implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23412a;

        m(String str) {
            this.f23412a = str;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p173n2.d dVar) {
            a.this.a0(this.f23412a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    class n implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23414a;

        n(String str) {
            this.f23414a = str;
        }

        @Override // com.airbnb.lottie.a.o
        public void a(p173n2.d dVar) {
            a.this.V(this.f23414a);
        }
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    private interface o {
        void a(p173n2.d dVar);
    }

    public a() {
        p329z2.e eVar = new p329z2.e();
        this.f23370c = eVar;
        this.f23371d = 1.0f;
        this.f23372e = true;
        this.f23373f = false;
        this.f23374g = false;
        this.f23375h = new ArrayList<>();
        f fVar = new f();
        this.f23376i = fVar;
        this.f23382o = 255;
        this.f23386s = true;
        this.f23387t = false;
        eVar.addUpdateListener(fVar);
    }

    private boolean d() {
        return this.f23372e || this.f23373f;
    }

    private float e(Rect rect) {
        return rect.width() / rect.height();
    }

    private boolean f() {
        p173n2.d dVar = this.f23369b;
        return dVar == null || getBounds().isEmpty() || e(getBounds()) == e(dVar.b());
    }

    private void g() {
        p277v2.b bVar = new p277v2.b(this, s.a(this.f23369b), this.f23369b.k(), this.f23369b);
        this.f23381n = bVar;
        if (this.f23384q) {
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
        float f10;
        if (this.f23381n == null) {
            return;
        }
        Rect bounds = getBounds();
        float fWidth = bounds.width() / this.f23369b.b().width();
        float fHeight = bounds.height() / this.f23369b.b().height();
        int iSave = -1;
        if (this.f23386s) {
            float fMin = Math.min(fWidth, fHeight);
            if (fMin < 1.0f) {
                f10 = 1.0f / fMin;
                fWidth /= f10;
                fHeight /= f10;
            } else {
                f10 = 1.0f;
            }
            if (f10 > 1.0f) {
                iSave = canvas.save();
                float fWidth2 = bounds.width() / 2.0f;
                float fHeight2 = bounds.height() / 2.0f;
                float f11 = fWidth2 * fMin;
                float f12 = fMin * fHeight2;
                canvas.translate(fWidth2 - f11, fHeight2 - f12);
                canvas.scale(f10, f10, f11, f12);
            }
        }
        this.f23368a.reset();
        this.f23368a.preScale(fWidth, fHeight);
        this.f23381n.g(canvas, this.f23368a, this.f23382o);
        if (iSave > 0) {
            canvas.restoreToCount(iSave);
        }
    }

    private void l(Canvas canvas) {
        float f10;
        int iSave;
        if (this.f23381n == null) {
            return;
        }
        float f11 = this.f23371d;
        float fX = x(canvas);
        if (f11 > fX) {
            f10 = this.f23371d / fX;
        } else {
            fX = f11;
            f10 = 1.0f;
        }
        if (f10 > 1.0f) {
            iSave = canvas.save();
            float fWidth = this.f23369b.b().width() / 2.0f;
            float fHeight = this.f23369b.b().height() / 2.0f;
            float f12 = fWidth * fX;
            float f13 = fHeight * fX;
            canvas.translate((D() * fWidth) - f12, (D() * fHeight) - f13);
            canvas.scale(f10, f10, f12, f13);
        } else {
            iSave = -1;
        }
        this.f23368a.reset();
        this.f23368a.preScale(fX, fX);
        this.f23381n.g(canvas, this.f23368a, this.f23382o);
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

    private p225r2.a r() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f23379l == null) {
            this.f23379l = new p225r2.a(getCallback(), null);
        }
        return this.f23379l;
    }

    private p225r2.b u() {
        if (getCallback() == null) {
            return null;
        }
        p225r2.b bVar = this.f23377j;
        if (bVar != null && !bVar.b(q())) {
            this.f23377j = null;
        }
        if (this.f23377j == null) {
            this.f23377j = new p225r2.b(getCallback(), this.f23378k, null, this.f23369b.j());
        }
        return this.f23377j;
    }

    private float x(Canvas canvas) {
        return Math.min(canvas.getWidth() / this.f23369b.b().width(), canvas.getHeight() / this.f23369b.b().height());
    }

    public float A() {
        return this.f23370c.m();
    }

    public int B() {
        return this.f23370c.getRepeatCount();
    }

    @SuppressLint({"WrongConstant"})
    public int C() {
        return this.f23370c.getRepeatMode();
    }

    public float D() {
        return this.f23371d;
    }

    public float E() {
        return this.f23370c.r();
    }

    public p173n2.o F() {
        return null;
    }

    public Typeface G(String str, String str2) {
        p225r2.a aVarR = r();
        if (aVarR != null) {
            return aVarR.b(str, str2);
        }
        return null;
    }

    public boolean H() {
        p329z2.e eVar = this.f23370c;
        if (eVar == null) {
            return false;
        }
        return eVar.isRunning();
    }

    public boolean I() {
        return this.f23385r;
    }

    public void J() {
        this.f23375h.clear();
        this.f23370c.t();
    }

    public void K() {
        if (this.f23381n == null) {
            this.f23375h.add(new g());
            return;
        }
        if (d() || B() == 0) {
            this.f23370c.u();
        }
        if (d()) {
            return;
        }
        Q((int) (E() < 0.0f ? y() : w()));
        this.f23370c.l();
    }

    public List<p238s2.e> L(p238s2.e eVar) {
        if (this.f23381n == null) {
            p329z2.d.c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.f23381n.c(eVar, 0, arrayList, new p238s2.e(new String[0]));
        return arrayList;
    }

    public void M() {
        if (this.f23381n == null) {
            this.f23375h.add(new h());
            return;
        }
        if (d() || B() == 0) {
            this.f23370c.y();
        }
        if (d()) {
            return;
        }
        Q((int) (E() < 0.0f ? y() : w()));
        this.f23370c.l();
    }

    public void N(boolean z10) {
        this.f23385r = z10;
    }

    public boolean O(p173n2.d dVar) {
        if (this.f23369b == dVar) {
            return false;
        }
        this.f23387t = false;
        i();
        this.f23369b = dVar;
        g();
        this.f23370c.A(dVar);
        e0(this.f23370c.getAnimatedFraction());
        i0(this.f23371d);
        Iterator it = new ArrayList(this.f23375h).iterator();
        while (it.hasNext()) {
            o oVar = (o) it.next();
            if (oVar != null) {
                oVar.a(dVar);
            }
            it.remove();
        }
        this.f23375h.clear();
        dVar.v(this.f23383p);
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof ImageView)) {
            return true;
        }
        ImageView imageView = (ImageView) callback;
        imageView.setImageDrawable(null);
        imageView.setImageDrawable(this);
        return true;
    }

    public void P(p173n2.a aVar) {
        p225r2.a aVar2 = this.f23379l;
        if (aVar2 != null) {
            aVar2.c(aVar);
        }
    }

    public void Q(int i10) {
        if (this.f23369b == null) {
            this.f23375h.add(new c(i10));
        } else {
            this.f23370c.B(i10);
        }
    }

    public void R(boolean z10) {
        this.f23373f = z10;
    }

    public void S(p173n2.b bVar) {
        p225r2.b bVar2 = this.f23377j;
        if (bVar2 != null) {
            bVar2.d(bVar);
        }
    }

    public void T(String str) {
        this.f23378k = str;
    }

    public void U(int i10) {
        if (this.f23369b == null) {
            this.f23375h.add(new k(i10));
        } else {
            this.f23370c.C(i10 + 0.99f);
        }
    }

    public void V(String str) {
        p173n2.d dVar = this.f23369b;
        if (dVar == null) {
            this.f23375h.add(new n(str));
            return;
        }
        p238s2.h hVarL = dVar.l(str);
        if (hVarL != null) {
            U((int) (hVarL.f51330b + hVarL.f51331c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void W(float f10) {
        p173n2.d dVar = this.f23369b;
        if (dVar == null) {
            this.f23375h.add(new l(f10));
        } else {
            U((int) p329z2.g.k(dVar.p(), this.f23369b.f(), f10));
        }
    }

    public void X(int i10, int i11) {
        if (this.f23369b == null) {
            this.f23375h.add(new b(i10, i11));
        } else {
            this.f23370c.E(i10, i11 + 0.99f);
        }
    }

    public void Y(String str) {
        p173n2.d dVar = this.f23369b;
        if (dVar == null) {
            this.f23375h.add(new C0269a(str));
            return;
        }
        p238s2.h hVarL = dVar.l(str);
        if (hVarL != null) {
            int i10 = (int) hVarL.f51330b;
            X(i10, ((int) hVarL.f51331c) + i10);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    public void Z(int i10) {
        if (this.f23369b == null) {
            this.f23375h.add(new i(i10));
        } else {
            this.f23370c.F(i10);
        }
    }

    public void a0(String str) {
        p173n2.d dVar = this.f23369b;
        if (dVar == null) {
            this.f23375h.add(new m(str));
            return;
        }
        p238s2.h hVarL = dVar.l(str);
        if (hVarL != null) {
            Z((int) hVarL.f51330b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void b0(float f10) {
        p173n2.d dVar = this.f23369b;
        if (dVar == null) {
            this.f23375h.add(new j(f10));
        } else {
            Z((int) p329z2.g.k(dVar.p(), this.f23369b.f(), f10));
        }
    }

    public <T> void c(p238s2.e eVar, T t10, A2.c<T> cVar) {
        p277v2.b bVar = this.f23381n;
        if (bVar == null) {
            this.f23375h.add(new e(eVar, t10, cVar));
            return;
        }
        boolean zIsEmpty = true;
        if (eVar == p238s2.e.f51323c) {
            bVar.d(t10, cVar);
        } else if (eVar.d() != null) {
            eVar.d().d(t10, cVar);
        } else {
            List<p238s2.e> listL = L(eVar);
            for (int i10 = 0; i10 < listL.size(); i10++) {
                listL.get(i10).d().d(t10, cVar);
            }
            zIsEmpty = true ^ listL.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t10 == p173n2.j.f48783C) {
                e0(A());
            }
        }
    }

    public void c0(boolean z10) {
        if (this.f23384q == z10) {
            return;
        }
        this.f23384q = z10;
        p277v2.b bVar = this.f23381n;
        if (bVar != null) {
            bVar.F(z10);
        }
    }

    public void d0(boolean z10) {
        this.f23383p = z10;
        p173n2.d dVar = this.f23369b;
        if (dVar != null) {
            dVar.v(z10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f23387t = false;
        p173n2.c.a("Drawable#draw");
        if (this.f23374g) {
            try {
                j(canvas);
            } catch (Throwable th) {
                p329z2.d.b("Lottie crashed in draw!", th);
            }
        } else {
            j(canvas);
        }
        p173n2.c.b("Drawable#draw");
    }

    public void e0(float f10) {
        if (this.f23369b == null) {
            this.f23375h.add(new d(f10));
            return;
        }
        p173n2.c.a("Drawable#setProgress");
        this.f23370c.B(this.f23369b.h(f10));
        p173n2.c.b("Drawable#setProgress");
    }

    public void f0(int i10) {
        this.f23370c.setRepeatCount(i10);
    }

    public void g0(int i10) {
        this.f23370c.setRepeatMode(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f23382o;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        p173n2.d dVar = this.f23369b;
        if (dVar == null) {
            return -1;
        }
        return (int) (dVar.b().height() * D());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        p173n2.d dVar = this.f23369b;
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
        this.f23375h.clear();
        this.f23370c.cancel();
    }

    public void h0(boolean z10) {
        this.f23374g = z10;
    }

    public void i() {
        if (this.f23370c.isRunning()) {
            this.f23370c.cancel();
        }
        this.f23369b = null;
        this.f23381n = null;
        this.f23377j = null;
        this.f23370c.j();
        invalidateSelf();
    }

    public void i0(float f10) {
        this.f23371d = f10;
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
        if (this.f23387t) {
            return;
        }
        this.f23387t = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return H();
    }

    public void j0(float f10) {
        this.f23370c.G(f10);
    }

    void k0(Boolean bool) {
        this.f23372e = bool.booleanValue();
    }

    public void m(boolean z10) {
        if (this.f23380m == z10) {
            return;
        }
        this.f23380m = z10;
        if (this.f23369b != null) {
            g();
        }
    }

    public boolean m0() {
        return this.f23369b.c().r() > 0;
    }

    public boolean n() {
        return this.f23380m;
    }

    public void o() {
        this.f23375h.clear();
        this.f23370c.l();
    }

    public p173n2.d p() {
        return this.f23369b;
    }

    public int s() {
        return (int) this.f23370c.n();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f23382o = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        p329z2.d.c("Use addColorFilter instead.");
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
        p225r2.b bVarU = u();
        if (bVarU != null) {
            return bVarU.a(str);
        }
        p173n2.d dVar = this.f23369b;
        p173n2.f fVar = dVar == null ? null : dVar.j().get(str);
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
        return this.f23378k;
    }

    public float w() {
        return this.f23370c.p();
    }

    public float y() {
        return this.f23370c.q();
    }

    public p173n2.l z() {
        p173n2.d dVar = this.f23369b;
        if (dVar != null) {
            return dVar.n();
        }
        return null;
    }

    public void l0(p173n2.o oVar) {
    }
}
