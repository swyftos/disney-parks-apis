package Ta;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<View> f18973a;

    /* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b0 f18974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f18975b;

        a(b0 b0Var, View view) {
            this.f18974a = b0Var;
            this.f18975b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f18974a.a(this.f18975b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f18974a.b(this.f18975b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f18974a.c(this.f18975b);
        }
    }

    a0(View view) {
        this.f18973a = new WeakReference<>(view);
    }

    private void j(View view, b0 b0Var) {
        if (b0Var != null) {
            view.animate().setListener(new a(b0Var, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public a0 b(float f5) {
        View view = this.f18973a.get();
        if (view != null) {
            view.animate().alpha(f5);
        }
        return this;
    }

    public void c() {
        View view = this.f18973a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long d() {
        View view = this.f18973a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public a0 e(float f5) {
        View view = this.f18973a.get();
        if (view != null) {
            view.animate().scaleX(f5);
        }
        return this;
    }

    public a0 f(float f5) {
        View view = this.f18973a.get();
        if (view != null) {
            view.animate().scaleY(f5);
        }
        return this;
    }

    public a0 g(long j5) {
        View view = this.f18973a.get();
        if (view != null) {
            view.animate().setDuration(j5);
        }
        return this;
    }

    public a0 h(Interpolator interpolator) {
        View view = this.f18973a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public a0 i(b0 b0Var) {
        View view = this.f18973a.get();
        if (view != null) {
            j(view, b0Var);
        }
        return this;
    }

    public a0 k(long j5) {
        View view = this.f18973a.get();
        if (view != null) {
            view.animate().setStartDelay(j5);
        }
        return this;
    }

    public a0 l(final d0 d0Var) {
        final View view = this.f18973a.get();
        if (view != null) {
            view.animate().setUpdateListener(d0Var != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: n0.Z
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    d0Var.a(view);
                }
            } : null);
        }
        return this;
    }

    public void m() {
        View view = this.f18973a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public a0 n(float f5) {
        View view = this.f18973a.get();
        if (view != null) {
            view.animate().translationY(f5);
        }
        return this;
    }
}
