package com.disney.wdpro.base_sales_ui_lib.utils;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.annotation.TargetApi;
import android.content.Context;
import android.view.View;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.google.common.collect.x0;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class AnimationControls {
    private static x0<Direction, Integer> animationMap = createDirectionToResourceMap();
    private AtomicInteger animationCount = new AtomicInteger(0);

    public enum Direction {
        FADE_IN,
        FADE_OUT,
        FAST_FADE_IN,
        FAST_FADE_OUT
    }

    private static x0<Direction, Integer> createDirectionToResourceMap() {
        return x0.b().g(Direction.FADE_IN, Integer.valueOf(R.anim.ts_fade_in)).g(Direction.FADE_OUT, Integer.valueOf(R.anim.ts_fade_out)).g(Direction.FAST_FADE_IN, Integer.valueOf(R.anim.ts_fast_fade_in)).g(Direction.FAST_FADE_OUT, Integer.valueOf(R.anim.ts_fast_fade_out)).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAnimationCancel(Animator animator, AnimatorListenerAdapter animatorListenerAdapter) {
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationCancel(animator);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAnimationEnd(Animator animator, AnimatorListenerAdapter animatorListenerAdapter) {
        this.animationCount.getAndDecrement();
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationEnd(animator);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(19)
    public void notifyAnimationPause(Animator animator, AnimatorListenerAdapter animatorListenerAdapter) {
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationPause(animator);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAnimationRepeat(Animator animator, AnimatorListenerAdapter animatorListenerAdapter) {
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationRepeat(animator);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(19)
    public void notifyAnimationResume(Animator animator, AnimatorListenerAdapter animatorListenerAdapter) {
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationResume(animator);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAnimationStart(Animator animator, AnimatorListenerAdapter animatorListenerAdapter) {
        this.animationCount.getAndIncrement();
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationStart(animator);
        }
    }

    public void hideViewWithObjectAnimator(final View view, Direction direction, Context context, final AnimatorListenerAdapter animatorListenerAdapter) {
        if (view == null || direction == null || context == null) {
            return;
        }
        if (view.getVisibility() != 0) {
            view.getVisibility();
            return;
        }
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, ((Integer) animationMap.get(direction)).intValue());
        animatorLoadAnimator.setTarget(view);
        animatorLoadAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.base_sales_ui_lib.utils.AnimationControls.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                AnimationControls.this.notifyAnimationCancel(animator, animatorListenerAdapter);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                view.setVisibility(8);
                AnimationControls.this.notifyAnimationEnd(animator, animatorListenerAdapter);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(Animator animator) {
                AnimationControls.this.notifyAnimationPause(animator, animatorListenerAdapter);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                AnimationControls.this.notifyAnimationRepeat(animator, animatorListenerAdapter);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(Animator animator) {
                AnimationControls.this.notifyAnimationResume(animator, animatorListenerAdapter);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                AnimationControls.this.notifyAnimationStart(animator, animatorListenerAdapter);
            }
        });
        animatorLoadAnimator.start();
    }

    public boolean isAnimationInProgress() {
        return this.animationCount.get() != 0;
    }

    public void showViewWithObjectAnimator(final View view, Direction direction, Context context, final AnimatorListenerAdapter animatorListenerAdapter) {
        if (view == null || direction == null || context == null) {
            return;
        }
        if (view.getVisibility() == 0) {
            view.getVisibility();
            return;
        }
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, ((Integer) animationMap.get(direction)).intValue());
        animatorLoadAnimator.setTarget(view);
        animatorLoadAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.base_sales_ui_lib.utils.AnimationControls.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                AnimationControls.this.notifyAnimationCancel(animator, animatorListenerAdapter);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                AnimationControls.this.notifyAnimationEnd(animator, animatorListenerAdapter);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(Animator animator) {
                AnimationControls.this.notifyAnimationPause(animator, animatorListenerAdapter);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                AnimationControls.this.notifyAnimationRepeat(animator, animatorListenerAdapter);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(Animator animator) {
                AnimationControls.this.notifyAnimationResume(animator, animatorListenerAdapter);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                view.setVisibility(0);
                AnimationControls.this.notifyAnimationStart(animator, animatorListenerAdapter);
            }
        });
        animatorLoadAnimator.start();
    }
}
