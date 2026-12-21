package co.ujet.android.service;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.TaskCallbackWrapper;
import co.ujet.android.common.TaskCallback;
import co.ujet.android.data.model.Call;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.push.inappivrcall.BargedCall;
import co.ujet.android.push.inappivrcall.CallStatusChanged;
import co.ujet.android.push.inappivrcall.CallTransferred;
import co.ujet.android.push.inappivrcall.IVRCallPushEvent;
import co.ujet.android.push.inappivrcall.IVRCallPushEventProvider;
import co.ujet.android.push.inappivrcall.ParticipantLeft;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "co.ujet.android.service.UjetInAppIvrCallService$initializePushEvents$1", f = "UjetInAppIvrCallService.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
final class UjetInAppIvrCallService$initializePushEvents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ UjetInAppIvrCallService b;

    /* JADX INFO: renamed from: co.ujet.android.service.UjetInAppIvrCallService$initializePushEvents$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "co.ujet.android.service.UjetInAppIvrCallService$initializePushEvents$1$1", f = "UjetInAppIvrCallService.kt", i = {}, l = {167}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ UjetInAppIvrCallService b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UjetInAppIvrCallService ujetInAppIvrCallService, Continuation continuation) {
            super(2, continuation);
            this.b = ujetInAppIvrCallService;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.b, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new AnonymousClass1(this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow a = ((IVRCallPushEventProvider) this.b.p.getValue()).getA();
                final UjetInAppIvrCallService ujetInAppIvrCallService = this.b;
                FlowCollector flowCollector = new FlowCollector() { // from class: co.ujet.android.service.UjetInAppIvrCallService.initializePushEvents.1.1.1
                    public final Object emit(Object obj2, Continuation continuation) {
                        IVRCallPushEvent iVRCallPushEvent = (IVRCallPushEvent) obj2;
                        final UjetInAppIvrCallService ujetInAppIvrCallService2 = ujetInAppIvrCallService;
                        int i2 = UjetInAppIvrCallService.s;
                        ujetInAppIvrCallService2.getClass();
                        if ((iVRCallPushEvent instanceof ParticipantLeft) || (iVRCallPushEvent instanceof BargedCall) || (iVRCallPushEvent instanceof CallTransferred) || (iVRCallPushEvent instanceof CallStatusChanged)) {
                            final int i3 = iVRCallPushEvent.a;
                            ApiManager apiManagerB = ujetInAppIvrCallService2.b();
                            TaskCallback<Call> taskCallback = new TaskCallback<Call>() { // from class: co.ujet.android.service.UjetInAppIvrCallService$refreshCall$1
                                @Override // co.ujet.android.common.TaskCallback
                                public final void onTaskFailure() {
                                    Logger.f("Failed to get the ongoing call: " + i3, new Object[0]);
                                }

                                @Override // co.ujet.android.common.TaskCallback
                                public final void onTaskSuccess(Call call) {
                                    Call call2 = call;
                                    Intrinsics.checkNotNullParameter(call2, "call");
                                    UjetInAppIvrCallService.a(ujetInAppIvrCallService2, call2);
                                }
                            };
                            apiManagerB.getClass();
                            Intrinsics.checkNotNullParameter(taskCallback, "callback");
                            apiManagerB.a(i3, new TaskCallbackWrapper(taskCallback));
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.a = 1;
                if (a.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UjetInAppIvrCallService$initializePushEvents$1(UjetInAppIvrCallService ujetInAppIvrCallService, Continuation continuation) {
        super(2, continuation);
        this.b = ujetInAppIvrCallService;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new UjetInAppIvrCallService$initializePushEvents$1(this.b, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new UjetInAppIvrCallService$initializePushEvents$1(this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            UjetInAppIvrCallService ujetInAppIvrCallService = this.b;
            Lifecycle.State state = Lifecycle.State.CREATED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(ujetInAppIvrCallService, null);
            this.a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(ujetInAppIvrCallService, state, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
