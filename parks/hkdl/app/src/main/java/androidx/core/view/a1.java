package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<View> f7403a;

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b1 f7404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f7405b;

        a(b1 b1Var, View view) {
            this.f7404a = b1Var;
            this.f7405b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f7404a.onAnimationCancel(this.f7405b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f7404a.onAnimationEnd(this.f7405b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f7404a.onAnimationStart(this.f7405b);
        }
    }

    a1(View view) {
        this.f7403a = new WeakReference<>(view);
    }

    private void h(View view, b1 b1Var) {
        if (b1Var != null) {
            view.animate().setListener(new a(b1Var, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public a1 b(float f6) {
        View view = this.f7403a.get();
        if (view != null) {
            view.animate().alpha(f6);
        }
        return this;
    }

    public void c() {
        View view = this.f7403a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long d() {
        View view = this.f7403a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public a1 e(long j6) {
        View view = this.f7403a.get();
        if (view != null) {
            view.animate().setDuration(j6);
        }
        return this;
    }

    public a1 f(Interpolator interpolator) {
        View view = this.f7403a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public a1 g(b1 b1Var) {
        View view = this.f7403a.get();
        if (view != null) {
            h(view, b1Var);
        }
        return this;
    }

    public a1 i(long j6) {
        View view = this.f7403a.get();
        if (view != null) {
            view.animate().setStartDelay(j6);
        }
        return this;
    }

    public a1 j(final d1 d1Var) {
        final View view = this.f7403a.get();
        if (view != null) {
            view.animate().setUpdateListener(d1Var != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.z0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    d1Var.a(view);
                }
            } : null);
        }
        return this;
    }

    public void k() {
        View view = this.f7403a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public a1 l(float f6) {
        View view = this.f7403a.get();
        if (view != null) {
            view.animate().translationX(f6);
        }
        return this;
    }

    public a1 m(float f6) {
        View view = this.f7403a.get();
        if (view != null) {
            view.animate().translationY(f6);
        }
        return this;
    }
}
