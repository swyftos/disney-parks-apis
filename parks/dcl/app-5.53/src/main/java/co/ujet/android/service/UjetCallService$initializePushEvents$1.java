package co.ujet.android.service;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleService;
import androidx.lifecycle.RepeatOnLifecycleKt;
import co.ujet.android.activity.incomingcall.UjetIncomingCallActivity;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.app.call.CallListener;
import co.ujet.android.data.constant.CallStatus;
import co.ujet.android.data.model.Call;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.service.call.CallManager;
import co.ujet.android.service.call.CallNotificationManager;
import co.ujet.android.service.call.push.BargedCall;
import co.ujet.android.service.call.push.CallPushEvent;
import co.ujet.android.service.call.push.CallPushEventProvider;
import co.ujet.android.service.call.push.CallStatusChanged;
import co.ujet.android.service.call.push.CallTransferred;
import co.ujet.android.service.call.push.ConnectCall;
import co.ujet.android.service.call.push.ParticipantLeft;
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
@DebugMetadata(c = "co.ujet.android.service.UjetCallService$initializePushEvents$1", f = "UjetCallService.kt", i = {}, l = {228}, m = "invokeSuspend", n = {}, s = {})
final class UjetCallService$initializePushEvents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ UjetCallService b;

    /* JADX INFO: renamed from: co.ujet.android.service.UjetCallService$initializePushEvents$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "co.ujet.android.service.UjetCallService$initializePushEvents$1$1", f = "UjetCallService.kt", i = {}, l = {229}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ UjetCallService b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UjetCallService ujetCallService, Continuation continuation) {
            super(2, continuation);
            this.b = ujetCallService;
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
                Flow flowA = ((CallPushEventProvider) this.b.E.getValue()).getA();
                final UjetCallService ujetCallService = this.b;
                FlowCollector flowCollector = new FlowCollector() { // from class: co.ujet.android.service.UjetCallService.initializePushEvents.1.1.1
                    /* JADX WARN: Code duplicated, block: B:66:0x00b1 A[PHI: r3 r4
  0x00b1: PHI (r3v5 co.ujet.android.service.call.CallNotificationManager) = 
  (r3v3 co.ujet.android.service.call.CallNotificationManager)
  (r3v4 co.ujet.android.service.call.CallNotificationManager)
  (r3v6 co.ujet.android.service.call.CallNotificationManager)
 binds: [B:64:0x00ae, B:49:0x008a, B:34:0x0064] A[DONT_GENERATE, DONT_INLINE]
  0x00b1: PHI (r4v8 java.lang.String) = (r4v5 java.lang.String), (r4v7 java.lang.String), (r4v10 java.lang.String) binds: [B:64:0x00ae, B:49:0x008a, B:34:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Code duplicated, block: B:74:0x00c8 A[PHI: r3
  0x00c8: PHI (r3v7 co.ujet.android.service.call.CallManager) = (r3v2 co.ujet.android.service.call.CallManager), (r3v9 co.ujet.android.service.call.CallManager) binds: [B:73:0x00c6, B:14:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
                    public final Object emit(Object obj2, Continuation continuation) {
                        CallManager callManager;
                        CallNotificationManager callNotificationManager;
                        String str;
                        CallManager callManager2;
                        CallPushEvent callPushEvent = (CallPushEvent) obj2;
                        final UjetCallService ujetCallService2 = ujetCallService;
                        CallManager callManager3 = ujetCallService2.i;
                        Call call = callManager3 != null ? callManager3.e : null;
                        final int i2 = callPushEvent.a;
                        if (callPushEvent instanceof ConnectCall) {
                            if (call == null) {
                                if (callManager3 != null) {
                                    callManager3.a(i2);
                                }
                            } else if (call.getId() == i2) {
                                callManager = ujetCallService2.i;
                                if (callManager != null) {
                                    callManager.a();
                                }
                            } else {
                                ujetCallService2.b().a(i2, new ApiCallback<Call>() { // from class: co.ujet.android.service.UjetCallService$checkAnotherCall$1
                                    @Override // co.ujet.android.api.lib.ApiCallback
                                    public final void a(HttpRequest httpRequest, Throwable th) {
                                        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                                        Intrinsics.checkNotNullParameter(th, "throwable");
                                        Logger.f("Can't get call %d", Integer.valueOf(i2));
                                    }

                                    @Override // co.ujet.android.api.lib.ApiCallback
                                    public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                                        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                                        Intrinsics.checkNotNullParameter(apiResponse, "response");
                                        Call call2 = (Call) apiResponse.c;
                                        if (apiResponse.a != 200 || call2 == null) {
                                            Logger.f("Call %d doesn't exists", Integer.valueOf(i2));
                                            return;
                                        }
                                        if (call2.u() != CallStatus.Connecting && call2.u() != CallStatus.VaAssigned) {
                                            Integer numValueOf = Integer.valueOf(call2.getId());
                                            CallStatus callStatusU = call2.u();
                                            Logger.d("Call %d was already %s", numValueOf, callStatusU != null ? callStatusU.name() : null);
                                            return;
                                        }
                                        Logger.d("Start UjetIncomingCallActivity for call %d", Integer.valueOf(call2.getId()));
                                        LifecycleService lifecycleService = ujetCallService2;
                                        int id = call2.getId();
                                        int i3 = UjetIncomingCallActivity.p;
                                        Intent intent = new Intent((Context) lifecycleService, (Class<?>) UjetIncomingCallActivity.class);
                                        intent.addFlags(268435456);
                                        intent.addFlags(131072);
                                        intent.putExtra("call_id", id);
                                        lifecycleService.startActivity(intent);
                                    }
                                });
                            }
                        } else if (callPushEvent instanceof ParticipantLeft) {
                            ParticipantLeft participantLeft = (ParticipantLeft) callPushEvent;
                            int i3 = participantLeft.b;
                            if (call != null && call.getId() == i2) {
                                ujetCallService2.g.b(i3);
                                CallListener callListener = ujetCallService2.u;
                                if (callListener != null) {
                                    callListener.j(call);
                                }
                                CallManager callManager4 = ujetCallService2.i;
                                if (callManager4 != null) {
                                    callManager4.a();
                                }
                                if (ujetCallService2.m() && (callNotificationManager = ujetCallService2.j) != null && (str = participantLeft.c) != null) {
                                    callNotificationManager.a(100011, str);
                                }
                            }
                        } else if (callPushEvent instanceof CallTransferred) {
                            if (call != null && call.getId() == i2) {
                                ujetCallService2.r = i2;
                                CallManager callManager5 = ujetCallService2.i;
                                if (callManager5 != null) {
                                    callManager5.a();
                                }
                                if (ujetCallService2.m() && (callNotificationManager = ujetCallService2.j) != null && (str = ((CallTransferred) callPushEvent).b) != null) {
                                    callNotificationManager.a(100011, str);
                                }
                            }
                        } else if (callPushEvent instanceof BargedCall) {
                            if (call != null && call.getId() == i2 && (callManager2 = ujetCallService2.i) != null) {
                                callManager2.a();
                            }
                            if (ujetCallService2.m() && (callNotificationManager = ujetCallService2.j) != null && (str = ((BargedCall) callPushEvent).b) != null) {
                                callNotificationManager.a(100011, str);
                            }
                        } else if ((callPushEvent instanceof CallStatusChanged) && call != null && call.getId() == i2 && (callManager = ujetCallService2.i) != null) {
                            callManager.a();
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.a = 1;
                if (flowA.collect(flowCollector, this) == coroutine_suspended) {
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
    public UjetCallService$initializePushEvents$1(UjetCallService ujetCallService, Continuation continuation) {
        super(2, continuation);
        this.b = ujetCallService;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new UjetCallService$initializePushEvents$1(this.b, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new UjetCallService$initializePushEvents$1(this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            UjetCallService ujetCallService = this.b;
            Lifecycle.State state = Lifecycle.State.CREATED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(ujetCallService, null);
            this.a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(ujetCallService, state, anonymousClass1, this) == coroutine_suspended) {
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
