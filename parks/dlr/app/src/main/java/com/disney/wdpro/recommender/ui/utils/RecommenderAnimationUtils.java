package com.disney.wdpro.recommender.ui.utils;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/recommender/ui/utils/RecommenderAnimationUtils;", "", "<init>", "()V", "Companion", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderAnimationUtils {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ2\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u000eJ\u0016\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/recommender/ui/utils/RecommenderAnimationUtils$Companion;", "", "<init>", "()V", "startAnimationReversed", "", "view", "Landroid/view/View;", "animation", "Landroid/view/animation/Animation;", "quickRightToLeftSlideIn", "Landroid/animation/AnimatorSet;", "container", "startDelay", "", "slideDistanceBuffer", "", "slideDuration", "fadingLeftSlideIn", "fadingRightSlideIn", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRecommenderAnimationUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderAnimationUtils.kt\ncom/disney/wdpro/recommender/ui/utils/RecommenderAnimationUtils$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n1869#2,2:59\n1869#2,2:61\n*S KotlinDebug\n*F\n+ 1 RecommenderAnimationUtils.kt\ncom/disney/wdpro/recommender/ui/utils/RecommenderAnimationUtils$Companion\n*L\n40#1:59,2\n50#1:61,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ AnimatorSet quickRightToLeftSlideIn$default(Companion companion, View view, View view2, long j, float f, long j2, int i, Object obj) {
            if ((i & 8) != 0) {
                f = 10.0f;
            }
            return companion.quickRightToLeftSlideIn(view, view2, j, f, (i & 16) != 0 ? 400L : j2);
        }

        @NotNull
        public final AnimatorSet fadingLeftSlideIn(@NotNull View view, long startDelay) {
            Intrinsics.checkNotNullParameter(view, "view");
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(view.getContext(), R.animator.element_fading_slide_in_left);
            Intrinsics.checkNotNull(animatorLoadAnimator, "null cannot be cast to non-null type android.animation.AnimatorSet");
            AnimatorSet animatorSet = (AnimatorSet) animatorLoadAnimator;
            animatorSet.setTarget(view);
            ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
            Intrinsics.checkNotNullExpressionValue(childAnimations, "getChildAnimations(...)");
            Iterator<T> it = childAnimations.iterator();
            while (it.hasNext()) {
                ((Animator) it.next()).setStartDelay(startDelay);
            }
            return animatorSet;
        }

        @NotNull
        public final AnimatorSet fadingRightSlideIn(@NotNull View view, long startDelay) {
            Intrinsics.checkNotNullParameter(view, "view");
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(view.getContext(), R.animator.element_fading_slide_in_right);
            Intrinsics.checkNotNull(animatorLoadAnimator, "null cannot be cast to non-null type android.animation.AnimatorSet");
            AnimatorSet animatorSet = (AnimatorSet) animatorLoadAnimator;
            animatorSet.setTarget(view);
            ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
            Intrinsics.checkNotNullExpressionValue(childAnimations, "getChildAnimations(...)");
            Iterator<T> it = childAnimations.iterator();
            while (it.hasNext()) {
                ((Animator) it.next()).setStartDelay(startDelay);
            }
            return animatorSet;
        }

        @NotNull
        public final AnimatorSet quickRightToLeftSlideIn(@NotNull View container, @NotNull View view, long startDelay, float slideDistanceBuffer, long slideDuration) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(view, "view");
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", container.getWidth() + slideDistanceBuffer, 0.0f);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfFloat.setDuration(slideDuration);
            objectAnimatorOfFloat.setStartDelay(startDelay);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfFloat2.setDuration(10L);
            objectAnimatorOfFloat2.setStartDelay(startDelay);
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setTarget(view);
            return animatorSet;
        }

        public final void startAnimationReversed(@NotNull View view, @NotNull Animation animation) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(animation, "animation");
            view.startAnimation(animation);
            animation.setInterpolator(new ReverseInterpolator());
        }

        private Companion() {
        }
    }
}
