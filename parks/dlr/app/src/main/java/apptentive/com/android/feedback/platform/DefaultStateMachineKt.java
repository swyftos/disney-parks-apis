package apptentive.com.android.feedback.platform;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0004"}, d2 = {"isSDKLoading", "", "Lapptentive/com/android/feedback/platform/DefaultStateMachine;", "isSDKReady", "apptentive-feedback_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class DefaultStateMachineKt {
    public static final boolean isSDKLoading(@NotNull DefaultStateMachine defaultStateMachine) {
        Intrinsics.checkNotNullParameter(defaultStateMachine, "<this>");
        return defaultStateMachine.getLoadingState().contains(defaultStateMachine.getState());
    }

    public static final boolean isSDKReady(@NotNull DefaultStateMachine defaultStateMachine) {
        Intrinsics.checkNotNullParameter(defaultStateMachine, "<this>");
        return defaultStateMachine.getReadyState().contains(defaultStateMachine.getState());
    }
}
