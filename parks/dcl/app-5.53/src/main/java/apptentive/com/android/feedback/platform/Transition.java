package apptentive.com.android.feedback.platform;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateMachine.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/platform/Transition;", "", TextModalViewModel.CODE_POINT_EVENT, "", "next", "Lapptentive/com/android/feedback/platform/SDKState;", "handler", "Lkotlin/Function1;", "Lapptentive/com/android/feedback/platform/SDKEvent;", "", "(Ljava/lang/String;Lapptentive/com/android/feedback/platform/SDKState;Lkotlin/jvm/functions/Function1;)V", "getEvent", "()Ljava/lang/String;", "getHandler", "()Lkotlin/jvm/functions/Function1;", "getNext", "()Lapptentive/com/android/feedback/platform/SDKState;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Transition {
    private final String event;
    private final Function1<SDKEvent, Unit> handler;
    private final SDKState next;

    /* JADX WARN: Multi-variable type inference failed */
    public Transition(String str, SDKState sDKState, Function1<? super SDKEvent, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, TextModalViewModel.CODE_POINT_EVENT);
        Intrinsics.checkNotNullParameter(sDKState, "next");
        Intrinsics.checkNotNullParameter(function1, "handler");
        this.event = str;
        this.next = sDKState;
        this.handler = function1;
    }

    public final String getEvent() {
        return this.event;
    }

    public final Function1<SDKEvent, Unit> getHandler() {
        return this.handler;
    }

    public final SDKState getNext() {
        return this.next;
    }
}
