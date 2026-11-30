package com.disney.wdpro.family_and_friends_ui.util;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.animation.RotateAnimation;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.profile_ui.utils.ResourcesUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u001c\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0010\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J(\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0005H\u0007J\u001c\u0010\"\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007J\u001c\u0010#\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007J\"\u0010$\u001a\u00020\u001e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0005H\u0007J\u0018\u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0017H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/util/FriendUIViewUtils;", "", "<init>", "()V", "ANIMATION_END_DELAY", "", "ANIMATION_DURATION", "ANIMATION_SUCCESS_LOADER_END_DELAY", "ANIMATION_SUCCESS_LOADER_SCALE_UP_DURATION", "ANIMATION_SUCCESS_LOADER_SCALE_DOWN_DURATION", "DEFAULT_SCALE", "", "SUCCESS_LOADER_SCALING_0", "SUCCESS_LOADER_SCALING_1_05", "SUCCESS_LOADER_SCALING_1", "ARROW_DEGREES_FROM", "ARROW_DEGREES_TO", "getSlideDownAnimationFinishedTime", "context", "Landroid/content/Context;", "fadeInAndVisibleAnimator", "Landroid/animation/ValueAnimator;", "view", "Landroid/view/View;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/animation/Animator$AnimatorListener;", "fadeInAnimator", "fadeOutAndGoneAnimator", "fadeOutAnimator", "rotate", "", "degreesFrom", "degreesTo", "durationTime", "showViewWithFade", "hideViewWithFade", "setTextAppearance", "textView", "Landroid/widget/TextView;", "styleResourceId", "fadeOutFadeInViewsSequentially", "fadeOutView", "fadeInView", "DefaultAnimatorListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FriendUIViewUtils {
    public static final int ANIMATION_DURATION = 500;
    public static final int ANIMATION_END_DELAY = 200;
    public static final int ANIMATION_SUCCESS_LOADER_END_DELAY = 1500;
    public static final int ANIMATION_SUCCESS_LOADER_SCALE_DOWN_DURATION = 200;
    public static final int ANIMATION_SUCCESS_LOADER_SCALE_UP_DURATION = 200;
    public static final float ARROW_DEGREES_FROM = 90.0f;
    public static final float ARROW_DEGREES_TO = 0.0f;
    public static final float DEFAULT_SCALE = 1.0f;

    @NotNull
    public static final FriendUIViewUtils INSTANCE = new FriendUIViewUtils();
    public static final float SUCCESS_LOADER_SCALING_0 = 0.0f;
    public static final float SUCCESS_LOADER_SCALING_1 = 1.0f;
    public static final float SUCCESS_LOADER_SCALING_1_05 = 1.05f;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/util/FriendUIViewUtils$DefaultAnimatorListener;", "Landroid/animation/Animator$AnimatorListener;", "<init>", "()V", "onAnimationStart", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class DefaultAnimatorListener implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    private FriendUIViewUtils() {
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final ValueAnimator fadeInAndVisibleAnimator(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return fadeInAndVisibleAnimator$default(view, null, 2, null);
    }

    public static /* synthetic */ ValueAnimator fadeInAndVisibleAnimator$default(View view, Animator.AnimatorListener animatorListener, int i, Object obj) {
        if ((i & 2) != 0) {
            animatorListener = null;
        }
        return fadeInAndVisibleAnimator(view, animatorListener);
    }

    @JvmStatic
    @NotNull
    public static final ValueAnimator fadeInAnimator(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Property property = View.ALPHA;
        Resources resources = view.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        float f = ResourcesUtils.getFloat(resources, R.dimen.alpha_transparent);
        Resources resources2 = view.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, f, ResourcesUtils.getFloat(resources2, R.dimen.alpha_opaque));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        return objectAnimatorOfFloat;
    }

    @JvmStatic
    @NotNull
    public static final ValueAnimator fadeOutAndGoneAnimator(@NotNull final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ValueAnimator valueAnimatorFadeOutAnimator = fadeOutAnimator(view);
        valueAnimatorFadeOutAnimator.addListener(new DefaultAnimatorListener() { // from class: com.disney.wdpro.family_and_friends_ui.util.FriendUIViewUtils$fadeOutAndGoneAnimator$1$1
            @Override // com.disney.wdpro.family_and_friends_ui.util.FriendUIViewUtils.DefaultAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = view;
                Resources resources = view2.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                view2.setAlpha(ResourcesUtils.getFloat(resources, R.dimen.alpha_transparent));
                view.setVisibility(8);
            }

            @Override // com.disney.wdpro.family_and_friends_ui.util.FriendUIViewUtils.DefaultAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = view;
                Resources resources = view2.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                view2.setAlpha(ResourcesUtils.getFloat(resources, R.dimen.alpha_opaque));
                view.setVisibility(0);
            }
        });
        return valueAnimatorFadeOutAnimator;
    }

    @JvmStatic
    @NotNull
    public static final ValueAnimator fadeOutAnimator(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Property property = View.ALPHA;
        Resources resources = view.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        float f = ResourcesUtils.getFloat(resources, R.dimen.alpha_opaque);
        Resources resources2 = view.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, f, ResourcesUtils.getFloat(resources2, R.dimen.alpha_transparent));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        return objectAnimatorOfFloat;
    }

    @JvmStatic
    public static final void fadeOutFadeInViewsSequentially(@NotNull final View fadeOutView, @NotNull final View fadeInView) {
        Intrinsics.checkNotNullParameter(fadeOutView, "fadeOutView");
        Intrinsics.checkNotNullParameter(fadeInView, "fadeInView");
        hideViewWithFade(fadeOutView, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.family_and_friends_ui.util.FriendUIViewUtils.fadeOutFadeInViewsSequentially.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view = fadeOutView;
                Resources resources = view.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                view.setAlpha(ResourcesUtils.getFloat(resources, R.dimen.alpha_transparent));
                fadeOutView.setVisibility(8);
                FriendUIViewUtils.showViewWithFade$default(fadeInView, null, 2, null);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view = fadeOutView;
                Resources resources = view.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                view.setAlpha(ResourcesUtils.getFloat(resources, R.dimen.alpha_opaque));
                fadeOutView.setVisibility(0);
            }
        });
    }

    @JvmStatic
    public static final int getSlideDownAnimationFinishedTime(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getInteger(android.R.integer.config_longAnimTime) + 200;
    }

    @JvmStatic
    @JvmOverloads
    public static final void hideViewWithFade(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        hideViewWithFade$default(view, null, 2, null);
    }

    public static /* synthetic */ void hideViewWithFade$default(View view, Animator.AnimatorListener animatorListener, int i, Object obj) {
        if ((i & 2) != 0) {
            animatorListener = null;
        }
        hideViewWithFade(view, animatorListener);
    }

    @JvmStatic
    public static final void rotate(@NotNull View view, float degreesFrom, float degreesTo, int durationTime) {
        Intrinsics.checkNotNullParameter(view, "view");
        RotateAnimation rotateAnimation = new RotateAnimation(degreesFrom, degreesTo, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
        rotateAnimation.setDuration(durationTime);
        rotateAnimation.setRepeatCount(0);
        rotateAnimation.setFillAfter(true);
        view.startAnimation(rotateAnimation);
    }

    @JvmStatic
    public static final void setTextAppearance(@Nullable Context context, @NotNull TextView textView, int styleResourceId) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setTextAppearance(styleResourceId);
    }

    @JvmStatic
    @JvmOverloads
    public static final void showViewWithFade(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        showViewWithFade$default(view, null, 2, null);
    }

    public static /* synthetic */ void showViewWithFade$default(View view, Animator.AnimatorListener animatorListener, int i, Object obj) {
        if ((i & 2) != 0) {
            animatorListener = null;
        }
        showViewWithFade(view, animatorListener);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final ValueAnimator fadeInAndVisibleAnimator(@NotNull final View view, @Nullable Animator.AnimatorListener listener) {
        Intrinsics.checkNotNullParameter(view, "view");
        ValueAnimator valueAnimatorFadeInAnimator = fadeInAnimator(view);
        if (listener == null) {
            listener = new DefaultAnimatorListener() { // from class: com.disney.wdpro.family_and_friends_ui.util.FriendUIViewUtils$fadeInAndVisibleAnimator$1$1
                @Override // com.disney.wdpro.family_and_friends_ui.util.FriendUIViewUtils.DefaultAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view2 = view;
                    Resources resources = view2.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                    view2.setAlpha(ResourcesUtils.getFloat(resources, R.dimen.alpha_opaque));
                    view.setVisibility(0);
                }

                @Override // com.disney.wdpro.family_and_friends_ui.util.FriendUIViewUtils.DefaultAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view2 = view;
                    Resources resources = view2.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                    view2.setAlpha(ResourcesUtils.getFloat(resources, R.dimen.alpha_transparent));
                    view.setVisibility(0);
                }
            };
        }
        valueAnimatorFadeInAnimator.addListener(listener);
        return valueAnimatorFadeInAnimator;
    }

    @JvmStatic
    @JvmOverloads
    public static final void hideViewWithFade(@NotNull View view, @Nullable Animator.AnimatorListener listener) {
        Intrinsics.checkNotNullParameter(view, "view");
        ValueAnimator valueAnimatorFadeOutAndGoneAnimator = fadeOutAndGoneAnimator(view);
        valueAnimatorFadeOutAndGoneAnimator.setDuration(500L);
        if (listener != null) {
            valueAnimatorFadeOutAndGoneAnimator.addListener(listener);
        }
        valueAnimatorFadeOutAndGoneAnimator.start();
    }

    @JvmStatic
    @JvmOverloads
    public static final void showViewWithFade(@NotNull View view, @Nullable Animator.AnimatorListener listener) {
        Intrinsics.checkNotNullParameter(view, "view");
        ValueAnimator valueAnimatorFadeInAndVisibleAnimator$default = fadeInAndVisibleAnimator$default(view, null, 2, null);
        valueAnimatorFadeInAndVisibleAnimator$default.setDuration(500L);
        if (listener != null) {
            valueAnimatorFadeInAndVisibleAnimator$default.addListener(listener);
        }
        valueAnimatorFadeInAndVisibleAnimator$default.start();
    }
}
