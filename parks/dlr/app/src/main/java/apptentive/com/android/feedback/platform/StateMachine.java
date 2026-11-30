package apptentive.com.android.feedback.platform;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001B(\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\nH\u0002J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0016\u001a\u00020\u0003H\u0002J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J)\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00032\u0017\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007H\u0016J\u0006\u0010\u001d\u001a\u00020\u0006R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lapptentive/com/android/feedback/platform/StateMachine;", "Lapptentive/com/android/feedback/platform/StateMachineDSL;", "initialState", "Lapptentive/com/android/feedback/platform/SDKState;", "initializer", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "(Lapptentive/com/android/feedback/platform/SDKState;Lkotlin/jvm/functions/Function1;)V", "currentRule", "Lapptentive/com/android/feedback/platform/StateRule;", "rules", "", "<set-?>", "state", "getState", "()Lapptentive/com/android/feedback/platform/SDKState;", "setState", "(Lapptentive/com/android/feedback/platform/SDKState;)V", "addRule", "rule", "findRule", "s", "onEvent", TextModalViewModel.CODE_POINT_EVENT, "Lapptentive/com/android/feedback/platform/SDKEvent;", "onState", "block", "Lapptentive/com/android/feedback/platform/StateRuleDSL;", "reset", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class StateMachine implements StateMachineDSL {

    @Nullable
    private StateRule currentRule;

    @NotNull
    private final SDKState initialState;

    @NotNull
    private final Function1<StateMachineDSL, Unit> initializer;

    @NotNull
    private final List<StateRule> rules;

    @NotNull
    private SDKState state;

    /* JADX WARN: Multi-variable type inference failed */
    public StateMachine(@NotNull SDKState sDKState, @NotNull Function1<? super StateMachineDSL, Unit> function1) {
        Intrinsics.checkNotNullParameter(sDKState, "initialState");
        Intrinsics.checkNotNullParameter(function1, "initializer");
        this.initialState = sDKState;
        this.initializer = function1;
        this.state = sDKState;
        this.rules = new ArrayList();
        function1.invoke(this);
    }

    private final void addRule(final StateRule rule) {
        CollectionsKt.removeAll(this.rules, new Function1<StateRule, Boolean>() { // from class: apptentive.com.android.feedback.platform.StateMachine.addRule.1
            {
                super(1);
            }

            @NotNull
            public final Boolean invoke(@NotNull StateRule stateRule) {
                Intrinsics.checkNotNullParameter(stateRule, "r");
                return Boolean.valueOf(stateRule.getState() == rule.getState());
            }
        });
        this.rules.add(rule);
    }

    private final StateRule findRule(SDKState s) {
        Object next;
        Iterator<T> it = this.rules.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((StateRule) next).getState() == s) {
                return (StateRule) next;
            }
        }
        next = null;
        return (StateRule) next;
    }

    @NotNull
    public final SDKState getState() {
        return this.state;
    }

    public void onEvent(@NotNull SDKEvent event) {
        Object next;
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        StateRule stateRuleFindRule = this.currentRule;
        if (stateRuleFindRule == null) {
            stateRuleFindRule = findRule(this.state);
        }
        if (stateRuleFindRule != null) {
            Iterator<T> it = stateRuleFindRule.getTransitions().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Transition) next).getEvent(), event.getName()));
            Transition transition = (Transition) next;
            if (transition != null) {
                transition.getHandler().invoke(event);
                SDKState next2 = transition.getNext();
                this.state = next2;
                StateRule stateRuleFindRule2 = findRule(next2);
                if (stateRuleFindRule2 != null) {
                    stateRuleFindRule2.getInitHandler().invoke(event);
                    this.currentRule = stateRuleFindRule2;
                }
            }
        }
    }

    @Override // apptentive.com.android.feedback.platform.StateMachineDSL
    public void onState(@NotNull SDKState state, @NotNull Function1<? super StateRuleDSL, Unit> block) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(block, "block");
        StateRuleDSL stateRuleDSL = new StateRuleDSL(state);
        block.invoke(stateRuleDSL);
        addRule(stateRuleDSL.rule());
    }

    public final void reset() {
        this.state = this.initialState;
        this.currentRule = null;
    }

    protected final void setState(@NotNull SDKState sDKState) {
        Intrinsics.checkNotNullParameter(sDKState, "<set-?>");
        this.state = sDKState;
    }

    public /* synthetic */ StateMachine(SDKState sDKState, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sDKState, (i & 2) != 0 ? new Function1<StateMachineDSL, Unit>() { // from class: apptentive.com.android.feedback.platform.StateMachine.1
            public final void invoke(@NotNull StateMachineDSL stateMachineDSL) {
                Intrinsics.checkNotNullParameter(stateMachineDSL, "$this$null");
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((StateMachineDSL) obj);
                return Unit.INSTANCE;
            }
        } : function1);
    }
}
