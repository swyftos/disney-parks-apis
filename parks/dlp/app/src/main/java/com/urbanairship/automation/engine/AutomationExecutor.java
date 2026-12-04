package com.urbanairship.automation.engine;

import androidx.annotation.MainThread;
import com.urbanairship.UALog;
import com.urbanairship.automation.AutomationSchedule;
import com.urbanairship.automation.AutomationScheduleKt;
import com.urbanairship.automation.limits.FrequencyChecker;
import com.urbanairship.automation.remotedata.AutomationRemoteDataAccess;
import com.urbanairship.iam.PreparedInAppMessageData;
import com.urbanairship.json.JsonValue;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0097@¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/urbanairship/automation/engine/AutomationExecutor;", "Lcom/urbanairship/automation/engine/AutomationExecutorInterface;", "actionExecutor", "Lcom/urbanairship/automation/engine/AutomationExecutorDelegate;", "Lcom/urbanairship/json/JsonValue;", "messageExecutor", "Lcom/urbanairship/iam/PreparedInAppMessageData;", "remoteDataAccess", "Lcom/urbanairship/automation/remotedata/AutomationRemoteDataAccess;", "(Lcom/urbanairship/automation/engine/AutomationExecutorDelegate;Lcom/urbanairship/automation/engine/AutomationExecutorDelegate;Lcom/urbanairship/automation/remotedata/AutomationRemoteDataAccess;)V", "execute", "Lcom/urbanairship/automation/engine/ScheduleExecuteResult;", "preparedSchedule", "Lcom/urbanairship/automation/engine/PreparedSchedule;", "(Lcom/urbanairship/automation/engine/PreparedSchedule;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "interrupted", "Lcom/urbanairship/automation/engine/InterruptedBehavior;", "schedule", "Lcom/urbanairship/automation/AutomationSchedule;", "preparedScheduleInfo", "Lcom/urbanairship/automation/engine/PreparedScheduleInfo;", "(Lcom/urbanairship/automation/AutomationSchedule;Lcom/urbanairship/automation/engine/PreparedScheduleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isReady", "Lcom/urbanairship/automation/engine/ScheduleReadyResult;", "isValid", "", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AutomationExecutor implements AutomationExecutorInterface {
    private final AutomationExecutorDelegate actionExecutor;
    private final AutomationExecutorDelegate messageExecutor;
    private final AutomationRemoteDataAccess remoteDataAccess;

    /* JADX INFO: renamed from: com.urbanairship.automation.engine.AutomationExecutor$execute$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AutomationExecutor.this.execute(null, this);
        }
    }

    public AutomationExecutor(@NotNull AutomationExecutorDelegate<JsonValue> automationExecutorDelegate, @NotNull AutomationExecutorDelegate<PreparedInAppMessageData> automationExecutorDelegate2, @NotNull AutomationRemoteDataAccess automationRemoteDataAccess) {
        Intrinsics.checkNotNullParameter(automationExecutorDelegate, "actionExecutor");
        Intrinsics.checkNotNullParameter(automationExecutorDelegate2, "messageExecutor");
        Intrinsics.checkNotNullParameter(automationRemoteDataAccess, "remoteDataAccess");
        this.actionExecutor = automationExecutorDelegate;
        this.messageExecutor = automationExecutorDelegate2;
        this.remoteDataAccess = automationRemoteDataAccess;
    }

    @Override // com.urbanairship.automation.engine.AutomationExecutorInterface
    public boolean isValid(@NotNull AutomationSchedule schedule) {
        Intrinsics.checkNotNullParameter(schedule, "schedule");
        return this.remoteDataAccess.isCurrent(schedule);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.urbanairship.automation.engine.AutomationExecutorInterface
    @NotNull
    public ScheduleReadyResult isReady(@NotNull PreparedSchedule preparedSchedule) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(preparedSchedule, "preparedSchedule");
        FrequencyChecker frequencyChecker$urbanairship_automation_release = preparedSchedule.getFrequencyChecker$urbanairship_automation_release();
        if (frequencyChecker$urbanairship_automation_release != null && !frequencyChecker$urbanairship_automation_release.checkAndIncrement()) {
            return ScheduleReadyResult.SKIP;
        }
        PreparedScheduleData data$urbanairship_automation_release = preparedSchedule.getData$urbanairship_automation_release();
        if (data$urbanairship_automation_release instanceof PreparedScheduleData.Action) {
            return this.actionExecutor.isReady(((PreparedScheduleData.Action) preparedSchedule.getData$urbanairship_automation_release()).getJson(), preparedSchedule.getInfo$urbanairship_automation_release());
        }
        if (data$urbanairship_automation_release instanceof PreparedScheduleData.InAppMessage) {
            return this.messageExecutor.isReady(((PreparedScheduleData.InAppMessage) preparedSchedule.getData$urbanairship_automation_release()).getMessage(), preparedSchedule.getInfo$urbanairship_automation_release());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.urbanairship.automation.engine.AutomationExecutorInterface
    @MainThread
    @Nullable
    public Object execute(@NotNull final PreparedSchedule preparedSchedule, @NotNull Continuation<? super ScheduleExecuteResult> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objExecute = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    ResultKt.throwOnFailure(objExecute);
                    return (ScheduleExecuteResult) objExecute;
                }
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objExecute);
                return (ScheduleExecuteResult) objExecute;
            }
            ResultKt.throwOnFailure(objExecute);
            PreparedScheduleData data$urbanairship_automation_release = preparedSchedule.getData$urbanairship_automation_release();
            if (data$urbanairship_automation_release instanceof PreparedScheduleData.Action) {
                AutomationExecutorDelegate automationExecutorDelegate = this.actionExecutor;
                JsonValue json = ((PreparedScheduleData.Action) preparedSchedule.getData$urbanairship_automation_release()).getJson();
                PreparedScheduleInfo info$urbanairship_automation_release = preparedSchedule.getInfo$urbanairship_automation_release();
                anonymousClass1.L$0 = preparedSchedule;
                anonymousClass1.label = 1;
                objExecute = automationExecutorDelegate.execute(json, info$urbanairship_automation_release, anonymousClass1);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (ScheduleExecuteResult) objExecute;
            }
            if (!(data$urbanairship_automation_release instanceof PreparedScheduleData.InAppMessage)) {
                throw new NoWhenBranchMatchedException();
            }
            AutomationExecutorDelegate automationExecutorDelegate2 = this.messageExecutor;
            PreparedInAppMessageData message = ((PreparedScheduleData.InAppMessage) preparedSchedule.getData$urbanairship_automation_release()).getMessage();
            PreparedScheduleInfo info$urbanairship_automation_release2 = preparedSchedule.getInfo$urbanairship_automation_release();
            anonymousClass1.L$0 = preparedSchedule;
            anonymousClass1.label = 2;
            objExecute = automationExecutorDelegate2.execute(message, info$urbanairship_automation_release2, anonymousClass1);
            if (objExecute == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (ScheduleExecuteResult) objExecute;
        } catch (Exception e) {
            UALog.e(e, new Function0() { // from class: com.urbanairship.automation.engine.AutomationExecutor.execute.2
                {
                    super(0);
                }

                public final String invoke() {
                    return "Failed to execute automation: " + preparedSchedule.getInfo$urbanairship_automation_release().getScheduleId$urbanairship_automation_release();
                }
            });
            return ScheduleExecuteResult.RETRY;
        }
    }

    @Override // com.urbanairship.automation.engine.AutomationExecutorInterface
    @Nullable
    public Object interrupted(@NotNull AutomationSchedule automationSchedule, @NotNull PreparedScheduleInfo preparedScheduleInfo, @NotNull Continuation<? super InterruptedBehavior> continuation) {
        if (AutomationScheduleKt.isInAppMessageType(automationSchedule)) {
            return this.messageExecutor.interrupted(automationSchedule, preparedScheduleInfo, continuation);
        }
        return this.actionExecutor.interrupted(automationSchedule, preparedScheduleInfo, continuation);
    }
}
