package p159m0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<View> f47718a;

    /* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b0 f47719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f47720b;

        a(b0 b0Var, View view) {
            this.f47719a = b0Var;
            this.f47720b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f47719a.a(this.f47720b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f47719a.b(this.f47720b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f47719a.c(this.f47720b);
        }
    }

    a0(View view) {
        this.f47718a = new WeakReference<>(view);
    }

    private void j(View view, b0 b0Var) {
        if (b0Var != null) {
            view.animate().setListener(new a(b0Var, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public a0 b(float f10) {
        View view = this.f47718a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
        return this;
    }

    public void c() {
        View view = this.f47718a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long d() {
        View view = this.f47718a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public a0 e(float f10) {
        View view = this.f47718a.get();
        if (view != null) {
            view.animate().scaleX(f10);
        }
        return this;
    }

    public a0 f(float f10) {
        View view = this.f47718a.get();
        if (view != null) {
            view.animate().scaleY(f10);
        }
        return this;
    }

    public a0 g(long j10) {
        View view = this.f47718a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
        return this;
    }

    public a0 h(Interpolator interpolator) {
        View view = this.f47718a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public a0 i(b0 b0Var) {
        View view = this.f47718a.get();
        if (view != null) {
            j(view, b0Var);
        }
        return this;
    }

    public a0 k(long j10) {
        View view = this.f47718a.get();
        if (view != null) {
            view.animate().setStartDelay(j10);
        }
        return this;
    }

    public a0 l(final d0 d0Var) {
        final View view = this.f47718a.get();
        if (view != null) {
            view.animate().setUpdateListener(d0Var != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: m0.Z
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    d0Var.a(view);
                }
            } : null);
        }
        return this;
    }

    public void m() {
        View view = this.f47718a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public a0 n(float f10) {
        View view = this.f47718a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
        return this;
    }
}
