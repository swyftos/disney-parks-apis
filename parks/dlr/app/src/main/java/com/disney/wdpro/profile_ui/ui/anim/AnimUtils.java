package com.disney.wdpro.profile_ui.ui.anim;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.ui.anim.listener.ProfileBaseAnimatorListener;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Deprecated(message = "An AnimUtils class is already implemented in the support library.")
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001#B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\n \u0014*\u0004\u0018\u00010\u00100\u00102\u0006\u0010\u0011\u001a\u00020\u0012J1\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0012\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u001b\"\u00020\u0012¢\u0006\u0002\u0010\u001cJ1\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0012\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u001b\"\u00020\u0012¢\u0006\u0002\u0010\u001cJ2\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u0019H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/anim/AnimUtils;", "", "<init>", "()V", "DEGREE_0", "", "DEGREE_45", "DURATION_NORMAL", "DURATION_LONG", "ORIGIN_TRANSLATION", "", "SECONDARY_VIEW_ANIMATION_DELAY", "", "EIGHTY_PERCENT", "TWENTY_PERCENT", "createExpandHeightAnimation", "Landroid/animation/ValueAnimator;", "view", "Landroid/view/View;", "createCollapseHeightAnimation", "kotlin.jvm.PlatformType", "animateRevealDownAnimationWithOthers", "Landroid/animation/AnimatorSet;", "mainView", "mainViewEndAnimatorLister", "Landroid/animation/Animator$AnimatorListener;", "secondaryViewsToMoveAlong", "", "(Landroid/view/View;Landroid/animation/Animator$AnimatorListener;[Landroid/view/View;)Landroid/animation/AnimatorSet;", "animateHideUpAnimationWithOthers", "createBouncingTranslationYAnimation", "startingPoint", "endPoint", "additionalBounce", "listener", "OnUpdateHeightAnimationListener", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnimUtils {
    public static final int DEGREE_0 = 0;
    public static final int DEGREE_45 = 45;
    public static final int DURATION_LONG = 500;
    public static final int DURATION_NORMAL = 350;
    private static final float EIGHTY_PERCENT = 0.8f;

    @NotNull
    public static final AnimUtils INSTANCE = new AnimUtils();
    public static final float ORIGIN_TRANSLATION = 0.0f;
    private static final long SECONDARY_VIEW_ANIMATION_DELAY = 500;
    private static final float TWENTY_PERCENT = 0.2f;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/anim/AnimUtils$OnUpdateHeightAnimationListener;", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "viewToAnimate", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "onAnimationUpdate", "", "animation", "Landroid/animation/ValueAnimator;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OnUpdateHeightAnimationListener implements ValueAnimator.AnimatorUpdateListener {

        @NotNull
        private final View viewToAnimate;

        public OnUpdateHeightAnimationListener(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "viewToAnimate");
            this.viewToAnimate = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NotNull ValueAnimator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            ViewGroup.LayoutParams layoutParams = this.viewToAnimate.getLayoutParams();
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            this.viewToAnimate.setLayoutParams(layoutParams);
            ViewParent parent = this.viewToAnimate.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).getLayoutParams().height = -2;
            this.viewToAnimate.setLayoutParams(layoutParams);
        }
    }

    private AnimUtils() {
    }

    private final ValueAnimator createBouncingTranslationYAnimation(final View view, float startingPoint, final float endPoint, float additionalBounce, final Animator.AnimatorListener listener) {
        view.setTranslationY(startingPoint);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, additionalBounce);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new ProfileBaseAnimatorListener() { // from class: com.disney.wdpro.profile_ui.ui.anim.AnimUtils$createBouncingTranslationYAnimation$1$1
            @Override // com.disney.wdpro.profile_ui.ui.anim.listener.ProfileBaseAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, endPoint);
                Animator.AnimatorListener animatorListener = listener;
                objectAnimatorOfFloat2.setDuration(100L);
                objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                if (animatorListener != null) {
                    objectAnimatorOfFloat2.addListener(animatorListener);
                }
                objectAnimatorOfFloat2.start();
            }
        });
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "apply(...)");
        return objectAnimatorOfFloat;
    }

    @NotNull
    public final AnimatorSet animateHideUpAnimationWithOthers(@NotNull View mainView, @Nullable Animator.AnimatorListener mainViewEndAnimatorLister, @NotNull View... secondaryViewsToMoveAlong) {
        Intrinsics.checkNotNullParameter(mainView, "mainView");
        Intrinsics.checkNotNullParameter(secondaryViewsToMoveAlong, "secondaryViewsToMoveAlong");
        AnimatorSet animatorSet = new AnimatorSet();
        float measuredHeight = mainView.getMeasuredHeight();
        float dimension = mainView.getResources().getDimension(R.dimen.additional_reveal_animation_translation);
        AnimatorSet.Builder builderPlay = animatorSet.play(createBouncingTranslationYAnimation(mainView, 0.0f, -measuredHeight, dimension, mainViewEndAnimatorLister));
        for (View view : secondaryViewsToMoveAlong) {
            builderPlay.with(createBouncingTranslationYAnimation(view, 0.0f, 0.0f, dimension, null)).after(500L);
        }
        return animatorSet;
    }

    @NotNull
    public final AnimatorSet animateRevealDownAnimationWithOthers(@NotNull View mainView, @Nullable Animator.AnimatorListener mainViewEndAnimatorLister, @NotNull View... secondaryViewsToMoveAlong) {
        Intrinsics.checkNotNullParameter(mainView, "mainView");
        Intrinsics.checkNotNullParameter(secondaryViewsToMoveAlong, "secondaryViewsToMoveAlong");
        mainView.setVisibility(0);
        mainView.measure(mainView.getLayoutParams().width, mainView.getLayoutParams().height);
        AnimatorSet animatorSet = new AnimatorSet();
        float measuredHeight = mainView.getMeasuredHeight();
        float dimension = mainView.getResources().getDimension(R.dimen.additional_reveal_animation_translation);
        float f = -measuredHeight;
        AnimatorSet.Builder builderPlay = animatorSet.play(createBouncingTranslationYAnimation(mainView, f, 0.0f, dimension, mainViewEndAnimatorLister));
        for (View view : secondaryViewsToMoveAlong) {
            builderPlay.with(createBouncingTranslationYAnimation(view, f, 0.0f, dimension, null));
        }
        return animatorSet;
    }

    public final ValueAnimator createCollapseHeightAnimation(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getMeasuredHeight(), 0);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.setDuration(350L);
        valueAnimatorOfInt.addUpdateListener(new OnUpdateHeightAnimationListener(view));
        return valueAnimatorOfInt;
    }

    @NotNull
    public final ValueAnimator createExpandHeightAnimation(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.measure(-1, -2);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, view.getMeasuredHeight());
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.setDuration(350L);
        valueAnimatorOfInt.addUpdateListener(new OnUpdateHeightAnimationListener(view));
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "apply(...)");
        return valueAnimatorOfInt;
    }
}
