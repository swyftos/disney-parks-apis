package apptentive.com.android.feedback.platform;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateMachine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\" \u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"defaultHandler", "Lkotlin/Function1;", "Lapptentive/com/android/feedback/platform/SDKEvent;", "", "getDefaultHandler", "()Lkotlin/jvm/functions/Function1;", "apptentive-feedback_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class StateMachineKt {
    private static final Function1<SDKEvent, Unit> defaultHandler = new Function1<SDKEvent, Unit>() { // from class: apptentive.com.android.feedback.platform.StateMachineKt$defaultHandler$1
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(SDKEvent sDKEvent) {
            Intrinsics.checkNotNullParameter(sDKEvent, "<anonymous parameter 0>");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SDKEvent sDKEvent) {
            invoke2(sDKEvent);
            return Unit.INSTANCE;
        }
    };

    public static final Function1<SDKEvent, Unit> getDefaultHandler() {
        return defaultHandler;
    }
}
