package X1;

import Ta.Q;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: X1.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Fade.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0726d extends H {

    /* JADX INFO: renamed from: X1.d$a */
    /* JADX INFO: compiled from: Fade.java */
    class a extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f5004a;

        a(View view) {
            this.f5004a = view;
        }

        @Override // X1.m.f
        public void c(m mVar) {
            A.g(this.f5004a, 1.0f);
            A.a(this.f5004a);
            mVar.b0(this);
        }
    }

    /* JADX INFO: renamed from: X1.d$b */
    /* JADX INFO: compiled from: Fade.java */
    private static class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f5006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f5007b = false;

        b(View view) {
            this.f5006a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            A.g(this.f5006a, 1.0f);
            if (this.f5007b) {
                this.f5006a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (Q.L(this.f5006a) && this.f5006a.getLayerType() == 0) {
                this.f5007b = true;
                this.f5006a.setLayerType(2, null);
            }
        }
    }

    public C0726d(int i5) {
        u0(i5);
    }

    private Animator v0(View view, float f5, float f6) {
        if (f5 == f6) {
            return null;
        }
        A.g(view, f5);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, A.f4945b, f6);
        objectAnimatorOfFloat.addListener(new b(view));
        b(new a(view));
        return objectAnimatorOfFloat;
    }

    private static float w0(s sVar, float f5) {
        Float f6;
        return (sVar == null || (f6 = (Float) sVar.f5102a.get("android:fade:transitionAlpha")) == null) ? f5 : f6.floatValue();
    }

    @Override // X1.H, X1.m
    public void n(s sVar) {
        super.n(sVar);
        sVar.f5102a.put("android:fade:transitionAlpha", Float.valueOf(A.c(sVar.f5103b)));
    }

    @Override // X1.H
    public Animator r0(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        float fW0 = w0(sVar, 0.0f);
        return v0(view, fW0 != 1.0f ? fW0 : 0.0f, 1.0f);
    }

    @Override // X1.H
    public Animator t0(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        A.e(view);
        return v0(view, w0(sVar, 1.0f), 0.0f);
    }

    public C0726d() {
    }
}
