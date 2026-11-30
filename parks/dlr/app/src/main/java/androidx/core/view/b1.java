package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<View> f7294a;

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1 f7295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f7296b;

        a(c1 c1Var, View view) {
            this.f7295a = c1Var;
            this.f7296b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f7295a.onAnimationCancel(this.f7296b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f7295a.onAnimationEnd(this.f7296b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f7295a.onAnimationStart(this.f7296b);
        }
    }

    b1(View view) {
        this.f7294a = new WeakReference<>(view);
    }

    private void h(View view, c1 c1Var) {
        if (c1Var != null) {
            view.animate().setListener(new a(c1Var, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public b1 b(float f6) {
        View view = this.f7294a.get();
        if (view != null) {
            view.animate().alpha(f6);
        }
        return this;
    }

    public void c() {
        View view = this.f7294a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long d() {
        View view = this.f7294a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public b1 e(long j6) {
        View view = this.f7294a.get();
        if (view != null) {
            view.animate().setDuration(j6);
        }
        return this;
    }

    public b1 f(Interpolator interpolator) {
        View view = this.f7294a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public b1 g(c1 c1Var) {
        View view = this.f7294a.get();
        if (view != null) {
            h(view, c1Var);
        }
        return this;
    }

    public b1 i(long j6) {
        View view = this.f7294a.get();
        if (view != null) {
            view.animate().setStartDelay(j6);
        }
        return this;
    }

    public b1 j(final e1 e1Var) {
        final View view = this.f7294a.get();
        if (view != null) {
            view.animate().setUpdateListener(e1Var != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.a1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    e1Var.a(view);
                }
            } : null);
        }
        return this;
    }

    public void k() {
        View view = this.f7294a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public b1 l(float f6) {
        View view = this.f7294a.get();
        if (view != null) {
            view.animate().translationX(f6);
        }
        return this;
    }

    public b1 m(float f6) {
        View view = this.f7294a.get();
        if (view != null) {
            view.animate().translationY(f6);
        }
        return this;
    }
}
