package gg0;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;

/* JADX INFO: loaded from: classes3.dex */
public class i {
    private final View a;
    private final CountDownTimer b;
    private AnimatorSet d;
    private AnimatorSet e;
    private boolean f;
    private final Handler c = new Handler(Looper.getMainLooper());
    private final Runnable g = new d();

    public class a extends CountDownTimer {

        /* JADX INFO: renamed from: gg0.i$a$a, reason: collision with other inner class name */
        public class RunnableC0175a implements Runnable {
            RunnableC0175a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                i.this.e();
            }
        }

        a(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            i.this.c.post(new RunnableC0175a());
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
        }
    }

    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i.this.a.getVisibility() != 0) {
                i.this.a.setVisibility(0);
                i.this.d.start();
            }
        }
    }

    public class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i.this.a.getVisibility() != 4) {
                i.this.e.start();
            }
        }
    }

    public class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.f = true;
            i.this.j();
        }
    }

    public i(View view, long j) {
        this.a = view;
        this.b = new a(j, j);
    }

    private AnimatorSet g(Pair pair, Pair pair2, Pair pair3, Pair pair4) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a, "scaleX", ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.a, "scaleY", ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue());
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.a, "translationX", ((Float) pair2.first).floatValue(), ((Float) pair2.second).floatValue());
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.a, "translationY", ((Float) pair3.first).floatValue(), ((Float) pair3.second).floatValue());
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.a, "alpha", ((Float) pair4.first).floatValue(), ((Float) pair4.second).floatValue());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.setDuration(200L);
        return animatorSet;
    }

    private AnimatorSet h(boolean z) {
        Float fValueOf = Float.valueOf(0.2f);
        Float fValueOf2 = Float.valueOf(1.0f);
        Float fValueOf3 = Float.valueOf(0.0f);
        int measuredWidth = this.a.getMeasuredWidth();
        int measuredHeight = this.a.getMeasuredHeight();
        float dimension = (measuredWidth / 2.0f) - ((int) this.a.getContext().getResources().getDimension(wg0.e.mb_reticle_overlay_onboarding_tooltip_margin_end));
        float f = measuredHeight / 2.0f;
        return !z ? g(new Pair(fValueOf, fValueOf2), new Pair(Float.valueOf(dimension), fValueOf3), new Pair(Float.valueOf(f), fValueOf3), new Pair(fValueOf3, fValueOf2)) : g(new Pair(fValueOf2, fValueOf), new Pair(fValueOf3, Float.valueOf(dimension)), new Pair(fValueOf3, Float.valueOf(f)), new Pair(fValueOf2, fValueOf3));
    }

    public void d() {
        this.c.removeCallbacks(this.g);
    }

    public void e() {
        if (this.e == null) {
            AnimatorSet animatorSetH = h(true);
            animatorSetH.addListener(new j(this));
            this.e = animatorSetH;
        }
        this.c.post(new c());
    }

    public void j() {
        this.b.cancel();
        this.b.start();
        d();
        if (this.d == null) {
            this.d = h(false);
        }
        this.c.post(new b());
    }

    public void k(long j, boolean z) {
        if (z && this.f) {
            return;
        }
        d();
        this.c.postDelayed(this.g, j);
    }
}
