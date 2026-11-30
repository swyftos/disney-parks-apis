package com.disney.wdpro.support.acp;

import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.support.acp.model.ZootopiaAcpResponse;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.support.acp.ZootopiaAcpRequestHelper$Companion$retrieveZootopiaACP$1", f = "ZootopiaAcpRequestHelper.kt", l = {33}, m = "invokeSuspend")
final class ZootopiaAcpRequestHelper$Companion$retrieveZootopiaACP$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ OAuthApiClient $httpApiClient;
    final /* synthetic */ Function1 $onFailure;
    final /* synthetic */ Function1 $onSuccess;
    final /* synthetic */ String $zootopiaAcpUrl;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ZootopiaAcpRequestHelper$Companion$retrieveZootopiaACP$1(OAuthApiClient oAuthApiClient, String str, Function1 function1, Function1 function2, Continuation continuation) {
        super(2, continuation);
        this.$httpApiClient = oAuthApiClient;
        this.$zootopiaAcpUrl = str;
        this.$onSuccess = function1;
        this.$onFailure = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ZootopiaAcpRequestHelper$Companion$retrieveZootopiaACP$1(this.$httpApiClient, this.$zootopiaAcpUrl, this.$onSuccess, this.$onFailure, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ZootopiaAcpRequestHelper$Companion$retrieveZootopiaACP$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM3346constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OAuthApiClient oAuthApiClient = this.$httpApiClient;
                String str = this.$zootopiaAcpUrl;
                Result.Companion companion = Result.Companion;
                ZootopiaAcpRequestHelper.Companion companion2 = ZootopiaAcpRequestHelper.INSTANCE;
                this.label = 1;
                obj = companion2.sendRequest(oAuthApiClient, str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM3346constructorimpl = Result.m3346constructorimpl((ZootopiaAcpResponse) obj);
        } catch (Throwable th) {
            Result.Companion companion3 = Result.Companion;
            objM3346constructorimpl = Result.m3346constructorimpl(ResultKt.createFailure(th));
        }
        Function1 function1 = this.$onSuccess;
        if (Result.m3351isSuccessimpl(objM3346constructorimpl)) {
            ZootopiaAcpResponse zootopiaAcpResponse = (ZootopiaAcpResponse) objM3346constructorimpl;
            ZootopiaAcpRequestHelper.isRequesting = false;
            try {
                if (zootopiaAcpResponse.isSuccess() && zootopiaAcpResponse.getData() != null && function1 != null) {
                    function1.invoke(zootopiaAcpResponse.getData());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        Function1 function2 = this.$onFailure;
        Throwable thM3348exceptionOrNullimpl = Result.m3348exceptionOrNullimpl(objM3346constructorimpl);
        if (thM3348exceptionOrNullimpl != null) {
            ZootopiaAcpRequestHelper.isRequesting = false;
            if (function2 != null) {
                try {
                    function2.invoke(thM3348exceptionOrNullimpl);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        return Unit.INSTANCE;
    }
}
