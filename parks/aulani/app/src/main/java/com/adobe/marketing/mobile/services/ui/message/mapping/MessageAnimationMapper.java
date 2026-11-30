package com.adobe.marketing.mobile.services.ui.message.mapping;

import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageSettings;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageAnimationMapper.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/mapping/MessageAnimationMapper;", "", "()V", "DEFAULT_ANIMATION_DURATION_MS", "", "enterAnimationMap", "", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAnimation;", "Landroidx/compose/animation/EnterTransition;", "exitAnimationMap", "Landroidx/compose/animation/ExitTransition;", "gestureAnimationMap", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture;", "getEnterTransitionFor", "animation", "getExitTransitionFor", "gesture", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class MessageAnimationMapper {
    private static final int DEFAULT_ANIMATION_DURATION_MS = 300;
    public static final MessageAnimationMapper INSTANCE = new MessageAnimationMapper();
    private static final Map<InAppMessageSettings.MessageAnimation, EnterTransition> enterAnimationMap = MapsKt.mapOf(new Pair[]{TuplesKt.to(InAppMessageSettings.MessageAnimation.LEFT, EnterExitTransitionKt.slideInHorizontally(AnimationSpecKt.tween$default(300, 0, (Easing) null, 6, (Object) null), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$enterAnimationMap$1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(-i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageAnimation.RIGHT, EnterExitTransitionKt.slideInHorizontally(AnimationSpecKt.tween$default(300, 0, (Easing) null, 6, (Object) null), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$enterAnimationMap$2
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageAnimation.TOP, EnterExitTransitionKt.slideInVertically(AnimationSpecKt.tween$default(300, 0, (Easing) null, 6, (Object) null), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$enterAnimationMap$3
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(-i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageAnimation.BOTTOM, EnterExitTransitionKt.slideInVertically(AnimationSpecKt.tween$default(300, 0, (Easing) null, 6, (Object) null), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$enterAnimationMap$4
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageAnimation.FADE, EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(300, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null))});
    private static final Map<InAppMessageSettings.MessageAnimation, ExitTransition> exitAnimationMap = MapsKt.mapOf(new Pair[]{TuplesKt.to(InAppMessageSettings.MessageAnimation.LEFT, EnterExitTransitionKt.slideOutHorizontally(AnimationSpecKt.tween$default(300, 0, (Easing) null, 6, (Object) null), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$exitAnimationMap$1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(-i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageAnimation.RIGHT, EnterExitTransitionKt.slideOutHorizontally(AnimationSpecKt.tween$default(300, 0, (Easing) null, 6, (Object) null), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$exitAnimationMap$2
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageAnimation.TOP, EnterExitTransitionKt.slideOutVertically(AnimationSpecKt.tween$default(300, 0, (Easing) null, 6, (Object) null), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$exitAnimationMap$3
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(-i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageAnimation.BOTTOM, EnterExitTransitionKt.slideOutVertically(AnimationSpecKt.tween$default(300, 0, (Easing) null, 6, (Object) null), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$exitAnimationMap$4
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageAnimation.FADE, EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(300, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null))});
    private static final Map<InAppMessageSettings.MessageGesture, ExitTransition> gestureAnimationMap = MapsKt.mapOf(new Pair[]{TuplesKt.to(InAppMessageSettings.MessageGesture.SWIPE_UP, EnterExitTransitionKt.slideOutVertically(AnimationSpecKt.tween$default(300, 0, (Easing) null, 6, (Object) null), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$gestureAnimationMap$1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(-i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageGesture.SWIPE_DOWN, EnterExitTransitionKt.slideOutVertically(AnimationSpecKt.tween$default(300, 0, (Easing) null, 6, (Object) null), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$gestureAnimationMap$2
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageGesture.SWIPE_LEFT, EnterExitTransitionKt.slideOutHorizontally(AnimationSpecKt.tween$default(300, 0, (Easing) null, 6, (Object) null), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$gestureAnimationMap$3
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(-i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageGesture.SWIPE_RIGHT, EnterExitTransitionKt.slideOutHorizontally(AnimationSpecKt.tween$default(300, 0, (Easing) null, 6, (Object) null), new Function1<Integer, Integer>() { // from class: com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper$gestureAnimationMap$4
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(i);
        }
    })), TuplesKt.to(InAppMessageSettings.MessageGesture.TAP_BACKGROUND, EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(300, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null))});

    private MessageAnimationMapper() {
    }

    public final EnterTransition getEnterTransitionFor(InAppMessageSettings.MessageAnimation animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        EnterTransition enterTransition = enterAnimationMap.get(animation);
        return enterTransition == null ? EnterTransition.Companion.getNone() : enterTransition;
    }

    public final ExitTransition getExitTransitionFor(InAppMessageSettings.MessageAnimation animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ExitTransition exitTransition = exitAnimationMap.get(animation);
        return exitTransition == null ? ExitTransition.Companion.getNone() : exitTransition;
    }

    public final ExitTransition getExitTransitionFor(InAppMessageSettings.MessageGesture gesture) {
        Intrinsics.checkNotNullParameter(gesture, "gesture");
        ExitTransition exitTransition = gestureAnimationMap.get(gesture);
        return exitTransition == null ? ExitTransition.Companion.getNone() : exitTransition;
    }
}
