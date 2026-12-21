package co.ujet.android.managers;

import android.content.Context;
import android.content.Intent;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import co.ujet.android.activity.UjetActivity;
import co.ujet.android.activity.incomingcall.IncomingCallNotificationManager;
import co.ujet.android.activity.incomingcall.UjetIncomingCallActivity;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.common.util.ApplicationUtil;
import co.ujet.android.common.util.ServiceUtil;
import co.ujet.android.commons.domain.agent.Agent;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.constant.CallStatus;
import co.ujet.android.data.model.Call;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.push.generic.ConnectIVRCall;
import co.ujet.android.push.generic.ConnectIncomingCall;
import co.ujet.android.push.generic.GenericPushEvent;
import co.ujet.android.push.generic.GenericPushEventHandler;
import co.ujet.android.push.generic.GenericPushEventProvider;
import co.ujet.android.push.generic.TestNotification;
import co.ujet.android.service.UjetCallService;
import co.ujet.android.service.UjetInAppIvrCallService;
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
@DebugMetadata(c = "co.ujet.android.managers.PushManager$init$1", f = "PushManager.kt", i = {}, l = {20}, m = "invokeSuspend", n = {}, s = {})
final class PushManager$init$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushManager$init$1(Context context, Continuation continuation) {
        super(2, continuation);
        this.b = context;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new PushManager$init$1(this.b, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new PushManager$init$1(this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow a = ((GenericPushEventProvider) PushManager.a.getValue()).getA();
            final Context context = this.b;
            FlowCollector flowCollector = new FlowCollector() { // from class: co.ujet.android.managers.PushManager$init$1.1
                public final Object emit(Object obj2, Continuation continuation) {
                    GenericPushEvent genericPushEvent = (GenericPushEvent) obj2;
                    final Context context2 = context;
                    Intrinsics.checkNotNullParameter(genericPushEvent, TextModalViewModel.CODE_POINT_EVENT);
                    Intrinsics.checkNotNullParameter(context2, "context");
                    if (genericPushEvent instanceof ConnectIVRCall) {
                        int i2 = ((ConnectIVRCall) genericPushEvent).a;
                        if (ServiceUtil.a(context2, UjetInAppIvrCallService.class)) {
                            Logger.b("Call connected on agent side -> Service is running", new Object[0]);
                        } else {
                            Logger.e("Start UjetActivity with call id %d", Integer.valueOf(i2));
                            int i3 = UjetActivity.p;
                            Intrinsics.checkNotNullParameter(context2, "context");
                            Intent intent = new Intent(context2, (Class<?>) UjetActivity.class);
                            intent.putExtra("pstn_call_id", i2);
                            intent.addFlags(268435456);
                            intent.addFlags(131072);
                            context2.startActivity(intent);
                            ApplicationUtil.f(context2);
                        }
                    } else if (genericPushEvent instanceof ConnectIncomingCall) {
                        final int i4 = ((ConnectIncomingCall) genericPushEvent).a;
                        if (ServiceUtil.a(context2, UjetCallService.class)) {
                            Logger.b("Call connected on agent side -> Service is running", new Object[0]);
                        } else {
                            ApiManager apiManagerA = Injection.a(context2);
                            Intrinsics.checkNotNullParameter(context2, "context");
                            LocalRepository localRepository = LocalRepository.getInstance(context2, Configuration.Companion.a());
                            Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
                            UseCaseHandler useCaseHandlerD = Injection.d();
                            Intrinsics.checkNotNullParameter(context2, "context");
                            final IncomingCallNotificationManager incomingCallNotificationManager = new IncomingCallNotificationManager(context2, apiManagerA, localRepository, useCaseHandlerD, new ChooseLanguage(Injection.i(context2)));
                            Injection.a(context2).a(i4, new ApiCallback<Call>() { // from class: co.ujet.android.push.generic.GenericPushEventHandler$startIncomingCallActivity$1
                                @Override // co.ujet.android.api.lib.ApiCallback
                                public final void a(HttpRequest httpRequest, Throwable th) {
                                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                                    Intrinsics.checkNotNullParameter(th, "throwable");
                                    Logger.f("Can't get call " + i4, new Object[0]);
                                }

                                @Override // co.ujet.android.api.lib.ApiCallback
                                public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                                    CallStatus callStatusU;
                                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                                    Intrinsics.checkNotNullParameter(apiResponse, "response");
                                    Call call = (Call) apiResponse.c;
                                    if (apiResponse.a != 200 || call == null) {
                                        return;
                                    }
                                    if (call.getId() != i4 || (callStatusU = call.u()) == null || !callStatusU.a()) {
                                        Integer numValueOf = Integer.valueOf(call.getId());
                                        CallStatus callStatusU2 = call.u();
                                        Logger.d("Call %d was already %s", numValueOf, callStatusU2 != null ? callStatusU2.name() : null);
                                        return;
                                    }
                                    Logger.d("Start UjetIncomingCallActivity for call %d", Integer.valueOf(call.getId()));
                                    if (!ApplicationUtil.d(context2)) {
                                        IncomingCallNotificationManager incomingCallNotificationManager2 = incomingCallNotificationManager;
                                        Agent agent = call.getAgent();
                                        String displayName = agent != null ? agent.getDisplayName() : null;
                                        if (displayName == null) {
                                            displayName = "";
                                        }
                                        incomingCallNotificationManager2.a(displayName, call.getId());
                                    }
                                    Injection.j(context2).setPreferredVoipProvider(call.getVoipProvider());
                                    Context context3 = context2;
                                    int id = call.getId();
                                    int i5 = UjetIncomingCallActivity.p;
                                    Intent intent2 = new Intent(context3, (Class<?>) UjetIncomingCallActivity.class);
                                    intent2.addFlags(268435456);
                                    intent2.addFlags(131072);
                                    intent2.putExtra("call_id", id);
                                    context3.startActivity(intent2);
                                }
                            });
                        }
                    } else if (genericPushEvent instanceof TestNotification) {
                        GenericPushEventHandler.a(context2);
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
