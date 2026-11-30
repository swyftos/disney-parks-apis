package com.disney.wdpro.hybrid_framework.utils;

import com.disney.wdpro.service.business.UserApiClient;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0012 \u0003*\b\u0018\u00010\u0001R\u00020\u00020\u0001R\u00020\u0002*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/service/model/UserBaseInfoResponse$UserBaseInfoData;", "Lcom/disney/wdpro/service/model/UserBaseInfoResponse;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.hybrid_framework.utils.ProfilerUserUtil$updateUserInfo$1$userBaseInfoData$1", f = "ProfilerUserUtil.kt", l = {}, m = "invokeSuspend")
final class ProfilerUserUtil$updateUserInfo$1$userBaseInfoData$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ UserApiClient $userApiClient;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProfilerUserUtil$updateUserInfo$1$userBaseInfoData$1(UserApiClient userApiClient, Continuation continuation) {
        super(2, continuation);
        this.$userApiClient = userApiClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ProfilerUserUtil$updateUserInfo$1$userBaseInfoData$1(this.$userApiClient, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ProfilerUserUtil$updateUserInfo$1$userBaseInfoData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$userApiClient.getUserBaseInfo().getData();
    }
}
