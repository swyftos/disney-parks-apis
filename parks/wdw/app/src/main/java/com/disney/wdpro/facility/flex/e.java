package com.disney.wdpro.facility.flex;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.provider.Settings;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import com.google.common.base.s;

/* JADX INFO: loaded from: classes12.dex */
public class e {
    public static final float ALPHA_ONE = 1.0f;
    public static final String ALPHA_PROPERTY_NAME = "alpha";
    public static final float ALPHA_ZERO = 0.0f;
    public static final int ANIMATION_FADE_IN = 1550;
    public static final int ANIMATION_FADE_OUT = 4500;
    public static final int DEGREE_0 = 0;
    public static final int DEGREE_45 = 45;
    public static final int DURATION_LONG = 500;
    public static final int DURATION_NORMAL = 350;
    public static final float ORIGIN_TRANSLATION = 0.0f;
    public static final int SECONDARY_VIEW_ANIMATION_DELAY = 500;

    class a extends AnimatorListenerAdapter {
        final /* synthetic */ int val$duration;
        final /* synthetic */ float val$endPoint;
        final /* synthetic */ Animator.AnimatorListener val$listener;
        final /* synthetic */ View val$view;

        a(View view, float f, int i, Animator.AnimatorListener animatorListener) {
            this.val$view = view;
            this.val$endPoint = f;
            this.val$duration = i;
            this.val$listener = animatorListener;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.val$view, (Property<View, Float>) View.TRANSLATION_Y, this.val$endPoint);
            objectAnimatorOfFloat.setDuration((int) (((double) this.val$duration) * 0.2d));
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            Animator.AnimatorListener animatorListener = this.val$listener;
            if (animatorListener != null) {
                objectAnimatorOfFloat.addListener(animatorListener);
            }
            objectAnimatorOfFloat.start();
        }
    }

    class b extends AnimatorListenerAdapter {
        final /* synthetic */ View val$target;

        b(View view) {
            this.val$target = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            this.val$target.setVisibility(0);
            this.val$target.setAlpha(0.0f);
        }
    }

    class c extends AnimatorListenerAdapter {
        final /* synthetic */ View val$target;

        c(View view) {
            this.val$target = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            this.val$target.setVisibility(8);
        }
    }

    class d extends AnimatorListenerAdapter {
        final /* synthetic */ View val$v;

        d(View view) {
            this.val$v = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            this.val$v.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.util.e$e, reason: collision with other inner class name */
    public static class C0020e implements ValueAnimator.AnimatorUpdateListener {
        private View viewToAnimate;

        public C0020e(View view) {
            this.viewToAnimate = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            ViewGroup.LayoutParams layoutParams = this.viewToAnimate.getLayoutParams();
            layoutParams.height = iIntValue;
            this.viewToAnimate.setLayoutParams(layoutParams);
            ((ViewGroup) this.viewToAnimate.getParent()).getLayoutParams().height = -2;
            this.viewToAnimate.setLayoutParams(layoutParams);
        }
    }

    public static void b(Context context, int i, View view) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i);
        if (animationLoadAnimation != null) {
            animationLoadAnimation.reset();
            view.clearAnimation();
            view.startAnimation(animationLoadAnimation);
        }
    }

    public static AnimatorSet c(View view, Animator.AnimatorListener animatorListener, View... viewArr) {
        AnimatorSet animatorSet = new AnimatorSet();
        float measuredHeight = view.getMeasuredHeight();
        float dimension = view.getResources().getDimension(h80.d.additional_reveal_animation_translation);
        AnimatorSet.Builder builderPlay = animatorSet.play(e(view, 0.0f, -measuredHeight, dimension, 500, animatorListener));
        for (View view2 : viewArr) {
            builderPlay.with(e(view2, 0.0f, 0.0f, dimension, 500, null)).after(500L);
        }
        return animatorSet;
    }

    public static AnimatorSet d(View view, Animator.AnimatorListener animatorListener, View... viewArr) {
        view.setVisibility(0);
        view.measure(view.getLayoutParams().width, view.getLayoutParams().height);
        AnimatorSet animatorSet = new AnimatorSet();
        float measuredHeight = view.getMeasuredHeight();
        float dimension = view.getResources().getDimension(h80.d.additional_reveal_animation_translation);
        float f = -measuredHeight;
        AnimatorSet.Builder builderPlay = animatorSet.play(e(view, f, 0.0f, dimension, 500, animatorListener));
        for (View view2 : viewArr) {
            builderPlay.with(e(view2, f, 0.0f, dimension, 500, null));
        }
        return animatorSet;
    }

    public static ValueAnimator e(View view, float f, float f2, float f3, int i, Animator.AnimatorListener animatorListener) {
        view.setTranslationY(f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, f3);
        objectAnimatorOfFloat.setDuration((int) (((double) i) * 0.8d));
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new a(view, f2, i, animatorListener));
        return objectAnimatorOfFloat;
    }

    public static AnimatorSet f(View view) {
        view.measure(-1, -2);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getMeasuredHeight(), 0);
        valueAnimatorOfInt.setDuration(350L);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new C0020e(view));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new c(view));
        animatorSet.play(valueAnimatorOfInt).after(objectAnimatorOfFloat);
        return animatorSet;
    }

    public static AnimatorSet g(View view) {
        view.measure(-1, -2);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, view.getMeasuredHeight());
        valueAnimatorOfInt.setDuration(350L);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new C0020e(view));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new b(view));
        animatorSet.play(objectAnimatorOfFloat).after(valueAnimatorOfInt);
        return animatorSet;
    }

    public static ValueAnimator h(View view, int i) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.setDuration(350L);
        valueAnimatorOfInt.addUpdateListener(new C0020e(view));
        return valueAnimatorOfInt;
    }

    public static ObjectAnimator i(Object obj, Animator.AnimatorListener animatorListener) {
        return k(obj, 0.0f, 1.0f, animatorListener);
    }

    public static ObjectAnimator j(Object obj, Animator.AnimatorListener animatorListener) {
        return k(obj, 1.0f, 0.0f, animatorListener);
    }

    private static ObjectAnimator k(Object obj, float f, float f2, Animator.AnimatorListener animatorListener) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(obj, ALPHA_PROPERTY_NAME, f, f2);
        objectAnimatorOfFloat.setDuration(350L);
        objectAnimatorOfFloat.addListener(animatorListener);
        return objectAnimatorOfFloat;
    }

    private static float l(Context context, String str) {
        s.t(context, "The context should not be null");
        return Settings.Global.getFloat(context.getContentResolver(), str, 1.0f);
    }

    public static Boolean m(Context context) {
        return Boolean.valueOf(l(context, "animator_duration_scale") > 0.0f);
    }

    public static Boolean n(Context context) {
        return Boolean.valueOf(l(context, "transition_animation_scale") > 0.0f);
    }

    public static void o(View view, float f, float f2, int i) {
        p(view, f, f2, i, null);
    }

    public static void p(View view, float f, float f2, int i, Animation.AnimationListener animationListener) {
        RotateAnimation rotateAnimation = new RotateAnimation(f, f2, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(i);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setAnimationListener(animationListener);
        rotateAnimation.reset();
        view.clearAnimation();
        view.startAnimation(rotateAnimation);
    }

    public static void q(View view, int i) {
        view.setAlpha(0.0f);
        view.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, ALPHA_PROPERTY_NAME, 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(i);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, ALPHA_PROPERTY_NAME, 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(1550L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).after(objectAnimatorOfFloat2);
        animatorSet.addListener(new d(view));
        animatorSet.start();
    }

    public static void r(View view, Context context) {
        b(context, h80.a.slide_down, view);
    }

    public static void s(final View view, Context context, int i) {
        b(context, h80.a.slide_up, view);
        view.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.util.d
            @Override // java.lang.Runnable
            public final void run() {
                view.setVisibility(8);
            }
        }, i);
    }
}
