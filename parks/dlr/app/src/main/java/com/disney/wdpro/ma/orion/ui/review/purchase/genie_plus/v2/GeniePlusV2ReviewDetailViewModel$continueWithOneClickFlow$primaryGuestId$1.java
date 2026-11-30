package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2;

import com.disney.wdpro.ma.support.authentication.LoginExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$continueWithOneClickFlow$primaryGuestId$1", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class GeniePlusV2ReviewDetailViewModel$continueWithOneClickFlow$primaryGuestId$1 extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
    int label;
    final /* synthetic */ GeniePlusV2ReviewDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GeniePlusV2ReviewDetailViewModel$continueWithOneClickFlow$primaryGuestId$1(GeniePlusV2ReviewDetailViewModel geniePlusV2ReviewDetailViewModel, Continuation<? super GeniePlusV2ReviewDetailViewModel$continueWithOneClickFlow$primaryGuestId$1> continuation) {
        super(2, continuation);
        this.this$0 = geniePlusV2ReviewDetailViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GeniePlusV2ReviewDetailViewModel$continueWithOneClickFlow$primaryGuestId$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return LoginExtensionsKt.getLoggedInUserSwid(this.this$0.authenticationManager);
    }

    public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
