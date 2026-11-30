package com.disney.wdpro.ma.detail.domain.repositories.details;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.detail.services.models.SingleEntitlementResponse;
import com.disney.wdpro.ma.detail.services.models.input.entitlement.GetSingleEntitlementPayload;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/detail/services/models/SingleEntitlementResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/httpclient/f0;"}, k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE})
@DebugMetadata(c = "com.disney.wdpro.ma.detail.domain.repositories.details.DetailsEntitlementRepositoryImpl$getEntitlementDetails$2$singleEntitlementJob$1", f = "DetailsEntitlementRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class DetailsEntitlementRepositoryImpl$getEntitlementDetails$2$singleEntitlementJob$1 extends SuspendLambda implements Function2<p0, Continuation<? super f0<SingleEntitlementResponse>>, Object> {
    final /* synthetic */ String $entitlementId;
    final /* synthetic */ String $userSwid;
    int label;
    final /* synthetic */ DetailsEntitlementRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DetailsEntitlementRepositoryImpl$getEntitlementDetails$2$singleEntitlementJob$1(DetailsEntitlementRepositoryImpl detailsEntitlementRepositoryImpl, String str, String str2, Continuation<? super DetailsEntitlementRepositoryImpl$getEntitlementDetails$2$singleEntitlementJob$1> continuation) {
        super(2, continuation);
        this.this$0 = detailsEntitlementRepositoryImpl;
        this.$userSwid = str;
        this.$entitlementId = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DetailsEntitlementRepositoryImpl$getEntitlementDetails$2$singleEntitlementJob$1(this.this$0, this.$userSwid, this.$entitlementId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.apiClient.getEntitlementResource().getSingleEntitlement(new GetSingleEntitlementPayload(new GetSingleEntitlementPayload.PathParameters(this.$userSwid, this.$entitlementId)));
    }

    public final Object invoke(p0 p0Var, Continuation<? super f0<SingleEntitlementResponse>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
