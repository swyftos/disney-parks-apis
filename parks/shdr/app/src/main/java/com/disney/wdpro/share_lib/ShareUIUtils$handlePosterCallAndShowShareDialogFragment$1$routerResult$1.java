package com.disney.wdpro.share_lib;

import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.share_lib.entity.FacilityPosterInfo;
import com.disney.wdpro.share_lib.entity.ShareDataModel;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/share_lib/manager/ShareServiceManager$ShareDeepLinkResponseEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.share_lib.ShareUIUtils$handlePosterCallAndShowShareDialogFragment$1$routerResult$1", f = "ShareUIUtils.kt", l = {}, m = "invokeSuspend")
final class ShareUIUtils$handlePosterCallAndShowShareDialogFragment$1$routerResult$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ OAuthApiClient $httpApiClient;
    final /* synthetic */ ShareDataModel $shareDataModel;
    final /* synthetic */ ShareEnvironment $shareEnvironment;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ShareUIUtils$handlePosterCallAndShowShareDialogFragment$1$routerResult$1(ShareEnvironment shareEnvironment, OAuthApiClient oAuthApiClient, ShareDataModel shareDataModel, Continuation continuation) {
        super(2, continuation);
        this.$shareEnvironment = shareEnvironment;
        this.$httpApiClient = oAuthApiClient;
        this.$shareDataModel = shareDataModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShareUIUtils$handlePosterCallAndShowShareDialogFragment$1$routerResult$1(this.$shareEnvironment, this.$httpApiClient, this.$shareDataModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ShareUIUtils$handlePosterCallAndShowShareDialogFragment$1$routerResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ShareUIUtils shareUIUtils = ShareUIUtils.INSTANCE;
        ShareEnvironment shareEnvironment = this.$shareEnvironment;
        OAuthApiClient oAuthApiClient = this.$httpApiClient;
        FacilityPosterInfo facilityPosterInfo = this.$shareDataModel.getFacilityPosterInfo();
        Intrinsics.checkNotNull(facilityPosterInfo);
        String deepLinkQRCode = facilityPosterInfo.getDeepLinkQRCode();
        Intrinsics.checkNotNull(deepLinkQRCode);
        return shareUIUtils.callShareDeepLinkService(shareEnvironment, oAuthApiClient, deepLinkQRCode);
    }
}
