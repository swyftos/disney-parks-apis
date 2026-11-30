package com.disney.wdpro.support.widget.video;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import com.disney.wdpro.support.util.AnimUtils;
import com.disney.wdpro.support.util.ViewUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: SwipeToCloseHelper.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 $2\u00020\u0001:\u0001$B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u000eH\u0002J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u000eH\u0002J\u000e\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000bJ\b\u0010!\u001a\u00020\u0015H\u0002J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u000eH\u0002J\u0010\u0010#\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/support/widget/video/SwipeToCloseHelper;", "", "mediaContainerVw", "Landroid/view/View;", "backgroundVw", "buttonsContainerVw", "chaptersContainerVw", "ctasContainerVw", "swipeCallback", "Lcom/disney/wdpro/support/widget/video/SwipeCallback;", "isLandscapeActive", "", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Lcom/disney/wdpro/support/widget/video/SwipeCallback;Z)V", "ctasWrapperYTranslation", "", "currentCornerRadius", "isSwipeInProgress", "maxSwipeDownDelta", "swipeDownInitialVideoContainerRadius", "swipeDownStartY", "animateToDefaultState", "", "computeSwipeProgress", "event", "Landroid/view/MotionEvent;", "fadeOutBackground", "swipeProgress", "fadeOutPlayerControlsAndGradient", "onActionDown", "onActionMove", "onActionUp", "onLandscapeModeActive", "isInLandscape", "performUpwardMovement", "scaleDownAndTranslateVideoContainer", "translateCTAs", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SwipeToCloseHelper {
    private static final long ANIMATE_BACK_TO_DEFAULT_STATE_IN_MS = 300;
    private static final float SWIPE_DOWN_MAX_TRANSLATION = 499.99997f;
    private static final float SWIPE_DOWN_MOVEMENT_MAX_PERCENTAGE = 0.3f;
    private static final long UPWARD_MOVEMENT_ANIMATION_DURATION_IN_MS = 166;
    private static final int VIDEO_CONTAINER_RADIUS = 8;
    private final View backgroundVw;
    private final View buttonsContainerVw;
    private final View chaptersContainerVw;
    private final View ctasContainerVw;
    private float ctasWrapperYTranslation;
    private float currentCornerRadius;
    private boolean isLandscapeActive;
    private boolean isSwipeInProgress;
    private float maxSwipeDownDelta;
    private final View mediaContainerVw;
    private final SwipeCallback swipeCallback;
    private final float swipeDownInitialVideoContainerRadius;
    private float swipeDownStartY;

    public SwipeToCloseHelper(View view, View view2, View view3, View view4, View view5, SwipeCallback swipeCallback, boolean z) {
        Intrinsics.checkNotNullParameter(view, "mediaContainerVw");
        Intrinsics.checkNotNullParameter(view2, "backgroundVw");
        Intrinsics.checkNotNullParameter(view3, "buttonsContainerVw");
        Intrinsics.checkNotNullParameter(view4, "chaptersContainerVw");
        Intrinsics.checkNotNullParameter(view5, "ctasContainerVw");
        Intrinsics.checkNotNullParameter(swipeCallback, "swipeCallback");
        this.mediaContainerVw = view;
        this.backgroundVw = view2;
        this.buttonsContainerVw = view3;
        this.chaptersContainerVw = view4;
        this.ctasContainerVw = view5;
        this.swipeCallback = swipeCallback;
        this.isLandscapeActive = z;
        this.maxSwipeDownDelta = view.getHeight();
        this.swipeDownStartY = Float.MIN_VALUE;
        float fDpToPixels = ViewUtil.dpToPixels(8, view.getContext());
        this.swipeDownInitialVideoContainerRadius = fDpToPixels;
        this.currentCornerRadius = fDpToPixels;
    }

    public final void onActionDown(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.swipeDownStartY = event.getRawY();
        View view = this.ctasContainerVw;
        this.ctasWrapperYTranslation = (view.getHeight() + this.backgroundVw.getBottom()) - view.getBottom();
    }

    public final void onActionMove(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getRawY() > this.swipeDownStartY && !this.isLandscapeActive) {
            float fComputeSwipeProgress = computeSwipeProgress(event);
            if (fComputeSwipeProgress <= SWIPE_DOWN_MOVEMENT_MAX_PERCENTAGE) {
                scaleDownAndTranslateVideoContainer(fComputeSwipeProgress);
                translateCTAs(fComputeSwipeProgress);
                fadeOutBackground(fComputeSwipeProgress);
                fadeOutPlayerControlsAndGradient(fComputeSwipeProgress);
            }
        }
        if (this.isSwipeInProgress) {
            return;
        }
        this.isSwipeInProgress = true;
        this.swipeCallback.onSwipeStarted();
    }

    public final void onActionUp(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.isLandscapeActive) {
            return;
        }
        if (computeSwipeProgress(event) <= SWIPE_DOWN_MOVEMENT_MAX_PERCENTAGE) {
            animateToDefaultState();
        } else {
            performUpwardMovement();
        }
        this.isSwipeInProgress = false;
    }

    public final boolean onLandscapeModeActive(boolean isInLandscape) {
        this.isLandscapeActive = isInLandscape;
        return isInLandscape;
    }

    private final float computeSwipeProgress(MotionEvent event) {
        return (event.getRawY() - this.swipeDownStartY) / this.maxSwipeDownDelta;
    }

    private final void scaleDownAndTranslateVideoContainer(float swipeProgress) {
        float f = 1.0f - swipeProgress;
        this.mediaContainerVw.setScaleX(f);
        this.mediaContainerVw.setScaleY(f);
        this.mediaContainerVw.setTranslationY(SWIPE_DOWN_MAX_TRANSLATION * swipeProgress);
        Drawable background = this.mediaContainerVw.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            float f2 = ((SWIPE_DOWN_MOVEMENT_MAX_PERCENTAGE - swipeProgress) / SWIPE_DOWN_MOVEMENT_MAX_PERCENTAGE) * this.swipeDownInitialVideoContainerRadius;
            this.currentCornerRadius = f2;
            gradientDrawable.setCornerRadius(f2);
        }
    }

    private final void fadeOutBackground(float swipeProgress) {
        int iRoundToInt = MathKt.roundToInt((1.0f - swipeProgress) * 255.0f);
        Drawable background = this.backgroundVw.getBackground();
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        if (colorDrawable != null) {
            colorDrawable.setAlpha(iRoundToInt);
        }
    }

    private final void fadeOutPlayerControlsAndGradient(float swipeProgress) {
        float f = 1.0f - (swipeProgress * 3.3333333f);
        this.buttonsContainerVw.setAlpha(f);
        this.chaptersContainerVw.setAlpha(f);
    }

    private final void translateCTAs(float swipeProgress) {
        this.ctasContainerVw.setTranslationY((swipeProgress * this.ctasWrapperYTranslation) / SWIPE_DOWN_MOVEMENT_MAX_PERCENTAGE);
    }

    private final void animateToDefaultState() {
        ObjectAnimator objectAnimatorOfInt;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.ctasContainerVw, (Property<View, Float>) View.TRANSLATION_Y, this.ctasContainerVw.getTranslationY(), 0.0f);
        objectAnimatorOfFloat.setDuration(ANIMATE_BACK_TO_DEFAULT_STATE_IN_MS);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.buttonsContainerVw, (Property<View, Float>) View.ALPHA, this.buttonsContainerVw.getAlpha(), 1.0f);
        objectAnimatorOfFloat2.setDuration(ANIMATE_BACK_TO_DEFAULT_STATE_IN_MS);
        Drawable background = this.backgroundVw.getBackground();
        ObjectAnimator objectAnimatorOfFloat3 = null;
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        if (colorDrawable != null) {
            objectAnimatorOfInt = ObjectAnimator.ofInt(colorDrawable, AnimUtils.ALPHA_PROPERTY_NAME, colorDrawable.getAlpha(), 255);
            objectAnimatorOfInt.setDuration(ANIMATE_BACK_TO_DEFAULT_STATE_IN_MS);
        } else {
            objectAnimatorOfInt = null;
        }
        Drawable background2 = this.mediaContainerVw.getBackground();
        GradientDrawable gradientDrawable = background2 instanceof GradientDrawable ? (GradientDrawable) background2 : null;
        if (gradientDrawable != null) {
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(gradientDrawable, "cornerRadius", this.currentCornerRadius, this.swipeDownInitialVideoContainerRadius);
            objectAnimatorOfFloat3.setDuration(ANIMATE_BACK_TO_DEFAULT_STATE_IN_MS);
        }
        final AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet.Builder builderWith = animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfInt);
        if (objectAnimatorOfFloat3 != null) {
            builderWith.with(objectAnimatorOfFloat3);
        }
        this.mediaContainerVw.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(ANIMATE_BACK_TO_DEFAULT_STATE_IN_MS).withStartAction(new Runnable() { // from class: com.disney.wdpro.support.widget.video.SwipeToCloseHelper$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                SwipeToCloseHelper.animateToDefaultState$lambda$11(animatorSet);
            }
        }).withEndAction(new Runnable() { // from class: com.disney.wdpro.support.widget.video.SwipeToCloseHelper$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                SwipeToCloseHelper.animateToDefaultState$lambda$12(this.f$0);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateToDefaultState$lambda$11(AnimatorSet animatorSet) {
        Intrinsics.checkNotNullParameter(animatorSet, "$animatorSet");
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateToDefaultState$lambda$12(SwipeToCloseHelper swipeToCloseHelper) {
        Intrinsics.checkNotNullParameter(swipeToCloseHelper, "this$0");
        swipeToCloseHelper.swipeCallback.onSwipeCancelled();
    }

    private final void performUpwardMovement() {
        Drawable background = this.backgroundVw.getBackground();
        final ObjectAnimator objectAnimatorOfInt = null;
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        if (colorDrawable != null) {
            objectAnimatorOfInt = ObjectAnimator.ofInt(colorDrawable, AnimUtils.ALPHA_PROPERTY_NAME, colorDrawable.getAlpha(), 0);
            objectAnimatorOfInt.setDuration(UPWARD_MOVEMENT_ANIMATION_DURATION_IN_MS);
        }
        this.mediaContainerVw.animate().scaleX(0.5f).scaleY(0.5f).translationY(-300.0f).alpha(0.5f).setDuration(UPWARD_MOVEMENT_ANIMATION_DURATION_IN_MS).withStartAction(new Runnable() { // from class: com.disney.wdpro.support.widget.video.SwipeToCloseHelper$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SwipeToCloseHelper.performUpwardMovement$lambda$15(objectAnimatorOfInt);
            }
        }).withEndAction(new Runnable() { // from class: com.disney.wdpro.support.widget.video.SwipeToCloseHelper$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SwipeToCloseHelper.performUpwardMovement$lambda$16(this.f$0);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void performUpwardMovement$lambda$15(ObjectAnimator objectAnimator) {
        if (objectAnimator != null) {
            objectAnimator.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void performUpwardMovement$lambda$16(SwipeToCloseHelper swipeToCloseHelper) {
        Intrinsics.checkNotNullParameter(swipeToCloseHelper, "this$0");
        swipeToCloseHelper.swipeCallback.onSwipeCompleted();
    }
}
