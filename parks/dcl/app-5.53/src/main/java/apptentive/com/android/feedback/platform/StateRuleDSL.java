package apptentive.com.android.feedback.platform;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateMachine.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000bH\u0002J\u001a\u0010\u000e\u001a\u00020\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b0\u0006J\u0006\u0010\u0010\u001a\u00020\u0011J,\u0010\r\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lapptentive/com/android/feedback/platform/StateRuleDSL;", "", "state", "Lapptentive/com/android/feedback/platform/SDKState;", "(Lapptentive/com/android/feedback/platform/SDKState;)V", "initHandler", "Lkotlin/Function1;", "Lapptentive/com/android/feedback/platform/SDKEvent;", "", "transitions", "", "Lapptentive/com/android/feedback/platform/Transition;", "addTransition", "transition", "initState", "block", "rule", "Lapptentive/com/android/feedback/platform/StateRule;", TextModalViewModel.CODE_POINT_EVENT, "", "next", "handler", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class StateRuleDSL {
    private Function1<? super SDKEvent, Unit> initHandler;
    private SDKState state;
    private List<Transition> transitions;

    public StateRuleDSL(SDKState sDKState) {
        Intrinsics.checkNotNullParameter(sDKState, "state");
        this.state = sDKState;
        this.initHandler = StateMachineKt.getDefaultHandler();
        this.transitions = CollectionsKt.emptyList();
    }

    public final void initState(Function1<Object, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.initHandler = block;
    }

    private final void addTransition(Transition transition) {
        List<Transition> list = this.transitions;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((Transition) obj).getEvent(), transition.getEvent())) {
                arrayList.add(obj);
            }
        }
        this.transitions = CollectionsKt.plus(arrayList, CollectionsKt.listOf(transition));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void transition$default(StateRuleDSL stateRuleDSL, String str, SDKState sDKState, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transition");
        }
        if ((i & 4) != 0) {
            function1 = StateMachineKt.getDefaultHandler();
        }
        stateRuleDSL.transition(str, sDKState, function1);
    }

    public final void transition(String event, SDKState next, Function1<? super SDKEvent, Unit> handler) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(handler, "handler");
        addTransition(new Transition(event, next, handler));
    }

    public final StateRule rule() {
        return new StateRule(this.state, this.initHandler, this.transitions);
    }
}
