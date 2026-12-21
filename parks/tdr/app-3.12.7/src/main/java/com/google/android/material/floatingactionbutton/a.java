package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.R$attr;
import com.google.android.material.R$integer;
import java.util.ArrayList;
import java.util.Iterator;
import p159m0.Q;
import p189o5.n;

/* JADX INFO: compiled from: FloatingActionButtonImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class a {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    static final TimeInterpolator f31060C = X4.a.f13143c;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    static final int[] f31061D = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    static final int[] f31062E = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    static final int[] f31063F = {R.attr.state_focused, R.attr.state_enabled};

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    static final int[] f31064G = {R.attr.state_hovered, R.attr.state_enabled};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    static final int[] f31065H = {R.attr.state_enabled};

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    static final int[] f31066I = new int[0];

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private ViewTreeObserver.OnPreDrawListener f31068B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    p189o5.k f31069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    p189o5.g f31070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Drawable f31071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Drawable f31072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f31073e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f31075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f31076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f31077i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f31078j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.material.internal.i f31079k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Animator f31080l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private X4.h f31081m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private X4.h f31082n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f31083o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f31085q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ArrayList<Animator.AnimatorListener> f31087s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList<Animator.AnimatorListener> f31088t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ArrayList<i> f31089u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final FloatingActionButton f31090v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final p176n5.b f31091w;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f31074f = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f31084p = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f31086r = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Rect f31092x = new Rect();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final RectF f31093y = new RectF();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final RectF f31094z = new RectF();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Matrix f31067A = new Matrix();

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class C0298a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f31095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f31096b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j f31097c;

        C0298a(boolean z10, j jVar) {
            this.f31096b = z10;
            this.f31097c = jVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f31095a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.f31086r = 0;
            a.this.f31080l = null;
            if (this.f31095a) {
                return;
            }
            FloatingActionButton floatingActionButton = a.this.f31090v;
            boolean z10 = this.f31096b;
            floatingActionButton.b(z10 ? 8 : 4, z10);
            j jVar = this.f31097c;
            if (jVar != null) {
                jVar.b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.f31090v.b(0, this.f31096b);
            a.this.f31086r = 1;
            a.this.f31080l = animator;
            this.f31095a = false;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f31099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j f31100b;

        b(boolean z10, j jVar) {
            this.f31099a = z10;
            this.f31100b = jVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.f31086r = 0;
            a.this.f31080l = null;
            j jVar = this.f31100b;
            if (jVar != null) {
                jVar.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.f31090v.b(0, this.f31099a);
            a.this.f31086r = 2;
            a.this.f31080l = animator;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class c extends X4.g {
        c() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f10, Matrix matrix, Matrix matrix2) {
            a.this.f31084p = f10;
            return super.evaluate(f10, matrix, matrix2);
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class d implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f31103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f31104b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f31105c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f31106d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f31107e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f31108f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ float f31109g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Matrix f31110h;

        d(float f10, float f11, float f12, float f13, float f14, float f15, float f16, Matrix matrix) {
            this.f31103a = f10;
            this.f31104b = f11;
            this.f31105c = f12;
            this.f31106d = f13;
            this.f31107e = f14;
            this.f31108f = f15;
            this.f31109g = f16;
            this.f31110h = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            a.this.f31090v.setAlpha(X4.a.b(this.f31103a, this.f31104b, 0.0f, 0.2f, fFloatValue));
            a.this.f31090v.setScaleX(X4.a.a(this.f31105c, this.f31106d, fFloatValue));
            a.this.f31090v.setScaleY(X4.a.a(this.f31107e, this.f31106d, fFloatValue));
            a.this.f31084p = X4.a.a(this.f31108f, this.f31109g, fFloatValue);
            a.this.h(X4.a.a(this.f31108f, this.f31109g, fFloatValue), this.f31110h);
            a.this.f31090v.setImageMatrix(this.f31110h);
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class e implements ViewTreeObserver.OnPreDrawListener {
        e() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a.this.F();
            return true;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    private class f extends l {
        f() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.l
        protected float a() {
            return 0.0f;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    private class g extends l {
        g() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.l
        protected float a() {
            a aVar = a.this;
            return aVar.f31075g + aVar.f31076h;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    private class h extends l {
        h() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.l
        protected float a() {
            a aVar = a.this;
            return aVar.f31075g + aVar.f31077i;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    interface i {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    interface j {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    private class k extends l {
        k() {
            super(a.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.a.l
        protected float a() {
            return a.this.f31075g;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    private abstract class l extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f31117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f31118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f31119c;

        private l() {
        }

        protected abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.d0((int) this.f31119c);
            this.f31117a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f31117a) {
                p189o5.g gVar = a.this.f31070b;
                this.f31118b = gVar == null ? 0.0f : gVar.w();
                this.f31119c = a();
                this.f31117a = true;
            }
            a aVar = a.this;
            float f10 = this.f31118b;
            aVar.d0((int) (f10 + ((this.f31119c - f10) * valueAnimator.getAnimatedFraction())));
        }

        /* synthetic */ l(a aVar, C0298a c0298a) {
            this();
        }
    }

    a(FloatingActionButton floatingActionButton, p176n5.b bVar) {
        this.f31090v = floatingActionButton;
        this.f31091w = bVar;
        com.google.android.material.internal.i iVar = new com.google.android.material.internal.i();
        this.f31079k = iVar;
        iVar.a(f31061D, k(new h()));
        iVar.a(f31062E, k(new g()));
        iVar.a(f31063F, k(new g()));
        iVar.a(f31064G, k(new g()));
        iVar.a(f31065H, k(new k()));
        iVar.a(f31066I, k(new f()));
        this.f31083o = floatingActionButton.getRotation();
    }

    private boolean X() {
        return Q.P(this.f31090v) && !this.f31090v.isInEditMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(float f10, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f31090v.getDrawable();
        if (drawable == null || this.f31085q == 0) {
            return;
        }
        RectF rectF = this.f31093y;
        RectF rectF2 = this.f31094z;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i10 = this.f31085q;
        rectF2.set(0.0f, 0.0f, i10, i10);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i11 = this.f31085q;
        matrix.postScale(f10, f10, i11 / 2.0f, i11 / 2.0f);
    }

    private AnimatorSet i(X4.h hVar, float f10, float f11, float f12) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f31090v, (Property<FloatingActionButton, Float>) View.ALPHA, f10);
        hVar.e("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f31090v, (Property<FloatingActionButton, Float>) View.SCALE_X, f11);
        hVar.e("scale").a(objectAnimatorOfFloat2);
        e0(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f31090v, (Property<FloatingActionButton, Float>) View.SCALE_Y, f11);
        hVar.e("scale").a(objectAnimatorOfFloat3);
        e0(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        h(f12, this.f31067A);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.f31090v, new X4.f(), new c(), new Matrix(this.f31067A));
        hVar.e("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        X4.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    private AnimatorSet j(float f10, float f11, float f12) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new d(this.f31090v.getAlpha(), f10, this.f31090v.getScaleX(), f11, this.f31090v.getScaleY(), this.f31084p, f12, new Matrix(this.f31067A)));
        arrayList.add(valueAnimatorOfFloat);
        X4.b.a(animatorSet, arrayList);
        animatorSet.setDuration(p124j5.a.d(this.f31090v.getContext(), R$attr.motionDurationLong1, this.f31090v.getContext().getResources().getInteger(R$integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(p124j5.a.e(this.f31090v.getContext(), R$attr.motionEasingStandard, X4.a.f13142b));
        return animatorSet;
    }

    private ValueAnimator k(l lVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f31060C);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(lVar);
        valueAnimator.addUpdateListener(lVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    private ViewTreeObserver.OnPreDrawListener q() {
        if (this.f31068B == null) {
            this.f31068B = new e();
        }
        return this.f31068B;
    }

    void A() {
        throw null;
    }

    void B() {
        ViewTreeObserver viewTreeObserver = this.f31090v.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.f31068B;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.f31068B = null;
        }
    }

    void C(int[] iArr) {
        throw null;
    }

    void D(float f10, float f11, float f12) {
        throw null;
    }

    void E(Rect rect) {
        p146l0.h.h(this.f31072d, "Didn't initialize content background");
        if (!W()) {
            this.f31091w.b(this.f31072d);
        } else {
            this.f31091w.b(new InsetDrawable(this.f31072d, rect.left, rect.top, rect.right, rect.bottom));
        }
    }

    void F() {
        float rotation = this.f31090v.getRotation();
        if (this.f31083o != rotation) {
            this.f31083o = rotation;
            a0();
        }
    }

    void G() {
        ArrayList<i> arrayList = this.f31089u;
        if (arrayList != null) {
            Iterator<i> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    void H() {
        ArrayList<i> arrayList = this.f31089u;
        if (arrayList != null) {
            Iterator<i> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    boolean I() {
        throw null;
    }

    void J(ColorStateList colorStateList) {
        p189o5.g gVar = this.f31070b;
        if (gVar != null) {
            gVar.setTintList(colorStateList);
        }
    }

    void K(PorterDuff.Mode mode) {
        p189o5.g gVar = this.f31070b;
        if (gVar != null) {
            gVar.setTintMode(mode);
        }
    }

    final void L(float f10) {
        if (this.f31075g != f10) {
            this.f31075g = f10;
            D(f10, this.f31076h, this.f31077i);
        }
    }

    void M(boolean z10) {
        this.f31073e = z10;
    }

    final void N(X4.h hVar) {
        this.f31082n = hVar;
    }

    final void O(float f10) {
        if (this.f31076h != f10) {
            this.f31076h = f10;
            D(this.f31075g, f10, this.f31077i);
        }
    }

    final void P(float f10) {
        this.f31084p = f10;
        Matrix matrix = this.f31067A;
        h(f10, matrix);
        this.f31090v.setImageMatrix(matrix);
    }

    final void Q(int i10) {
        if (this.f31085q != i10) {
            this.f31085q = i10;
            b0();
        }
    }

    final void R(float f10) {
        if (this.f31077i != f10) {
            this.f31077i = f10;
            D(this.f31075g, this.f31076h, f10);
        }
    }

    void S(ColorStateList colorStateList) {
        Drawable drawable = this.f31071c;
        if (drawable != null) {
            p028c0.a.i(drawable, p164m5.b.d(colorStateList));
        }
    }

    void T(boolean z10) {
        this.f31074f = z10;
        c0();
    }

    final void U(p189o5.k kVar) {
        this.f31069a = kVar;
        p189o5.g gVar = this.f31070b;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
        Object obj = this.f31071c;
        if (obj instanceof n) {
            ((n) obj).setShapeAppearanceModel(kVar);
        }
    }

    final void V(X4.h hVar) {
        this.f31081m = hVar;
    }

    boolean W() {
        throw null;
    }

    final boolean Y() {
        return !this.f31073e || this.f31090v.getSizeDimension() >= this.f31078j;
    }

    void Z(j jVar, boolean z10) {
        if (x()) {
            return;
        }
        Animator animator = this.f31080l;
        if (animator != null) {
            animator.cancel();
        }
        boolean z11 = this.f31081m == null;
        if (!X()) {
            this.f31090v.b(0, z10);
            this.f31090v.setAlpha(1.0f);
            this.f31090v.setScaleY(1.0f);
            this.f31090v.setScaleX(1.0f);
            P(1.0f);
            if (jVar != null) {
                jVar.a();
                return;
            }
            return;
        }
        if (this.f31090v.getVisibility() != 0) {
            this.f31090v.setAlpha(0.0f);
            this.f31090v.setScaleY(z11 ? 0.4f : 0.0f);
            this.f31090v.setScaleX(z11 ? 0.4f : 0.0f);
            P(z11 ? 0.4f : 0.0f);
        }
        X4.h hVar = this.f31081m;
        AnimatorSet animatorSetI = hVar != null ? i(hVar, 1.0f, 1.0f, 1.0f) : j(1.0f, 1.0f, 1.0f);
        animatorSetI.addListener(new b(z10, jVar));
        ArrayList<Animator.AnimatorListener> arrayList = this.f31087s;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetI.addListener(it.next());
            }
        }
        animatorSetI.start();
    }

    void a0() {
        throw null;
    }

    final void b0() {
        P(this.f31084p);
    }

    final void c0() {
        Rect rect = this.f31092x;
        r(rect);
        E(rect);
        this.f31091w.a(rect.left, rect.top, rect.right, rect.bottom);
    }

    void d0(float f10) {
        p189o5.g gVar = this.f31070b;
        if (gVar != null) {
            gVar.Y(f10);
        }
    }

    public void e(Animator.AnimatorListener animatorListener) {
        if (this.f31088t == null) {
            this.f31088t = new ArrayList<>();
        }
        this.f31088t.add(animatorListener);
    }

    void f(Animator.AnimatorListener animatorListener) {
        if (this.f31087s == null) {
            this.f31087s = new ArrayList<>();
        }
        this.f31087s.add(animatorListener);
    }

    void g(i iVar) {
        if (this.f31089u == null) {
            this.f31089u = new ArrayList<>();
        }
        this.f31089u.add(iVar);
    }

    final Drawable l() {
        return this.f31072d;
    }

    float m() {
        throw null;
    }

    boolean n() {
        return this.f31073e;
    }

    final X4.h o() {
        return this.f31082n;
    }

    float p() {
        return this.f31076h;
    }

    void r(Rect rect) {
        int sizeDimension = this.f31073e ? (this.f31078j - this.f31090v.getSizeDimension()) / 2 : 0;
        float fM = this.f31074f ? m() + this.f31077i : 0.0f;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(fM));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(fM * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    float s() {
        return this.f31077i;
    }

    final p189o5.k t() {
        return this.f31069a;
    }

    final X4.h u() {
        return this.f31081m;
    }

    void v(j jVar, boolean z10) {
        if (w()) {
            return;
        }
        Animator animator = this.f31080l;
        if (animator != null) {
            animator.cancel();
        }
        if (!X()) {
            this.f31090v.b(z10 ? 8 : 4, z10);
            if (jVar != null) {
                jVar.b();
                return;
            }
            return;
        }
        X4.h hVar = this.f31082n;
        AnimatorSet animatorSetI = hVar != null ? i(hVar, 0.0f, 0.0f, 0.0f) : j(0.0f, 0.4f, 0.4f);
        animatorSetI.addListener(new C0298a(z10, jVar));
        ArrayList<Animator.AnimatorListener> arrayList = this.f31088t;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetI.addListener(it.next());
            }
        }
        animatorSetI.start();
    }

    boolean w() {
        if (this.f31090v.getVisibility() == 0) {
            return this.f31086r == 1;
        }
        return this.f31086r != 2;
    }

    boolean x() {
        if (this.f31090v.getVisibility() != 0) {
            return this.f31086r == 2;
        }
        return this.f31086r != 1;
    }

    void y() {
        throw null;
    }

    void z() {
        p189o5.g gVar = this.f31070b;
        if (gVar != null) {
            p189o5.h.f(this.f31090v, gVar);
        }
        if (I()) {
            this.f31090v.getViewTreeObserver().addOnPreDrawListener(q());
        }
    }

    private void e0(ObjectAnimator objectAnimator) {
    }
}
