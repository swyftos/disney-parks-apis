package W1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import p159m0.Q;

/* JADX INFO: renamed from: W1.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Fade.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C1964d extends H {

    /* JADX INFO: renamed from: W1.d$a */
    /* JADX INFO: compiled from: Fade.java */
    class a extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f12499a;

        a(View view) {
            this.f12499a = view;
        }

        @Override // W1.m.f
        public void b(m mVar) {
            A.g(this.f12499a, 1.0f);
            A.a(this.f12499a);
            mVar.b0(this);
        }
    }

    /* JADX INFO: renamed from: W1.d$b */
    /* JADX INFO: compiled from: Fade.java */
    private static class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f12501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f12502b = false;

        b(View view) {
            this.f12501a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            A.g(this.f12501a, 1.0f);
            if (this.f12502b) {
                this.f12501a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (Q.L(this.f12501a) && this.f12501a.getLayerType() == 0) {
                this.f12502b = true;
                this.f12501a.setLayerType(2, null);
            }
        }
    }

    public C1964d(int i10) {
        u0(i10);
    }

    private Animator v0(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        A.g(view, f10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, A.f12440b, f11);
        objectAnimatorOfFloat.addListener(new b(view));
        b(new a(view));
        return objectAnimatorOfFloat;
    }

    private static float w0(s sVar, float f10) {
        Float f11;
        return (sVar == null || (f11 = (Float) sVar.f12597a.get("android:fade:transitionAlpha")) == null) ? f10 : f11.floatValue();
    }

    @Override // W1.H, W1.m
    public void n(s sVar) {
        super.n(sVar);
        sVar.f12597a.put("android:fade:transitionAlpha", Float.valueOf(A.c(sVar.f12598b)));
    }

    @Override // W1.H
    public Animator r0(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        float fW0 = w0(sVar, 0.0f);
        return v0(view, fW0 != 1.0f ? fW0 : 0.0f, 1.0f);
    }

    @Override // W1.H
    public Animator t0(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        A.e(view);
        return v0(view, w0(sVar, 1.0f), 0.0f);
    }

    public C1964d() {
    }
}
