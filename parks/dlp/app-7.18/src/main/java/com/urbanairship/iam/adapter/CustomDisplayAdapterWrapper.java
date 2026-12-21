package com.urbanairship.iam.adapter;

import android.content.Context;
import com.urbanairship.app.GlobalActivityMonitor;
import com.urbanairship.iam.analytics.InAppMessageAnalyticsInterface;
import com.urbanairship.iam.analytics.events.InAppDisplayEvent;
import com.urbanairship.iam.analytics.events.InAppResolutionEvent;
import com.urbanairship.iam.info.InAppMessageButtonInfo;
import com.urbanairship.util.timer.ActiveTimer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/urbanairship/iam/adapter/CustomDisplayAdapterWrapper;", "Lcom/urbanairship/iam/adapter/DisplayAdapter;", "adapter", "Lcom/urbanairship/iam/adapter/CustomDisplayAdapter;", "(Lcom/urbanairship/iam/adapter/CustomDisplayAdapter;)V", "getAdapter", "()Lcom/urbanairship/iam/adapter/CustomDisplayAdapter;", "isReady", "Lkotlinx/coroutines/flow/StateFlow;", "", "()Lkotlinx/coroutines/flow/StateFlow;", "display", "Lcom/urbanairship/iam/adapter/DisplayResult;", "context", "Landroid/content/Context;", "analytics", "Lcom/urbanairship/iam/analytics/InAppMessageAnalyticsInterface;", "(Landroid/content/Context;Lcom/urbanairship/iam/analytics/InAppMessageAnalyticsInterface;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CustomDisplayAdapterWrapper implements DisplayAdapter {
    private final CustomDisplayAdapter adapter;

    /* JADX INFO: renamed from: com.urbanairship.iam.adapter.CustomDisplayAdapterWrapper$display$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return CustomDisplayAdapterWrapper.this.display(null, null, this);
        }
    }

    public CustomDisplayAdapterWrapper(@NotNull CustomDisplayAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.adapter = adapter;
    }

    @NotNull
    public final CustomDisplayAdapter getAdapter() {
        return this.adapter;
    }

    @Override // com.urbanairship.iam.adapter.DisplayAdapter
    @NotNull
    public StateFlow<Boolean> isReady() {
        CustomDisplayAdapter customDisplayAdapter = this.adapter;
        if (customDisplayAdapter instanceof CustomDisplayAdapter.CallbackAdapter) {
            return FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(Boolean.TRUE));
        }
        if (customDisplayAdapter instanceof CustomDisplayAdapter.SuspendingAdapter) {
            return ((CustomDisplayAdapter.SuspendingAdapter) customDisplayAdapter).isReady();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.urbanairship.iam.adapter.DisplayAdapter
    @Nullable
    public Object display(@NotNull Context context, @NotNull InAppMessageAnalyticsInterface inAppMessageAnalyticsInterface, @NotNull Continuation<? super DisplayResult> continuation) {
        AnonymousClass1 anonymousClass1;
        ActiveTimer activeTimer;
        CustomDisplayResolution customDisplayResolution;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            inAppMessageAnalyticsInterface.recordEvent(new InAppDisplayEvent(), null);
            ActiveTimer activeTimer2 = new ActiveTimer(GlobalActivityMonitor.INSTANCE.shared(context), null, 2, null);
            activeTimer2.start();
            CustomDisplayAdapter customDisplayAdapter = this.adapter;
            if (customDisplayAdapter instanceof CustomDisplayAdapter.CallbackAdapter) {
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = context;
                anonymousClass1.L$2 = inAppMessageAnalyticsInterface;
                anonymousClass1.L$3 = activeTimer2;
                anonymousClass1.label = 1;
                final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(anonymousClass1));
                ((CustomDisplayAdapter.CallbackAdapter) this.adapter).display(context, DisplayFinishedCallback.INSTANCE.newCallback$urbanairship_automation_release(new Function1() { // from class: com.urbanairship.iam.adapter.CustomDisplayAdapterWrapper$display$result$1$callback$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((CustomDisplayResolution) obj2);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(CustomDisplayResolution it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        safeContinuation.resumeWith(Result.m337constructorimpl(it));
                    }
                }));
                Object orThrow = safeContinuation.getOrThrow();
                if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(anonymousClass1);
                }
                if (orThrow == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = orThrow;
                activeTimer = activeTimer2;
                customDisplayResolution = (CustomDisplayResolution) obj;
            } else {
                if (!(customDisplayAdapter instanceof CustomDisplayAdapter.SuspendingAdapter)) {
                    throw new NoWhenBranchMatchedException();
                }
                anonymousClass1.L$0 = inAppMessageAnalyticsInterface;
                anonymousClass1.L$1 = activeTimer2;
                anonymousClass1.label = 2;
                Object objDisplay = ((CustomDisplayAdapter.SuspendingAdapter) customDisplayAdapter).display(context, anonymousClass1);
                if (objDisplay == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objDisplay;
                activeTimer = activeTimer2;
                customDisplayResolution = (CustomDisplayResolution) obj;
            }
        } else if (i2 == 1) {
            activeTimer = (ActiveTimer) anonymousClass1.L$3;
            inAppMessageAnalyticsInterface = (InAppMessageAnalyticsInterface) anonymousClass1.L$2;
            ResultKt.throwOnFailure(obj);
            customDisplayResolution = (CustomDisplayResolution) obj;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            activeTimer = (ActiveTimer) anonymousClass1.L$1;
            inAppMessageAnalyticsInterface = (InAppMessageAnalyticsInterface) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            customDisplayResolution = (CustomDisplayResolution) obj;
        }
        activeTimer.stop();
        if (customDisplayResolution instanceof CustomDisplayResolution.ButtonTap) {
            CustomDisplayResolution.ButtonTap buttonTap = (CustomDisplayResolution.ButtonTap) customDisplayResolution;
            inAppMessageAnalyticsInterface.recordEvent(InAppResolutionEvent.INSTANCE.m181buttonTapSxA4cEA(buttonTap.getInfo().getIdentifier(), buttonTap.getInfo().getLabel().getText(), activeTimer.mo257getTimeUwyO8pc()), null);
            if (buttonTap.getInfo().getBehavior() == InAppMessageButtonInfo.Behavior.CANCEL) {
                return DisplayResult.CANCEL;
            }
            return DisplayResult.FINISHED;
        }
        if (customDisplayResolution instanceof CustomDisplayResolution.MessageTap) {
            inAppMessageAnalyticsInterface.recordEvent(InAppResolutionEvent.INSTANCE.m182messageTapLRDsOJo(activeTimer.mo257getTimeUwyO8pc()), null);
            return DisplayResult.FINISHED;
        }
        if (customDisplayResolution instanceof CustomDisplayResolution.TimedOut) {
            inAppMessageAnalyticsInterface.recordEvent(InAppResolutionEvent.INSTANCE.m183timedOutLRDsOJo(activeTimer.mo257getTimeUwyO8pc()), null);
            return DisplayResult.FINISHED;
        }
        if (!(customDisplayResolution instanceof CustomDisplayResolution.UserDismissed)) {
            throw new NoWhenBranchMatchedException();
        }
        inAppMessageAnalyticsInterface.recordEvent(InAppResolutionEvent.INSTANCE.m184userDismissedLRDsOJo(activeTimer.mo257getTimeUwyO8pc()), null);
        return DisplayResult.FINISHED;
    }
}
