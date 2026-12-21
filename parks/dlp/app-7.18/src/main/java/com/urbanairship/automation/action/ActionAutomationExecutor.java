package com.urbanairship.automation.action;

import com.urbanairship.actions.ActionRunRequestExtender;
import com.urbanairship.actions.ActionRunner;
import com.urbanairship.actions.ActionRunnerKt;
import com.urbanairship.actions.DefaultActionRunner;
import com.urbanairship.android.layout.environment.ThomasState;
import com.urbanairship.automation.AutomationSchedule;
import com.urbanairship.automation.engine.AutomationExecutorDelegate;
import com.urbanairship.automation.engine.InterruptedBehavior;
import com.urbanairship.automation.engine.PreparedScheduleInfo;
import com.urbanairship.automation.engine.ScheduleExecuteResult;
import com.urbanairship.automation.engine.ScheduleReadyResult;
import com.urbanairship.json.JsonValue;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/urbanairship/automation/action/ActionAutomationExecutor;", "Lcom/urbanairship/automation/engine/AutomationExecutorDelegate;", "Lcom/urbanairship/json/JsonValue;", "actionRunner", "Lcom/urbanairship/actions/ActionRunner;", "(Lcom/urbanairship/actions/ActionRunner;)V", "getActionRunner", "()Lcom/urbanairship/actions/ActionRunner;", "execute", "Lcom/urbanairship/automation/engine/ScheduleExecuteResult;", ThomasState.DATA, "preparedScheduleInfo", "Lcom/urbanairship/automation/engine/PreparedScheduleInfo;", "(Lcom/urbanairship/json/JsonValue;Lcom/urbanairship/automation/engine/PreparedScheduleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "interrupted", "Lcom/urbanairship/automation/engine/InterruptedBehavior;", "schedule", "Lcom/urbanairship/automation/AutomationSchedule;", "(Lcom/urbanairship/automation/AutomationSchedule;Lcom/urbanairship/automation/engine/PreparedScheduleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isReady", "Lcom/urbanairship/automation/engine/ScheduleReadyResult;", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ActionAutomationExecutor implements AutomationExecutorDelegate<JsonValue> {
    private final ActionRunner actionRunner;

    /* JADX INFO: renamed from: com.urbanairship.automation.action.ActionAutomationExecutor$execute$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return ActionAutomationExecutor.this.execute2((JsonValue) null, (PreparedScheduleInfo) null, (Continuation<? super ScheduleExecuteResult>) this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActionAutomationExecutor() {
        ActionRunner actionRunner = null;
        this(actionRunner, 1, actionRunner);
    }

    public ActionAutomationExecutor(@NotNull ActionRunner actionRunner) {
        Intrinsics.checkNotNullParameter(actionRunner, "actionRunner");
        this.actionRunner = actionRunner;
    }

    public /* synthetic */ ActionAutomationExecutor(ActionRunner actionRunner, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? DefaultActionRunner.INSTANCE : actionRunner);
    }

    @Override // com.urbanairship.automation.engine.AutomationExecutorDelegate
    public /* bridge */ /* synthetic */ Object execute(JsonValue jsonValue, PreparedScheduleInfo preparedScheduleInfo, Continuation continuation) {
        return execute2(jsonValue, preparedScheduleInfo, (Continuation<? super ScheduleExecuteResult>) continuation);
    }

    @NotNull
    public final ActionRunner getActionRunner() {
        return this.actionRunner;
    }

    @Override // com.urbanairship.automation.engine.AutomationExecutorDelegate
    @NotNull
    public ScheduleReadyResult isReady(@NotNull JsonValue data, @NotNull PreparedScheduleInfo preparedScheduleInfo) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(preparedScheduleInfo, "preparedScheduleInfo");
        return ScheduleReadyResult.READY;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    /* JADX INFO: renamed from: execute, reason: avoid collision after fix types in other method */
    public Object execute2(@NotNull JsonValue jsonValue, @NotNull PreparedScheduleInfo preparedScheduleInfo, @NotNull Continuation<? super ScheduleExecuteResult> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!preparedScheduleInfo.getAdditionalAudienceCheckResult$urbanairship_automation_release()) {
                return ScheduleExecuteResult.FINISHED;
            }
            ActionRunner actionRunner = this.actionRunner;
            Map<String, JsonValue> map = jsonValue.optMap().getMap();
            Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
            Integer numBoxInt = Boxing.boxInt(6);
            anonymousClass2.label = 1;
            if (ActionRunnerKt.runSuspending$default(actionRunner, map, numBoxInt, (ActionRunRequestExtender) null, anonymousClass2, 4, (Object) null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return ScheduleExecuteResult.FINISHED;
    }

    @Override // com.urbanairship.automation.engine.AutomationExecutorDelegate
    @Nullable
    public Object interrupted(@NotNull AutomationSchedule automationSchedule, @NotNull PreparedScheduleInfo preparedScheduleInfo, @NotNull Continuation<? super InterruptedBehavior> continuation) {
        return InterruptedBehavior.RETRY;
    }
}
