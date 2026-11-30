package apptentive.com.android.feedback.platform;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lapptentive/com/android/feedback/platform/StateRule;", "", "state", "Lapptentive/com/android/feedback/platform/SDKState;", "initHandler", "Lkotlin/Function1;", "Lapptentive/com/android/feedback/platform/SDKEvent;", "", "transitions", "", "Lapptentive/com/android/feedback/platform/Transition;", "(Lapptentive/com/android/feedback/platform/SDKState;Lkotlin/jvm/functions/Function1;Ljava/util/List;)V", "getInitHandler", "()Lkotlin/jvm/functions/Function1;", "getState", "()Lapptentive/com/android/feedback/platform/SDKState;", "getTransitions", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class StateRule {

    @NotNull
    private final Function1<SDKEvent, Unit> initHandler;

    @NotNull
    private final SDKState state;

    @NotNull
    private final List<Transition> transitions;

    /* JADX WARN: Multi-variable type inference failed */
    public StateRule(@NotNull SDKState sDKState, @NotNull Function1<? super SDKEvent, Unit> function1, @NotNull List<Transition> list) {
        Intrinsics.checkNotNullParameter(sDKState, "state");
        Intrinsics.checkNotNullParameter(function1, "initHandler");
        Intrinsics.checkNotNullParameter(list, "transitions");
        this.state = sDKState;
        this.initHandler = function1;
        this.transitions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StateRule copy$default(StateRule stateRule, SDKState sDKState, Function1 function1, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            sDKState = stateRule.state;
        }
        if ((i & 2) != 0) {
            function1 = stateRule.initHandler;
        }
        if ((i & 4) != 0) {
            list = stateRule.transitions;
        }
        return stateRule.copy(sDKState, function1, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SDKState getState() {
        return this.state;
    }

    @NotNull
    public final Function1<SDKEvent, Unit> component2() {
        return this.initHandler;
    }

    @NotNull
    public final List<Transition> component3() {
        return this.transitions;
    }

    @NotNull
    public final StateRule copy(@NotNull SDKState state, @NotNull Function1<? super SDKEvent, Unit> initHandler, @NotNull List<Transition> transitions) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(initHandler, "initHandler");
        Intrinsics.checkNotNullParameter(transitions, "transitions");
        return new StateRule(state, initHandler, transitions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StateRule)) {
            return false;
        }
        StateRule stateRule = (StateRule) other;
        return this.state == stateRule.state && Intrinsics.areEqual(this.initHandler, stateRule.initHandler) && Intrinsics.areEqual(this.transitions, stateRule.transitions);
    }

    @NotNull
    public final Function1<SDKEvent, Unit> getInitHandler() {
        return this.initHandler;
    }

    @NotNull
    public final SDKState getState() {
        return this.state;
    }

    @NotNull
    public final List<Transition> getTransitions() {
        return this.transitions;
    }

    public int hashCode() {
        return (((this.state.hashCode() * 31) + this.initHandler.hashCode()) * 31) + this.transitions.hashCode();
    }

    @NotNull
    public String toString() {
        return "StateRule(state=" + this.state + ", initHandler=" + this.initHandler + ", transitions=" + this.transitions + ')';
    }
}
