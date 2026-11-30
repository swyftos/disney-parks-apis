package com.disney.wdpro.facility.flex.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes12.dex */
public class e {
    private static final float ALPHA_PERCENTAGE = 0.4f;
    private static final float ALPHA_START_VALUE = 1.0f;
    private static final long ANIMATION_DURATION_MS = 150;
    private static final int BACK_OF_CARD_INDEX = 1;
    public static final float CARD_POSITION = 0.0f;
    private static final float CENTER_DIVIDER = 2.0f;
    private static final int FRONT_OF_CARD_INDEX = 0;
    public static final float MID_FLIP_BACK_OF_CARD_POSITION = -90.0f;
    public static final float MID_FLIP_FRONT_OF_CARD_POSITION = 90.0f;
    private static final float SCALE_X_PERCENTAGE = 0.4f;
    private static final float SCALE_Y_PERCENTAGE = 0.4f;
    private static final float TOTAL_SCALE = 1.0f;
    private final c flippedViewVisibilityNotifier;

    public enum a {
        BACK,
        FRONT
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b extends AnimatorListenerAdapter {
        private final View back;
        private int finalHeight;
        private final c flippedViewVisibilityNotifier;
        private final View front;
        private int initialHeight;
        private final ViewGroup view;

        class a implements ViewTreeObserver.OnPreDrawListener {
            final /* synthetic */ ObjectAnimator val$alpha;
            final /* synthetic */ ViewTreeObserver val$observer;
            final /* synthetic */ ObjectAnimator val$rotation;
            final /* synthetic */ ObjectAnimator val$scaleX;
            final /* synthetic */ ObjectAnimator val$scaleY;
            final /* synthetic */ AnimatorSet val$set;

            /* JADX INFO: renamed from: com.disney.wdpro.support.util.animation.e$b$a$a, reason: collision with other inner class name */
            class C0018a extends AnimatorListenerAdapter {
                C0018a() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ViewGroup.LayoutParams layoutParams = b.this.view.getLayoutParams();
                    layoutParams.height = -2;
                    b.this.view.setLayoutParams(layoutParams);
                }
            }

            a(AnimatorSet animatorSet, ObjectAnimator objectAnimator, ObjectAnimator objectAnimator2, ObjectAnimator objectAnimator3, ObjectAnimator objectAnimator4, ViewTreeObserver viewTreeObserver) {
                this.val$set = animatorSet;
                this.val$rotation = objectAnimator;
                this.val$scaleX = objectAnimator2;
                this.val$scaleY = objectAnimator3;
                this.val$alpha = objectAnimator4;
                this.val$observer = viewTreeObserver;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void b(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ViewGroup.LayoutParams layoutParams = b.this.view.getLayoutParams();
                layoutParams.height = iIntValue;
                b.this.view.setLayoutParams(layoutParams);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                b bVar = b.this;
                bVar.finalHeight = bVar.view.getMeasuredHeight();
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(b.this.initialHeight, b.this.finalHeight);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.support.util.animation.f
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        this.a.b(valueAnimator);
                    }
                });
                valueAnimatorOfInt.addListener(new C0018a());
                valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                this.val$set.playTogether(this.val$rotation, this.val$scaleX, this.val$scaleY, this.val$alpha, valueAnimatorOfInt);
                this.val$set.setDuration(e.ANIMATION_DURATION_MS);
                this.val$set.start();
                this.val$observer.removeOnPreDrawListener(this);
                return b.this.view.getMeasuredHeight() != b.this.finalHeight;
            }
        }

        public b(ViewGroup viewGroup, c cVar) {
            this.view = viewGroup;
            this.front = viewGroup.getChildAt(0);
            this.back = viewGroup.getChildAt(1);
            this.flippedViewVisibilityNotifier = cVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.front.getVisibility() == 0) {
                this.front.setVisibility(8);
                this.back.setVisibility(0);
                this.back.requestFocus();
                this.view.setRotationY(-90.0f);
                c cVar = this.flippedViewVisibilityNotifier;
                if (cVar != null) {
                    cVar.a(this.view, a.BACK);
                }
            } else {
                this.back.setVisibility(8);
                this.front.setVisibility(0);
                this.front.requestFocus();
                this.view.setRotationY(90.0f);
                c cVar2 = this.flippedViewVisibilityNotifier;
                if (cVar2 != null) {
                    cVar2.a(this.view, a.FRONT);
                }
            }
            this.view.setPivotX(this.view.getMeasuredWidth() / e.CENTER_DIVIDER);
            this.view.setScaleX(0.4f);
            this.view.setScaleY(0.4f);
            this.view.setAlpha(0.4f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.view, "rotationY", 0.0f);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.view, "scaleX", 1.0f);
            objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.view, "scaleY", 1.0f);
            objectAnimatorOfFloat3.setInterpolator(new AccelerateInterpolator());
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.view, com.disney.wdpro.facility.flex.e.ALPHA_PROPERTY_NAME, 1.0f);
            objectAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
            AnimatorSet animatorSet = new AnimatorSet();
            this.initialHeight = this.view.getMeasuredHeight();
            ViewTreeObserver viewTreeObserver = this.view.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new a(animatorSet, objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, viewTreeObserver));
        }
    }

    public interface c {
        void a(View view, a aVar);
    }

    public e(c cVar) {
        this.flippedViewVisibilityNotifier = cVar;
    }

    public void a(float f, float f2, ViewGroup viewGroup) {
        viewGroup.setPivotX(viewGroup.getMeasuredWidth() / CENTER_DIVIDER);
        viewGroup.setScaleX(1.0f);
        viewGroup.setScaleY(1.0f);
        viewGroup.setRotationY(f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "rotationY", f2);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewGroup, "scaleX", 0.4f);
        objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroup, "scaleY", 0.4f);
        objectAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, com.disney.wdpro.facility.flex.e.ALPHA_PROPERTY_NAME, 0.4f);
        objectAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet.setDuration(ANIMATION_DURATION_MS).addListener(new b(viewGroup, this.flippedViewVisibilityNotifier));
        animatorSet.start();
    }
}
