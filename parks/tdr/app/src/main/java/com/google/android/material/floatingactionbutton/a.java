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
import n0.Q;
import p043p5.n;

/* JADX INFO: compiled from: FloatingActionButtonImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class a {
    static final TimeInterpolator C = Y4.a.c;
    static final int[] D = {R.attr.state_pressed, R.attr.state_enabled};
    static final int[] E = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    static final int[] F = {R.attr.state_focused, R.attr.state_enabled};
    static final int[] G = {R.attr.state_hovered, R.attr.state_enabled};
    static final int[] H = {R.attr.state_enabled};
    static final int[] I = new int[0];
    private ViewTreeObserver.OnPreDrawListener B;
    p043p5.k a;
    p043p5.g b;
    Drawable c;
    Drawable d;
    boolean e;
    float g;
    float h;
    float i;
    int j;
    private final com.google.android.material.internal.i k;
    private Animator l;
    private Y4.h m;
    private Y4.h n;
    private float o;
    private int q;
    private ArrayList<Animator.AnimatorListener> s;
    private ArrayList<Animator.AnimatorListener> t;
    private ArrayList<i> u;
    final FloatingActionButton v;
    final p040o5.b w;
    boolean f = true;
    private float p = 1.0f;
    private int r = 0;
    private final Rect x = new Rect();
    private final RectF y = new RectF();
    private final RectF z = new RectF();
    private final Matrix A = new Matrix();

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class C0064a extends AnimatorListenerAdapter {
        private boolean a;
        final /* synthetic */ boolean b;
        final /* synthetic */ j c;

        C0064a(boolean z, j jVar) {
            this.b = z;
            this.c = jVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.r = 0;
            a.this.l = null;
            if (this.a) {
                return;
            }
            FloatingActionButton floatingActionButton = a.this.v;
            boolean z = this.b;
            floatingActionButton.b(z ? 8 : 4, z);
            j jVar = this.c;
            if (jVar != null) {
                jVar.b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.v.b(0, this.b);
            a.this.r = 1;
            a.this.l = animator;
            this.a = false;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class b extends AnimatorListenerAdapter {
        final /* synthetic */ boolean a;
        final /* synthetic */ j b;

        b(boolean z, j jVar) {
            this.a = z;
            this.b = jVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.r = 0;
            a.this.l = null;
            j jVar = this.b;
            if (jVar != null) {
                jVar.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.v.b(0, this.a);
            a.this.r = 2;
            a.this.l = animator;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class c extends Y4.g {
        c() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            a.this.p = f;
            return super.evaluate(f, matrix, matrix2);
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    class d implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ float a;
        final /* synthetic */ float b;
        final /* synthetic */ float c;
        final /* synthetic */ float d;
        final /* synthetic */ float e;
        final /* synthetic */ float f;
        final /* synthetic */ float g;
        final /* synthetic */ Matrix h;

        d(float f, float f2, float f3, float f4, float f9, float f10, float f11, Matrix matrix) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f9;
            this.f = f10;
            this.g = f11;
            this.h = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            a.this.v.setAlpha(Y4.a.b(this.a, this.b, 0.0f, 0.2f, fFloatValue));
            a.this.v.setScaleX(Y4.a.a(this.c, this.d, fFloatValue));
            a.this.v.setScaleY(Y4.a.a(this.e, this.d, fFloatValue));
            a.this.p = Y4.a.a(this.f, this.g, fFloatValue);
            a.this.h(Y4.a.a(this.f, this.g, fFloatValue), this.h);
            a.this.v.setImageMatrix(this.h);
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
            return aVar.g + aVar.h;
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
            return aVar.g + aVar.i;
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
            return a.this.g;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    private abstract class l extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        private boolean a;
        private float b;
        private float c;

        private l() {
        }

        protected abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.d0((int) this.c);
            this.a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.a) {
                p043p5.g gVar = a.this.b;
                this.b = gVar == null ? 0.0f : gVar.w();
                this.c = a();
                this.a = true;
            }
            a aVar = a.this;
            float f = this.b;
            aVar.d0((int) (f + ((this.c - f) * valueAnimator.getAnimatedFraction())));
        }

        /* synthetic */ l(a aVar, C0064a c0064a) {
            this();
        }
    }

    a(FloatingActionButton floatingActionButton, p040o5.b bVar) {
        this.v = floatingActionButton;
        this.w = bVar;
        com.google.android.material.internal.i iVar = new com.google.android.material.internal.i();
        this.k = iVar;
        iVar.a(D, k(new h()));
        iVar.a(E, k(new g()));
        iVar.a(F, k(new g()));
        iVar.a(G, k(new g()));
        iVar.a(H, k(new k()));
        iVar.a(I, k(new f()));
        this.o = floatingActionButton.getRotation();
    }

    private boolean X() {
        return Q.P(this.v) && !this.v.isInEditMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(float f2, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.v.getDrawable();
        if (drawable == null || this.q == 0) {
            return;
        }
        RectF rectF = this.y;
        RectF rectF2 = this.z;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i2 = this.q;
        rectF2.set(0.0f, 0.0f, i2, i2);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i3 = this.q;
        matrix.postScale(f2, f2, i3 / 2.0f, i3 / 2.0f);
    }

    private AnimatorSet i(Y4.h hVar, float f2, float f3, float f4) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.v, (Property<FloatingActionButton, Float>) View.ALPHA, f2);
        hVar.e("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.v, (Property<FloatingActionButton, Float>) View.SCALE_X, f3);
        hVar.e("scale").a(objectAnimatorOfFloat2);
        e0(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.v, (Property<FloatingActionButton, Float>) View.SCALE_Y, f3);
        hVar.e("scale").a(objectAnimatorOfFloat3);
        e0(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        h(f4, this.A);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.v, new Y4.f(), new c(), new Matrix(this.A));
        hVar.e("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        Y4.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    private AnimatorSet j(float f2, float f3, float f4) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new d(this.v.getAlpha(), f2, this.v.getScaleX(), f3, this.v.getScaleY(), this.p, f4, new Matrix(this.A)));
        arrayList.add(valueAnimatorOfFloat);
        Y4.b.a(animatorSet, arrayList);
        animatorSet.setDuration(p028k5.a.d(this.v.getContext(), R$attr.motionDurationLong1, this.v.getContext().getResources().getInteger(R$integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(p028k5.a.e(this.v.getContext(), R$attr.motionEasingStandard, Y4.a.b));
        return animatorSet;
    }

    private ValueAnimator k(l lVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(C);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(lVar);
        valueAnimator.addUpdateListener(lVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    private ViewTreeObserver.OnPreDrawListener q() {
        if (this.B == null) {
            this.B = new e();
        }
        return this.B;
    }

    void A() {
        throw null;
    }

    void B() {
        ViewTreeObserver viewTreeObserver = this.v.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.B;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.B = null;
        }
    }

    void C(int[] iArr) {
        throw null;
    }

    void D(float f2, float f3, float f4) {
        throw null;
    }

    void E(Rect rect) {
        m0.h.h(this.d, "Didn't initialize content background");
        if (!W()) {
            this.w.b(this.d);
        } else {
            this.w.b(new InsetDrawable(this.d, rect.left, rect.top, rect.right, rect.bottom));
        }
    }

    void F() {
        float rotation = this.v.getRotation();
        if (this.o != rotation) {
            this.o = rotation;
            a0();
        }
    }

    void G() {
        ArrayList<i> arrayList = this.u;
        if (arrayList != null) {
            Iterator<i> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    void H() {
        ArrayList<i> arrayList = this.u;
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
        p043p5.g gVar = this.b;
        if (gVar != null) {
            gVar.setTintList(colorStateList);
        }
    }

    void K(PorterDuff.Mode mode) {
        p043p5.g gVar = this.b;
        if (gVar != null) {
            gVar.setTintMode(mode);
        }
    }

    final void L(float f2) {
        if (this.g != f2) {
            this.g = f2;
            D(f2, this.h, this.i);
        }
    }

    void M(boolean z) {
        this.e = z;
    }

    final void N(Y4.h hVar) {
        this.n = hVar;
    }

    final void O(float f2) {
        if (this.h != f2) {
            this.h = f2;
            D(this.g, f2, this.i);
        }
    }

    final void P(float f2) {
        this.p = f2;
        Matrix matrix = this.A;
        h(f2, matrix);
        this.v.setImageMatrix(matrix);
    }

    final void Q(int i2) {
        if (this.q != i2) {
            this.q = i2;
            b0();
        }
    }

    final void R(float f2) {
        if (this.i != f2) {
            this.i = f2;
            D(this.g, this.h, f2);
        }
    }

    void S(ColorStateList colorStateList) {
        Drawable drawable = this.c;
        if (drawable != null) {
            d0.a.i(drawable, p037n5.b.d(colorStateList));
        }
    }

    void T(boolean z) {
        this.f = z;
        c0();
    }

    final void U(p043p5.k kVar) {
        this.a = kVar;
        p043p5.g gVar = this.b;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
        Object obj = this.c;
        if (obj instanceof n) {
            ((n) obj).setShapeAppearanceModel(kVar);
        }
    }

    final void V(Y4.h hVar) {
        this.m = hVar;
    }

    boolean W() {
        throw null;
    }

    final boolean Y() {
        return !this.e || this.v.getSizeDimension() >= this.j;
    }

    void Z(j jVar, boolean z) {
        if (x()) {
            return;
        }
        Animator animator = this.l;
        if (animator != null) {
            animator.cancel();
        }
        boolean z2 = this.m == null;
        if (!X()) {
            this.v.b(0, z);
            this.v.setAlpha(1.0f);
            this.v.setScaleY(1.0f);
            this.v.setScaleX(1.0f);
            P(1.0f);
            if (jVar != null) {
                jVar.a();
                return;
            }
            return;
        }
        if (this.v.getVisibility() != 0) {
            this.v.setAlpha(0.0f);
            this.v.setScaleY(z2 ? 0.4f : 0.0f);
            this.v.setScaleX(z2 ? 0.4f : 0.0f);
            P(z2 ? 0.4f : 0.0f);
        }
        Y4.h hVar = this.m;
        AnimatorSet animatorSetI = hVar != null ? i(hVar, 1.0f, 1.0f, 1.0f) : j(1.0f, 1.0f, 1.0f);
        animatorSetI.addListener(new b(z, jVar));
        ArrayList<Animator.AnimatorListener> arrayList = this.s;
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
        P(this.p);
    }

    final void c0() {
        Rect rect = this.x;
        r(rect);
        E(rect);
        this.w.a(rect.left, rect.top, rect.right, rect.bottom);
    }

    void d0(float f2) {
        p043p5.g gVar = this.b;
        if (gVar != null) {
            gVar.Y(f2);
        }
    }

    public void e(Animator.AnimatorListener animatorListener) {
        if (this.t == null) {
            this.t = new ArrayList<>();
        }
        this.t.add(animatorListener);
    }

    void f(Animator.AnimatorListener animatorListener) {
        if (this.s == null) {
            this.s = new ArrayList<>();
        }
        this.s.add(animatorListener);
    }

    void g(i iVar) {
        if (this.u == null) {
            this.u = new ArrayList<>();
        }
        this.u.add(iVar);
    }

    final Drawable l() {
        return this.d;
    }

    float m() {
        throw null;
    }

    boolean n() {
        return this.e;
    }

    final Y4.h o() {
        return this.n;
    }

    float p() {
        return this.h;
    }

    void r(Rect rect) {
        int sizeDimension = this.e ? (this.j - this.v.getSizeDimension()) / 2 : 0;
        float fM = this.f ? m() + this.i : 0.0f;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(fM));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(fM * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    float s() {
        return this.i;
    }

    final p043p5.k t() {
        return this.a;
    }

    final Y4.h u() {
        return this.m;
    }

    void v(j jVar, boolean z) {
        if (w()) {
            return;
        }
        Animator animator = this.l;
        if (animator != null) {
            animator.cancel();
        }
        if (!X()) {
            this.v.b(z ? 8 : 4, z);
            if (jVar != null) {
                jVar.b();
                return;
            }
            return;
        }
        Y4.h hVar = this.n;
        AnimatorSet animatorSetI = hVar != null ? i(hVar, 0.0f, 0.0f, 0.0f) : j(0.0f, 0.4f, 0.4f);
        animatorSetI.addListener(new C0064a(z, jVar));
        ArrayList<Animator.AnimatorListener> arrayList = this.t;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetI.addListener(it.next());
            }
        }
        animatorSetI.start();
    }

    boolean w() {
        if (this.v.getVisibility() == 0) {
            return this.r == 1;
        }
        return this.r != 2;
    }

    boolean x() {
        if (this.v.getVisibility() != 0) {
            return this.r == 2;
        }
        return this.r != 1;
    }

    void y() {
        throw null;
    }

    void z() {
        p043p5.g gVar = this.b;
        if (gVar != null) {
            p043p5.h.f(this.v, gVar);
        }
        if (I()) {
            this.v.getViewTreeObserver().addOnPreDrawListener(q());
        }
    }

    private void e0(ObjectAnimator objectAnimator) {
    }
}
