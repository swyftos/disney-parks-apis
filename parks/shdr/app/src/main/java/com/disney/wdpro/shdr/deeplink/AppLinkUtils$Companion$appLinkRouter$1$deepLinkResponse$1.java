package com.disney.wdpro.shdr.deeplink;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/shdr/deeplink/model/DeepLinkResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.shdr.deeplink.AppLinkUtils$Companion$appLinkRouter$1$deepLinkResponse$1", f = "AppLinkUtils.kt", l = {}, m = "invokeSuspend")
final class AppLinkUtils$Companion$appLinkRouter$1$deepLinkResponse$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $appLinkUrl;
    final /* synthetic */ AppLinkApiImpl $smsAppLinkApiImpl;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppLinkUtils$Companion$appLinkRouter$1$deepLinkResponse$1(AppLinkApiImpl appLinkApiImpl, String str, Continuation continuation) {
        super(2, continuation);
        this.$smsAppLinkApiImpl = appLinkApiImpl;
        this.$appLinkUrl = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AppLinkUtils$Companion$appLinkRouter$1$deepLinkResponse$1(this.$smsAppLinkApiImpl, this.$appLinkUrl, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AppLinkUtils$Companion$appLinkRouter$1$deepLinkResponse$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$smsAppLinkApiImpl.requestDeepLinkPath(this.$appLinkUrl);
    }
}
