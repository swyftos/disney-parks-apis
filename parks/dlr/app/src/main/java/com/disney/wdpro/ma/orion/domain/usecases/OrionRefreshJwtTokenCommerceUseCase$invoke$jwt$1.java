package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.usecases.OrionRefreshJwtTokenCommerceUseCase$invoke$jwt$1", f = "OrionRefreshJwtTokenUseCase.kt", i = {}, l = {26}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class OrionRefreshJwtTokenCommerceUseCase$invoke$jwt$1 extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
    int label;
    final /* synthetic */ OrionRefreshJwtTokenCommerceUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionRefreshJwtTokenCommerceUseCase$invoke$jwt$1(OrionRefreshJwtTokenCommerceUseCase orionRefreshJwtTokenCommerceUseCase, Continuation<? super OrionRefreshJwtTokenCommerceUseCase$invoke$jwt$1> continuation) {
        super(2, continuation);
        this.this$0 = orionRefreshJwtTokenCommerceUseCase;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionRefreshJwtTokenCommerceUseCase$invoke$jwt$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OrionCommerceRefreshJwt orionCommerceRefreshJwt = this.this$0.commerceRefreshJwt;
            this.label = 1;
            obj = orionCommerceRefreshJwt.refreshJwt(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = (String) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) obj);
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Failed to get JWT");
    }

    public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
