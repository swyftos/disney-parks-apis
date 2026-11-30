package com.adobe.marketing.mobile.services.ui.message;

import androidx.compose.animation.ExitTransition;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceConstants;
import com.adobe.marketing.mobile.services.ui.message.mapping.MessageAnimationMapper;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GestureTracker.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\b\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\r\u0010\f\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\rJ%\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0013J\u0015\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/GestureTracker;", "", "defaultExitTransition", "Landroidx/compose/animation/ExitTransition;", "acceptedGestures", "", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageGesture;", "onGestureDetected", "Lkotlin/Function1;", "", "(Landroidx/compose/animation/ExitTransition;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)V", "currentExitTransition", "getExitTransition", "getExitTransition$core_phoneRelease", "onDragFinished", "x", "", "y", "velocity", "onDragFinished$core_phoneRelease", "onGesture", "gesture", "onGesture$core_phoneRelease", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class GestureTracker {
    private static final int DRAG_THRESHOLD_OFFSET = 400;
    private static final int DRAG_THRESHOLD_VELOCITY = 300;
    private static final String LOG_SOURCE = "GestureTracker";
    private final Set<InAppMessageSettings.MessageGesture> acceptedGestures;
    private ExitTransition currentExitTransition;
    private final Function1<InAppMessageSettings.MessageGesture, Unit> onGestureDetected;

    /* JADX WARN: Multi-variable type inference failed */
    public GestureTracker(ExitTransition exitTransition, Set<? extends InAppMessageSettings.MessageGesture> set, Function1<? super InAppMessageSettings.MessageGesture, Unit> function1) {
        Intrinsics.checkNotNullParameter(exitTransition, "defaultExitTransition");
        Intrinsics.checkNotNullParameter(set, "acceptedGestures");
        Intrinsics.checkNotNullParameter(function1, "onGestureDetected");
        this.acceptedGestures = set;
        this.onGestureDetected = function1;
        this.currentExitTransition = exitTransition;
    }

    public /* synthetic */ GestureTracker(ExitTransition exitTransition, Set set, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ExitTransition.Companion.getNone() : exitTransition, (i & 2) != 0 ? SetsKt.emptySet() : set, function1);
    }

    public final void onDragFinished$core_phoneRelease(float x, float y, float velocity) {
        InAppMessageSettings.MessageGesture messageGesture = null;
        if (Math.abs(x) > Math.abs(y)) {
            if (x > 0.0f && Math.abs(velocity) > 300.0f && Math.abs(x) > 400.0f) {
                messageGesture = InAppMessageSettings.MessageGesture.SWIPE_RIGHT;
            } else if (x < 0.0f && Math.abs(velocity) > 300.0f && Math.abs(x) > 400.0f) {
                messageGesture = InAppMessageSettings.MessageGesture.SWIPE_LEFT;
            }
        } else if (y > 0.0f && Math.abs(velocity) > 300.0f && Math.abs(y) > 400.0f) {
            messageGesture = InAppMessageSettings.MessageGesture.SWIPE_DOWN;
        } else if (y < 0.0f && Math.abs(velocity) > 300.0f && Math.abs(y) > 400.0f) {
            messageGesture = InAppMessageSettings.MessageGesture.SWIPE_UP;
        }
        if (messageGesture != null) {
            Log.trace(ServiceConstants.LOG_TAG, LOG_SOURCE, "Gesture detected: " + messageGesture + " with " + x + ", " + y + ", " + velocity, new Object[0]);
            onGesture$core_phoneRelease(messageGesture);
        }
    }

    public final void onGesture$core_phoneRelease(InAppMessageSettings.MessageGesture gesture) {
        Intrinsics.checkNotNullParameter(gesture, "gesture");
        Log.trace(ServiceConstants.LOG_TAG, LOG_SOURCE, "Gesture detected: " + gesture, new Object[0]);
        if (this.acceptedGestures.contains(gesture)) {
            this.currentExitTransition = MessageAnimationMapper.INSTANCE.getExitTransitionFor(gesture);
            this.onGestureDetected.invoke(gesture);
        }
    }

    /* JADX INFO: renamed from: getExitTransition$core_phoneRelease, reason: from getter */
    public final ExitTransition getCurrentExitTransition() {
        return this.currentExitTransition;
    }
}
