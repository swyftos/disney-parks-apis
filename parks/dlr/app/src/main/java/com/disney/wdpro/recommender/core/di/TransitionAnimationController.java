package com.disney.wdpro.recommender.core.di;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.fragments.LottieTransitionAnimationsFragment;
import com.disney.wdpro.recommender.services.model.AnimUtils;
import com.disney.wdpro.recommender.ui.utils.LockSwipeViewPager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0017JC\u0010\"\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\u001b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u001f\u0010\u0011\u001a\u00020\u00102\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010$¢\u0006\u0004\b\u0011\u0010&J\u001f\u0010\u0013\u001a\u00020\u00102\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010$¢\u0006\u0004\b\u0013\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u00100R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00101R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00102R\"\u00103\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0016\u00109\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010;R\u0016\u0010<\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\"\u0010=\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u00104\u001a\u0004\b>\u00106\"\u0004\b?\u00108R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010@R\u0016\u0010A\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010@R\u0016\u0010B\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010:R\u0016\u0010C\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010:R\u001e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010;R\u0016\u0010\u001f\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006I"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/TransitionAnimationController;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/fragments/LottieTransitionAnimationsFragment;", "lottieTransitionAnimationsFragment", "Lcom/disney/wdpro/recommender/ui/utils/LockSwipeViewPager;", "viewPager", "Landroid/widget/TextView;", "titleTextView", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/fragments/LottieTransitionAnimationsFragment;Lcom/disney/wdpro/recommender/ui/utils/LockSwipeViewPager;Landroid/widget/TextView;Lcom/disney/wdpro/analytics/o;)V", "Landroid/animation/ValueAnimator;", "animatedValue", "", "fadeOut", "(Landroid/animation/ValueAnimator;)V", "fadeIn", "fadeInFromBottom", "updateValue", "setProgStar", "()V", "setPage", "", "page", "", "isForward", "playOutro", "shouldFadeInFromBottom", "changeFromConflict", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "conflictFragment", "changePage", "(IZZZZLcom/disney/wdpro/recommender/core/RecommenderBaseFragment;)V", "Lkotlin/Function0;", "fadeOutCallback", "(Lkotlin/jvm/functions/Function0;)V", "fadeInCallback", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/recommender/core/fragments/LottieTransitionAnimationsFragment;", "getLottieTransitionAnimationsFragment", "()Lcom/disney/wdpro/recommender/core/fragments/LottieTransitionAnimationsFragment;", "Lcom/disney/wdpro/recommender/ui/utils/LockSwipeViewPager;", "getViewPager", "()Lcom/disney/wdpro/recommender/ui/utils/LockSwipeViewPager;", "Landroid/widget/TextView;", "Lcom/disney/wdpro/analytics/o;", "visitedPage", "I", "getVisitedPage", "()I", "setVisitedPage", "(I)V", "fadeOutAnimator", "Landroid/animation/ValueAnimator;", "Lkotlin/jvm/functions/Function0;", "fadeOutTransitionAnimator", "targetPage", "getTargetPage", "setTargetPage", "Z", "isProgStarSet", "fadeInAnimator", "fadeInFromBottomAnimator", "conflictFragmentRef", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "", "startViewPagerY", "F", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TransitionAnimationController {
    public static final int $stable = 8;
    private boolean changeFromConflict;

    @Nullable
    private RecommenderBaseFragment conflictFragmentRef;

    @NotNull
    private final Context context;

    @NotNull
    private final o crashHelper;

    @NotNull
    private ValueAnimator fadeInAnimator;

    @Nullable
    private Function0<Unit> fadeInCallback;

    @NotNull
    private ValueAnimator fadeInFromBottomAnimator;

    @NotNull
    private ValueAnimator fadeOutAnimator;

    @Nullable
    private Function0<Unit> fadeOutCallback;

    @NotNull
    private ValueAnimator fadeOutTransitionAnimator;
    private boolean isForward;
    private boolean isProgStarSet;

    @Nullable
    private final LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment;
    private float startViewPagerY;
    private int targetPage;

    @NotNull
    private final TextView titleTextView;

    @NotNull
    private final LockSwipeViewPager viewPager;
    private int visitedPage;

    public TransitionAnimationController(@NotNull Context context, @Nullable LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment, @NotNull LockSwipeViewPager lockSwipeViewPager, @NotNull TextView textView, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lockSwipeViewPager, "viewPager");
        Intrinsics.checkNotNullParameter(textView, "titleTextView");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.context = context;
        this.lottieTransitionAnimationsFragment = lottieTransitionAnimationsFragment;
        this.viewPager = lockSwipeViewPager;
        this.titleTextView = textView;
        this.crashHelper = oVar;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(AnimUtils.SCALE_DOWN, 1.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
        this.fadeOutAnimator = valueAnimatorOfFloat;
        this.isForward = true;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.recommender.core.di.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                TransitionAnimationController._init_$lambda$0(this.a, valueAnimator);
            }
        });
        this.fadeOutAnimator.setInterpolator(new LinearInterpolator());
        this.fadeOutAnimator.setDuration(400L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(AnimUtils.SCALE_DOWN, 1.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat2, "ofFloat(...)");
        this.fadeOutTransitionAnimator = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.recommender.core.di.g
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                TransitionAnimationController._init_$lambda$1(this.a, valueAnimator);
            }
        });
        this.fadeOutTransitionAnimator.setInterpolator(new LinearInterpolator());
        this.fadeOutTransitionAnimator.setDuration(2000L);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(AnimUtils.SCALE_DOWN, 1.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat3, "ofFloat(...)");
        this.fadeInAnimator = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.recommender.core.di.h
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                TransitionAnimationController._init_$lambda$2(this.a, valueAnimator);
            }
        });
        this.fadeInAnimator.setInterpolator(new LinearInterpolator());
        this.fadeInAnimator.setDuration(300L);
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(AnimUtils.SCALE_DOWN, 1.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat4, "ofFloat(...)");
        this.fadeInFromBottomAnimator = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.recommender.core.di.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                TransitionAnimationController._init_$lambda$3(this.a, valueAnimator);
            }
        });
        this.fadeInFromBottomAnimator.setInterpolator(new LinearInterpolator());
        this.fadeInFromBottomAnimator.setDuration(1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(TransitionAnimationController transitionAnimationController, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "anim");
        transitionAnimationController.fadeOut(valueAnimator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(TransitionAnimationController transitionAnimationController, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "animator");
        transitionAnimationController.updateValue(valueAnimator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(TransitionAnimationController transitionAnimationController, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "anim");
        transitionAnimationController.fadeIn(valueAnimator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$3(TransitionAnimationController transitionAnimationController, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "anim");
        transitionAnimationController.fadeInFromBottom(valueAnimator);
    }

    public static /* synthetic */ void changePage$default(TransitionAnimationController transitionAnimationController, int i, boolean z, boolean z2, boolean z3, boolean z4, RecommenderBaseFragment recommenderBaseFragment, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            z4 = false;
        }
        boolean z5 = z4;
        if ((i2 & 32) != 0) {
            recommenderBaseFragment = null;
        }
        transitionAnimationController.changePage(i, z, z2, z3, z5, recommenderBaseFragment);
    }

    private final void fadeIn(ValueAnimator animatedValue) {
        Function0<Unit> function0;
        Object animatedValue2 = animatedValue.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue2).floatValue();
        this.viewPager.setAlpha(fFloatValue);
        this.titleTextView.setAlpha(fFloatValue);
        if (fFloatValue < 1.0f || (function0 = this.fadeInCallback) == null) {
            return;
        }
        function0.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void fadeIn$default(TransitionAnimationController transitionAnimationController, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        transitionAnimationController.fadeIn((Function0<Unit>) function0);
    }

    private final void fadeInFromBottom(ValueAnimator animatedValue) {
        Object animatedValue2 = animatedValue.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue2).floatValue();
        this.viewPager.setAlpha(fFloatValue);
        this.titleTextView.setAlpha(fFloatValue);
        this.viewPager.setY(this.startViewPagerY + ((1.0f - fFloatValue) * 100.0f));
        if (fFloatValue >= 1.0f) {
            this.viewPager.setY(this.startViewPagerY);
            Function0<Unit> function0 = this.fadeInCallback;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    private final void fadeOut(ValueAnimator animatedValue) {
        Function0<Unit> function0;
        Object animatedValue2 = animatedValue.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue2).floatValue();
        float f = 1.0f - fFloatValue;
        this.viewPager.setAlpha(f);
        this.titleTextView.setAlpha(f);
        if (fFloatValue < 1.0f || (function0 = this.fadeOutCallback) == null) {
            return;
        }
        function0.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void fadeOut$default(TransitionAnimationController transitionAnimationController, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        transitionAnimationController.fadeOut((Function0<Unit>) function0);
    }

    private final void setPage() {
        try {
            this.viewPager.setCurrentItem(this.targetPage, false);
        } catch (IllegalArgumentException e) {
            this.crashHelper.recordHandledException(e);
        }
    }

    private final void setProgStar() {
        this.isProgStarSet = true;
        if (this.isForward) {
            LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment = this.lottieTransitionAnimationsFragment;
            if (lottieTransitionAnimationsFragment != null) {
                lottieTransitionAnimationsFragment.setProgStar(this.targetPage);
                return;
            }
            return;
        }
        LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment2 = this.lottieTransitionAnimationsFragment;
        if (lottieTransitionAnimationsFragment2 != null) {
            lottieTransitionAnimationsFragment2.setProgStar(this.targetPage + 1);
        }
    }

    private final void updateValue(ValueAnimator animatedValue) {
        RecommenderBaseFragment recommenderBaseFragment;
        View view;
        Object animatedValue2 = animatedValue.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue2).floatValue();
        float currentPlayTime = this.fadeOutTransitionAnimator.getCurrentPlayTime() / this.fadeOutTransitionAnimator.getDuration();
        if (!this.changeFromConflict || (recommenderBaseFragment = this.conflictFragmentRef) == null) {
            if (this.viewPager.getAlpha() > AnimUtils.SCALE_DOWN) {
                this.viewPager.setAlpha(1.0f - (currentPlayTime * 2.0f));
                this.titleTextView.setAlpha(this.viewPager.getAlpha());
            }
        } else if (recommenderBaseFragment != null && (view = recommenderBaseFragment.getView()) != null) {
            this.viewPager.setAlpha(AnimUtils.SCALE_DOWN);
            if (view.getAlpha() > AnimUtils.SCALE_DOWN) {
                view.setAlpha(1.0f - (currentPlayTime * 2.0f));
                this.titleTextView.setAlpha(view.getAlpha());
            }
        }
        if (!this.isProgStarSet && fFloatValue > 0.75f) {
            setProgStar();
        }
        if (fFloatValue >= 1.0f) {
            this.changeFromConflict = false;
            RecommenderBaseFragment recommenderBaseFragment2 = this.conflictFragmentRef;
            if (recommenderBaseFragment2 != null) {
                recommenderBaseFragment2.hideFragment();
            }
            this.conflictFragmentRef = null;
            setPage();
            this.fadeInAnimator.start();
        }
    }

    public final void changePage(int page, boolean isForward, boolean playOutro, boolean shouldFadeInFromBottom, boolean changeFromConflict, @Nullable RecommenderBaseFragment conflictFragment) {
        this.changeFromConflict = changeFromConflict;
        this.conflictFragmentRef = conflictFragment;
        this.isForward = isForward;
        if (this.fadeOutTransitionAnimator.isRunning()) {
            this.fadeOutTransitionAnimator.pause();
            setProgStar();
            setPage();
        }
        this.isProgStarSet = false;
        this.targetPage = page;
        this.fadeOutTransitionAnimator.setCurrentPlayTime(0L);
        if (!isForward) {
            this.fadeOutTransitionAnimator.setDuration(400L);
            this.fadeOutTransitionAnimator.start();
            this.isProgStarSet = true;
            LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment = this.lottieTransitionAnimationsFragment;
            if (lottieTransitionAnimationsFragment != null) {
                lottieTransitionAnimationsFragment.setProgStar(this.targetPage);
                return;
            }
            return;
        }
        setPage();
        if (shouldFadeInFromBottom) {
            this.startViewPagerY = this.viewPager.getY();
            this.fadeInFromBottomAnimator.setCurrentPlayTime(0L);
            this.fadeInFromBottomAnimator.setDuration(1000L);
            this.fadeInFromBottomAnimator.start();
            return;
        }
        LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment2 = this.lottieTransitionAnimationsFragment;
        if (lottieTransitionAnimationsFragment2 != null) {
            lottieTransitionAnimationsFragment2.setProgStar(this.targetPage);
        }
        if (changeFromConflict) {
            this.fadeOutTransitionAnimator.setCurrentPlayTime(0L);
            this.fadeOutTransitionAnimator.setDuration(400L);
            this.fadeOutTransitionAnimator.start();
        } else {
            this.fadeInAnimator.setCurrentPlayTime(0L);
            this.fadeInAnimator.setDuration(400L);
            this.fadeInAnimator.start();
        }
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    public final LottieTransitionAnimationsFragment getLottieTransitionAnimationsFragment() {
        return this.lottieTransitionAnimationsFragment;
    }

    public final int getTargetPage() {
        return this.targetPage;
    }

    @NotNull
    public final LockSwipeViewPager getViewPager() {
        return this.viewPager;
    }

    public final int getVisitedPage() {
        return this.visitedPage;
    }

    public final void setTargetPage(int i) {
        this.targetPage = i;
    }

    public final void setVisitedPage(int i) {
        this.visitedPage = i;
    }

    public final void fadeIn(@Nullable Function0<Unit> fadeInCallback) {
        this.fadeInCallback = fadeInCallback;
        this.fadeInAnimator.setCurrentPlayTime(0L);
        this.fadeInAnimator.start();
    }

    public final void fadeOut(@Nullable Function0<Unit> fadeOutCallback) {
        this.fadeOutCallback = fadeOutCallback;
        this.fadeOutAnimator.setCurrentPlayTime(0L);
        this.fadeOutAnimator.start();
    }
}
