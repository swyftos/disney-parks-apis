package com.disney.cruise.disneycruise.views;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.athome.ewcs.EwcsFetchConsentTokenTriggerUseCase;
import com.go.disney.disneycruise.athome.ewcs.EwcsFetchTrigger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppLifecycleHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.cruise.disneycruise.views.AppLifecycleHandler$onAppForegrounded$1$2", f = "AppLifecycleHandler.kt", i = {}, l = {311}, m = "invokeSuspend", n = {}, s = {})
final class AppLifecycleHandler$onAppForegrounded$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AppLifecycleHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppLifecycleHandler$onAppForegrounded$1$2(AppLifecycleHandler appLifecycleHandler, Continuation<? super AppLifecycleHandler$onAppForegrounded$1$2> continuation) {
        super(2, continuation);
        this.this$0 = appLifecycleHandler;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppLifecycleHandler$onAppForegrounded$1$2(this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            EwcsFetchConsentTokenTriggerUseCase ewcsFetchConsentTokenTriggerUseCase = this.this$0.ewcsFetchConsentTokenTriggerUseCase;
            EwcsFetchTrigger ewcsFetchTrigger = EwcsFetchTrigger.FOREGROUND;
            this.label = 1;
            if (ewcsFetchConsentTokenTriggerUseCase.execute(ewcsFetchTrigger, this) == coroutine_suspended) {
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
