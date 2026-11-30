package com.disney.wdpro.ma.support.authentication;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.support.authentication.MAHighTrustAuthenticationExecutorImpl$executeInHighTrust$1$isHighTrust$1", f = "MAHighTrustAuthenticationExecutor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class MAHighTrustAuthenticationExecutorImpl$executeInHighTrust$1$isHighTrust$1 extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
    int label;
    final /* synthetic */ MAHighTrustAuthenticationExecutorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MAHighTrustAuthenticationExecutorImpl$executeInHighTrust$1$isHighTrust$1(MAHighTrustAuthenticationExecutorImpl mAHighTrustAuthenticationExecutorImpl, Continuation<? super MAHighTrustAuthenticationExecutorImpl$executeInHighTrust$1$isHighTrust$1> continuation) {
        super(2, continuation);
        this.this$0 = mAHighTrustAuthenticationExecutorImpl;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MAHighTrustAuthenticationExecutorImpl$executeInHighTrust$1$isHighTrust$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boxing.boxBoolean(this.this$0.authenticationManager.getGuestAuthTokenStatus().isHighTrust());
    }

    public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
