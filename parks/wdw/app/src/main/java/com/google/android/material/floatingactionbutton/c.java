package com.google.android.material.floatingactionbutton;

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
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import gb0.i;
import gb0.n;
import gb0.q;
import java.util.ArrayList;
import java.util.Iterator;
import ra0.g;
import ra0.h;
import x4.j;

/* JADX INFO: loaded from: classes30.dex */
class c {
    static final TimeInterpolator C = ra0.a.c;
    private static final int D = qa0.c.motionDurationLong2;
    private static final int E = qa0.c.motionEasingEmphasizedInterpolator;
    private static final int F = qa0.c.motionDurationMedium1;
    private static final int G = qa0.c.motionEasingEmphasizedAccelerateInterpolator;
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
    com.google.android.material.floatingactionbutton.a d;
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
    private ArrayList<e> u;
    final FloatingActionButton v;
    final fb0.b w;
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
            c.this.r = 0;
            c.this.m = null;
            if (this.a) {
                return;
            }
            FloatingActionButton floatingActionButton = c.this.v;
            boolean z = this.b;
            floatingActionButton.a(z ? 8 : 4, z);
            f fVar = this.c;
            if (fVar != null) {
                fVar.b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.v.a(0, this.b);
            c.this.r = 1;
            c.this.m = animator;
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
            c.this.r = 0;
            c.this.m = null;
            f fVar = this.b;
            if (fVar != null) {
                fVar.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.v.a(0, this.a);
            c.this.r = 2;
            c.this.m = animator;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.c$c, reason: collision with other inner class name */
    class C0027c extends g {
        C0027c() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            c.this.p = f;
            return super.evaluate(f, matrix, matrix2);
        }
    }

    static class d extends i {
        d(n nVar) {
            super(nVar);
        }

        @Override // gb0.i, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    interface e {
        void a();

        void b();
    }

    interface f {
        void a();

        void b();
    }

    c(FloatingActionButton floatingActionButton, fb0.b bVar) {
        this.v = floatingActionButton;
        this.w = bVar;
    }

    private boolean Z() {
        return this.v.isLaidOut() && !this.v.isInEditMode();
    }

    public static /* synthetic */ void a(c cVar, float f2, float f3, float f4, float f5, float f6, float f7, float f8, Matrix matrix, ValueAnimator valueAnimator) {
        cVar.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        cVar.v.setAlpha(ra0.a.b(f2, f3, BitmapDescriptorFactory.HUE_RED, 0.2f, fFloatValue));
        cVar.v.setScaleX(ra0.a.a(f4, f5, fFloatValue));
        cVar.v.setScaleY(ra0.a.a(f6, f5, fFloatValue));
        cVar.p = ra0.a.a(f7, f8, fFloatValue);
        cVar.h(ra0.a.a(f7, f8, fFloatValue), matrix);
        cVar.v.setImageMatrix(matrix);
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
        rectF.set(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i = this.q;
        rectF2.set(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, i, i);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i2 = this.q;
        matrix.postScale(f2, f2, i2 / 2.0f, i2 / 2.0f);
    }

    private AnimatorSet i(h hVar, float f2, float f3, float f4) {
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
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.v, new ra0.f(), new C0027c(), new Matrix(this.A));
        hVar.e("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        ra0.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    private AnimatorSet k(final float f2, final float f3, final float f4, int i, int i2) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(BitmapDescriptorFactory.HUE_RED, 1.0f);
        final float alpha = this.v.getAlpha();
        final float scaleX = this.v.getScaleX();
        final float scaleY = this.v.getScaleY();
        final float f5 = this.p;
        final Matrix matrix = new Matrix(this.A);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.floatingactionbutton.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                c.a(this.a, alpha, f2, scaleX, f3, scaleY, f5, f4, matrix, valueAnimator);
            }
        });
        arrayList.add(valueAnimatorOfFloat);
        ra0.b.a(animatorSet, arrayList);
        animatorSet.setDuration(bb0.h.f(this.v.getContext(), i, this.v.getContext().getResources().getInteger(qa0.h.material_motion_duration_long_1)));
        animatorSet.setInterpolator(bb0.h.g(this.v.getContext(), i2, ra0.a.b));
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
        arrayList.add(ObjectAnimator.ofFloat(this.v, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, BitmapDescriptorFactory.HUE_RED).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(C);
        stateListAnimator.addState(L, animatorSet);
        stateListAnimator.addState(M, m(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED));
        return stateListAnimator;
    }

    private Animator m(float f2, float f3) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.v, "elevation", f2).setDuration(0L)).with(ObjectAnimator.ofFloat(this.v, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f3).setDuration(100L));
        animatorSet.setInterpolator(C);
        return animatorSet;
    }

    void A(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable layerDrawable;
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
        RippleDrawable rippleDrawable = new RippleDrawable(eb0.a.d(colorStateList2), layerDrawable, null);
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
            gb0.j.f(this.v, iVar);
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
        ArrayList<e> arrayList = this.u;
        if (arrayList != null) {
            Iterator<e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    void J() {
        ArrayList<e> arrayList = this.u;
        if (arrayList != null) {
            Iterator<e> it = arrayList.iterator();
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
        com.google.android.material.floatingactionbutton.a aVar = this.d;
        if (aVar != null) {
            aVar.c(colorStateList);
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
            ((RippleDrawable) drawable).setColor(eb0.a.d(colorStateList));
        } else if (drawable != null) {
            drawable.setTintList(eb0.a.d(colorStateList));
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
        Object obj = this.c;
        if (obj instanceof q) {
            ((q) obj).setShapeAppearanceModel(nVar);
        }
        com.google.android.material.floatingactionbutton.a aVar = this.d;
        if (aVar != null) {
            aVar.f(nVar);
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
            this.v.a(0, z);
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
            FloatingActionButton floatingActionButton = this.v;
            float f2 = BitmapDescriptorFactory.HUE_RED;
            floatingActionButton.setAlpha(BitmapDescriptorFactory.HUE_RED);
            this.v.setScaleY(z2 ? 0.4f : 0.0f);
            this.v.setScaleX(z2 ? 0.4f : 0.0f);
            if (z2) {
                f2 = 0.4f;
            }
            Q(f2);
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

    void g(e eVar) {
        if (this.u == null) {
            this.u = new ArrayList<>();
        }
        this.u.add(eVar);
    }

    com.google.android.material.floatingactionbutton.a j(int i, ColorStateList colorStateList) {
        Context context = this.v.getContext();
        com.google.android.material.floatingactionbutton.a aVar = new com.google.android.material.floatingactionbutton.a((n) j.j(this.a));
        aVar.e(androidx.core.content.a.getColor(context, qa0.d.design_fab_stroke_top_outer_color), androidx.core.content.a.getColor(context, qa0.d.design_fab_stroke_top_inner_color), androidx.core.content.a.getColor(context, qa0.d.design_fab_stroke_end_inner_color), androidx.core.content.a.getColor(context, qa0.d.design_fab_stroke_end_outer_color));
        aVar.d(i);
        aVar.c(colorStateList);
        return aVar;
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
            float fP = this.g ? p() + this.j : BitmapDescriptorFactory.HUE_RED;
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
        c cVar;
        AnimatorSet animatorSetK;
        if (B()) {
            return;
        }
        Animator animator = this.m;
        if (animator != null) {
            animator.cancel();
        }
        if (!Z()) {
            this.v.a(z ? 8 : 4, z);
            if (fVar != null) {
                fVar.b();
                return;
            }
            return;
        }
        h hVar = this.o;
        if (hVar != null) {
            animatorSetK = i(hVar, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
            cVar = this;
        } else {
            cVar = this;
            animatorSetK = cVar.k(BitmapDescriptorFactory.HUE_RED, 0.4f, 0.4f, F, G);
        }
        animatorSetK.addListener(cVar.new a(z, fVar));
        ArrayList<Animator.AnimatorListener> arrayList = cVar.t;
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
