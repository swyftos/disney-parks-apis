package com.disney.wdpro.ma.orion.domain.usecases;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestLightboxAuthTokenUseCase$invoke$token$1", f = "OrionPaymentGetGuestAuthTokenUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class OrionPaymentGetGuestLightboxAuthTokenUseCase$invoke$token$1 extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
    int label;
    final /* synthetic */ OrionPaymentGetGuestLightboxAuthTokenUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionPaymentGetGuestLightboxAuthTokenUseCase$invoke$token$1(OrionPaymentGetGuestLightboxAuthTokenUseCase orionPaymentGetGuestLightboxAuthTokenUseCase, Continuation<? super OrionPaymentGetGuestLightboxAuthTokenUseCase$invoke$token$1> continuation) {
        super(2, continuation);
        this.this$0 = orionPaymentGetGuestLightboxAuthTokenUseCase;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionPaymentGetGuestLightboxAuthTokenUseCase$invoke$token$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.authenticationManager.getAuthToken("com.disney.android.guest", this.this$0.authenticationManager.getUserSwid(), false);
    }

    public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
