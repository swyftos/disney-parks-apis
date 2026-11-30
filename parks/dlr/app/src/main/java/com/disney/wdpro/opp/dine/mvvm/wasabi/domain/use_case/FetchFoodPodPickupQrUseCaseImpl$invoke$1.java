package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case;

import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.FetchFoodPodPickupQrUseCaseImpl", f = "FetchFoodPodPickupQrUseCaseImpl.kt", i = {0, 0}, l = {23}, m = "invoke-0E7RQCE", n = {WasabiAnalyticsHelper.KEY_ORDER_ID, "locationId"}, s = {"L$0", "L$1"}, v = 1)
final class FetchFoodPodPickupQrUseCaseImpl$invoke$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FetchFoodPodPickupQrUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FetchFoodPodPickupQrUseCaseImpl$invoke$1(FetchFoodPodPickupQrUseCaseImpl fetchFoodPodPickupQrUseCaseImpl, Continuation<? super FetchFoodPodPickupQrUseCaseImpl$invoke$1> continuation) {
        super(continuation);
        this.this$0 = fetchFoodPodPickupQrUseCaseImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo347invoke0E7RQCE = this.this$0.mo347invoke0E7RQCE(null, null, this);
        return objMo347invoke0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo347invoke0E7RQCE : Result.box-impl(objMo347invoke0E7RQCE);
    }
}
