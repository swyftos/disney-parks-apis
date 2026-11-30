package com.disney.wdpro.support.acp;

import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.support.acp.model.ZootopiaAcpResponse;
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
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/support/acp/model/ZootopiaAcpResponse;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.support.acp.ZootopiaAcpRequestHelper$Companion$sendRequest$2", f = "ZootopiaAcpRequestHelper.kt", l = {}, m = "invokeSuspend")
final class ZootopiaAcpRequestHelper$Companion$sendRequest$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ OAuthApiClient $httpApiClient;
    final /* synthetic */ String $zootopiaAcpUrl;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ZootopiaAcpRequestHelper$Companion$sendRequest$2(OAuthApiClient oAuthApiClient, String str, Continuation continuation) {
        super(2, continuation);
        this.$httpApiClient = oAuthApiClient;
        this.$zootopiaAcpUrl = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ZootopiaAcpRequestHelper$Companion$sendRequest$2(this.$httpApiClient, this.$zootopiaAcpUrl, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ZootopiaAcpRequestHelper$Companion$sendRequest$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        HttpApiClient.RequestBuilder jsonContentType = this.$httpApiClient.get(this.$zootopiaAcpUrl + "?language=" + ACPUtils.getLanguage(), ZootopiaAcpResponse.class).withPublicAuthentication().withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType();
        Intrinsics.checkNotNullExpressionValue(jsonContentType, "setJsonContentType(...)");
        return jsonContentType.execute().getPayload();
    }
}
