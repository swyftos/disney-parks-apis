package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes13.dex */
public class c extends h0 {

    private static class a extends AnimatorListenerAdapter implements k.h {
        private final View a;
        private boolean b = false;

        a(View view) {
            this.a = view;
        }

        @Override // androidx.transition.k.h
        public void a(k kVar) {
            this.a.setTag(h.transition_pause_alpha, null);
        }

        @Override // androidx.transition.k.h
        public void d(k kVar) {
        }

        @Override // androidx.transition.k.h
        public void e(k kVar) {
            this.a.setTag(h.transition_pause_alpha, Float.valueOf(this.a.getVisibility() == 0 ? b0.b(this.a) : 0.0f));
        }

        @Override // androidx.transition.k.h
        public void h(k kVar) {
        }

        @Override // androidx.transition.k.h
        public void j(k kVar) {
        }

        @Override // androidx.transition.k.h
        public void k(k kVar, boolean z) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            b0.e(this.a, 1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.a.hasOverlappingRendering() && this.a.getLayerType() == 0) {
                this.b = true;
                this.a.setLayerType(2, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z) {
            if (this.b) {
                this.a.setLayerType(0, null);
            }
            if (z) {
                return;
            }
            b0.e(this.a, 1.0f);
            b0.a(this.a);
        }
    }

    public c(int i) {
        w0(i);
    }

    private Animator x0(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        b0.e(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, b0.b, f2);
        a aVar = new a(view);
        objectAnimatorOfFloat.addListener(aVar);
        B().c(aVar);
        return objectAnimatorOfFloat;
    }

    private static float y0(x xVar, float f) {
        Float f2;
        return (xVar == null || (f2 = (Float) xVar.a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    @Override // androidx.transition.k
    public boolean O() {
        return true;
    }

    @Override // androidx.transition.h0, androidx.transition.k
    public void k(x xVar) {
        super.k(xVar);
        Float fValueOf = (Float) xVar.b.getTag(h.transition_pause_alpha);
        if (fValueOf == null) {
            fValueOf = xVar.b.getVisibility() == 0 ? Float.valueOf(b0.b(xVar.b)) : Float.valueOf(0.0f);
        }
        xVar.a.put("android:fade:transitionAlpha", fValueOf);
    }

    @Override // androidx.transition.h0
    public Animator s0(ViewGroup viewGroup, View view, x xVar, x xVar2) {
        b0.c(view);
        return x0(view, y0(xVar, 0.0f), 1.0f);
    }

    @Override // androidx.transition.h0
    public Animator u0(ViewGroup viewGroup, View view, x xVar, x xVar2) {
        b0.c(view);
        Animator animatorX0 = x0(view, y0(xVar, 1.0f), 0.0f);
        if (animatorX0 == null) {
            b0.e(view, y0(xVar2, 1.0f));
        }
        return animatorX0;
    }

    public c() {
    }
}
