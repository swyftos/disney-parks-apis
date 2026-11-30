package com.google.android.material.floatingactionbutton;

import aa0.g;
import aa0.h;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import pa0.i;
import pa0.n;
import pa0.q;
import t4.j;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
class e {
    static final TimeInterpolator C = aa0.a.c;
    private static final int D = z90.c.I;
    private static final int E = z90.c.S;
    private static final int F = z90.c.J;
    private static final int G = z90.c.Q;
    static final int[] H = {R.attr.state_pressed, R.attr.state_enabled};
    static final int[] I = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    static final int[] J = {R.attr.state_focused, R.attr.state_enabled};
    static final int[] K = {R.attr.state_hovered, R.attr.state_enabled};
    static final int[] L = {R.attr.state_enabled};
    static final int[] M = new int[0];
    private ViewTreeObserver.OnPreDrawListener B;
    n a;
    i b;
    Drawable c;
    com.google.android.material.floatingactionbutton.c d;
    Drawable e;
    boolean f;
    float h;
    float i;
    float j;
    int k;
    private StateListAnimator l;
    private Animator m;
    private h n;
    private h o;
    private int q;
    private ArrayList<Animator.AnimatorListener> s;
    private ArrayList<Animator.AnimatorListener> t;
    private ArrayList<InterfaceC0008e> u;
    final FloatingActionButton v;
    final oa0.b w;
    boolean g = true;
    private float p = 1.0f;
    private int r = 0;
    private final Rect x = new Rect();
    private final RectF y = new RectF();
    private final RectF z = new RectF();
    private final Matrix A = new Matrix();

    class a extends AnimatorListenerAdapter {
        private boolean a;
        final /* synthetic */ boolean b;
        final /* synthetic */ f c;

        a(boolean z, f fVar) {
            this.b = z;
            this.c = fVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e.this.r = 0;
            e.this.m = null;
            if (this.a) {
                return;
            }
            FloatingActionButton floatingActionButton = e.this.v;
            boolean z = this.b;
            floatingActionButton.b(z ? 8 : 4, z);
            f fVar = this.c;
            if (fVar != null) {
                fVar.b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            e.this.v.b(0, this.b);
            e.this.r = 1;
            e.this.m = animator;
            this.a = false;
        }
    }

    class b extends AnimatorListenerAdapter {
        final /* synthetic */ boolean a;
        final /* synthetic */ f b;

        b(boolean z, f fVar) {
            this.a = z;
            this.b = fVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e.this.r = 0;
            e.this.m = null;
            f fVar = this.b;
            if (fVar != null) {
                fVar.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            e.this.v.b(0, this.a);
            e.this.r = 2;
            e.this.m = animator;
        }
    }

    class c extends g {
        c() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            e.this.p = f;
            return super.evaluate(f, matrix, matrix2);
        }
    }

    static class d extends i {
        d(n nVar) {
            super(nVar);
        }

        public boolean isStateful() {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.e$e, reason: collision with other inner class name */
    interface InterfaceC0008e {
        void a();

        void b();
    }

    interface f {
        void a();

        void b();
    }

    e(FloatingActionButton floatingActionButton, oa0.b bVar) {
        this.v = floatingActionButton;
        this.w = bVar;
    }

    private boolean Z() {
        return this.v.isLaidOut() && !this.v.isInEditMode();
    }

    public static /* synthetic */ void a(e eVar, float f2, float f3, float f4, float f5, float f6, float f7, float f8, Matrix matrix, ValueAnimator valueAnimator) {
        eVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        eVar.v.setAlpha(aa0.a.b(f2, f3, 0.0f, 0.2f, fFloatValue));
        eVar.v.setScaleX(aa0.a.a(f4, f5, fFloatValue));
        eVar.v.setScaleY(aa0.a.a(f6, f5, fFloatValue));
        eVar.p = aa0.a.a(f7, f8, fFloatValue);
        eVar.h(aa0.a.a(f7, f8, fFloatValue), matrix);
        eVar.v.setImageMatrix(matrix);
    }

    private void e0(ObjectAnimator objectAnimator) {
    }

    private void h(float f2, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.v.getDrawable();
        if (drawable == null || this.q == 0) {
            return;
        }
        RectF rectF = this.y;
        RectF rectF2 = this.z;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i = this.q;
        rectF2.set(0.0f, 0.0f, i, i);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i2 = this.q;
        matrix.postScale(f2, f2, i2 / 2.0f, i2 / 2.0f);
    }

    private AnimatorSet i(h hVar, float f2, float f3, float f4) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.v, (Property<FloatingActionButton, Float>) View.ALPHA, f2);
        hVar.h("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.v, (Property<FloatingActionButton, Float>) View.SCALE_X, f3);
        hVar.h("scale").a(objectAnimatorOfFloat2);
        e0(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.v, (Property<FloatingActionButton, Float>) View.SCALE_Y, f3);
        hVar.h("scale").a(objectAnimatorOfFloat3);
        e0(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        h(f4, this.A);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.v, new aa0.f(), new c(), new Matrix(this.A));
        hVar.h("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        aa0.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    private AnimatorSet k(final float f2, final float f3, final float f4, int i, int i2) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float alpha = this.v.getAlpha();
        final float scaleX = this.v.getScaleX();
        final float scaleY = this.v.getScaleY();
        final float f5 = this.p;
        final Matrix matrix = new Matrix(this.A);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.floatingactionbutton.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                e.a(this.a, alpha, f2, scaleX, f3, scaleY, f5, f4, matrix, valueAnimator);
            }
        });
        arrayList.add(valueAnimatorOfFloat);
        aa0.b.a(animatorSet, arrayList);
        animatorSet.setDuration(ka0.h.f(this.v.getContext(), i, this.v.getContext().getResources().getInteger(z90.h.b)));
        animatorSet.setInterpolator(ka0.h.g(this.v.getContext(), i2, aa0.a.b));
        return animatorSet;
    }

    private StateListAnimator l(float f2, float f3, float f4) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(H, m(f2, f4));
        stateListAnimator.addState(I, m(f2, f3));
        stateListAnimator.addState(J, m(f2, f3));
        stateListAnimator.addState(K, m(f2, f3));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.v, "elevation", f2).setDuration(0L));
        arrayList.add(ObjectAnimator.ofFloat(this.v, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(C);
        stateListAnimator.addState(L, animatorSet);
        stateListAnimator.addState(M, m(0.0f, 0.0f));
        return stateListAnimator;
    }

    private Animator m(float f2, float f3) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.v, "elevation", f2).setDuration(0L)).with(ObjectAnimator.ofFloat(this.v, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f3).setDuration(100L));
        animatorSet.setInterpolator(C);
        return animatorSet;
    }

    void A(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        LayerDrawable layerDrawable;
        i iVarN = n();
        this.b = iVarN;
        iVarN.setTintList(colorStateList);
        if (mode != null) {
            this.b.setTintMode(mode);
        }
        this.b.W(this.v.getContext());
        if (i > 0) {
            this.d = j(i, colorStateList);
            layerDrawable = new LayerDrawable(new Drawable[]{(Drawable) j.j(this.d), (Drawable) j.j(this.b)});
        } else {
            this.d = null;
            layerDrawable = this.b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(na0.a.d(colorStateList2), layerDrawable, null);
        this.c = rippleDrawable;
        this.e = rippleDrawable;
    }

    boolean B() {
        if (this.v.getVisibility() == 0) {
            return this.r == 1;
        }
        return this.r != 2;
    }

    boolean C() {
        if (this.v.getVisibility() != 0) {
            return this.r == 2;
        }
        return this.r != 1;
    }

    void D() {
        i iVar = this.b;
        if (iVar != null) {
            pa0.j.f(this.v, iVar);
        }
    }

    void E() {
        c0();
    }

    void F() {
        ViewTreeObserver viewTreeObserver = this.v.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.B;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.B = null;
        }
    }

    void G(float f2, float f3, float f4) {
        if (this.v.getStateListAnimator() == this.l) {
            StateListAnimator stateListAnimatorL = l(f2, f3, f4);
            this.l = stateListAnimatorL;
            this.v.setStateListAnimator(stateListAnimatorL);
        }
        if (Y()) {
            c0();
        }
    }

    void H(Rect rect) {
        j.k(this.e, "Didn't initialize content background");
        if (!Y()) {
            this.w.b(this.e);
        } else {
            this.w.b(new InsetDrawable(this.e, rect.left, rect.top, rect.right, rect.bottom));
        }
    }

    void I() {
        ArrayList<InterfaceC0008e> arrayList = this.u;
        if (arrayList != null) {
            Iterator<InterfaceC0008e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    void J() {
        ArrayList<InterfaceC0008e> arrayList = this.u;
        if (arrayList != null) {
            Iterator<InterfaceC0008e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    void K(ColorStateList colorStateList) {
        i iVar = this.b;
        if (iVar != null) {
            iVar.setTintList(colorStateList);
        }
        com.google.android.material.floatingactionbutton.c cVar = this.d;
        if (cVar != null) {
            cVar.c(colorStateList);
        }
    }

    void L(PorterDuff.Mode mode) {
        i iVar = this.b;
        if (iVar != null) {
            iVar.setTintMode(mode);
        }
    }

    final void M(float f2) {
        if (this.h != f2) {
            this.h = f2;
            G(f2, this.i, this.j);
        }
    }

    void N(boolean z) {
        this.f = z;
    }

    final void O(h hVar) {
        this.o = hVar;
    }

    final void P(float f2) {
        if (this.i != f2) {
            this.i = f2;
            G(this.h, f2, this.j);
        }
    }

    final void Q(float f2) {
        this.p = f2;
        Matrix matrix = this.A;
        h(f2, matrix);
        this.v.setImageMatrix(matrix);
    }

    final void R(int i) {
        if (this.q != i) {
            this.q = i;
            b0();
        }
    }

    void S(int i) {
        this.k = i;
    }

    final void T(float f2) {
        if (this.j != f2) {
            this.j = f2;
            G(this.h, this.i, f2);
        }
    }

    void U(ColorStateList colorStateList) {
        Drawable drawable = this.c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(na0.a.d(colorStateList));
        } else if (drawable != null) {
            drawable.setTintList(na0.a.d(colorStateList));
        }
    }

    void V(boolean z) {
        this.g = z;
        c0();
    }

    final void W(n nVar) {
        this.a = nVar;
        i iVar = this.b;
        if (iVar != null) {
            iVar.setShapeAppearanceModel(nVar);
        }
        q qVar = this.c;
        if (qVar instanceof q) {
            qVar.setShapeAppearanceModel(nVar);
        }
        com.google.android.material.floatingactionbutton.c cVar = this.d;
        if (cVar != null) {
            cVar.f(nVar);
        }
    }

    final void X(h hVar) {
        this.n = hVar;
    }

    boolean Y() {
        return this.w.c() || z();
    }

    void a0(f fVar, boolean z) {
        if (C()) {
            return;
        }
        Animator animator = this.m;
        if (animator != null) {
            animator.cancel();
        }
        boolean z2 = this.n == null;
        if (!Z()) {
            this.v.b(0, z);
            this.v.setAlpha(1.0f);
            this.v.setScaleY(1.0f);
            this.v.setScaleX(1.0f);
            Q(1.0f);
            if (fVar != null) {
                fVar.a();
                return;
            }
            return;
        }
        if (this.v.getVisibility() != 0) {
            this.v.setAlpha(0.0f);
            this.v.setScaleY(z2 ? 0.4f : 0.0f);
            this.v.setScaleX(z2 ? 0.4f : 0.0f);
            Q(z2 ? 0.4f : 0.0f);
        }
        h hVar = this.n;
        AnimatorSet animatorSetI = hVar != null ? i(hVar, 1.0f, 1.0f, 1.0f) : k(1.0f, 1.0f, 1.0f, D, E);
        animatorSetI.addListener(new b(z, fVar));
        ArrayList<Animator.AnimatorListener> arrayList = this.s;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetI.addListener(it.next());
            }
        }
        animatorSetI.start();
    }

    final void b0() {
        Q(this.p);
    }

    final void c0() {
        Rect rect = this.x;
        t(rect);
        H(rect);
        this.w.a(rect.left, rect.top, rect.right, rect.bottom);
    }

    void d0(float f2) {
        i iVar = this.b;
        if (iVar != null) {
            iVar.h0(f2);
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

    void g(InterfaceC0008e interfaceC0008e) {
        if (this.u == null) {
            this.u = new ArrayList<>();
        }
        this.u.add(interfaceC0008e);
    }

    com.google.android.material.floatingactionbutton.c j(int i, ColorStateList colorStateList) {
        Context context = this.v.getContext();
        com.google.android.material.floatingactionbutton.c cVar = new com.google.android.material.floatingactionbutton.c((n) j.j(this.a));
        cVar.e(androidx.core.content.a.getColor(context, z90.d.e), androidx.core.content.a.getColor(context, z90.d.d), androidx.core.content.a.getColor(context, z90.d.b), androidx.core.content.a.getColor(context, z90.d.c));
        cVar.d(i);
        cVar.c(colorStateList);
        return cVar;
    }

    i n() {
        return new d((n) j.j(this.a));
    }

    final Drawable o() {
        return this.e;
    }

    float p() {
        return this.v.getElevation();
    }

    boolean q() {
        return this.f;
    }

    final h r() {
        return this.o;
    }

    float s() {
        return this.i;
    }

    void t(Rect rect) {
        if (this.w.c()) {
            int iX = x();
            float fP = this.g ? p() + this.j : 0.0f;
            int iMax = Math.max(iX, (int) Math.ceil(fP));
            int iMax2 = Math.max(iX, (int) Math.ceil(fP * 1.5f));
            rect.set(iMax, iMax2, iMax, iMax2);
            return;
        }
        if (!z()) {
            rect.set(0, 0, 0, 0);
        } else {
            int sizeDimension = (this.k - this.v.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    float u() {
        return this.j;
    }

    final n v() {
        return this.a;
    }

    final h w() {
        return this.n;
    }

    int x() {
        if (this.f) {
            return Math.max((this.k - this.v.getSizeDimension()) / 2, 0);
        }
        return 0;
    }

    void y(f fVar, boolean z) {
        e eVar;
        AnimatorSet animatorSetK;
        if (B()) {
            return;
        }
        Animator animator = this.m;
        if (animator != null) {
            animator.cancel();
        }
        if (!Z()) {
            this.v.b(z ? 8 : 4, z);
            if (fVar != null) {
                fVar.b();
                return;
            }
            return;
        }
        h hVar = this.o;
        if (hVar != null) {
            animatorSetK = i(hVar, 0.0f, 0.0f, 0.0f);
            eVar = this;
        } else {
            eVar = this;
            animatorSetK = eVar.k(0.0f, 0.4f, 0.4f, F, G);
        }
        animatorSetK.addListener(eVar.new a(z, fVar));
        ArrayList<Animator.AnimatorListener> arrayList = eVar.t;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetK.addListener(it.next());
            }
        }
        animatorSetK.start();
    }

    final boolean z() {
        return this.f && this.v.getSizeDimension() < this.k;
    }
}
