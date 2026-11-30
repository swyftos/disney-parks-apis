package com.disney.wdpro.opp.dine.mvvm.wasabi.presentation;

import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.backoff.PickupMaterialBackoffPolicies;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.backoff.PickupMaterialBackoffPolicy;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.PickupMaterialError;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class VendedOrderDetailsViewModel$loadBarcode$2$result$1$1 extends FunctionReferenceImpl implements Function1<PickupMaterialError, PickupMaterialBackoffPolicy> {
    VendedOrderDetailsViewModel$loadBarcode$2$result$1$1(Object obj) {
        super(1, obj, PickupMaterialBackoffPolicies.class, "forInitialFetch", "forInitialFetch(Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;)Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/backoff/PickupMaterialBackoffPolicy;", 0);
    }

    public final PickupMaterialBackoffPolicy invoke(PickupMaterialError pickupMaterialError) {
        Intrinsics.checkNotNullParameter(pickupMaterialError, "p0");
        return ((PickupMaterialBackoffPolicies) ((CallableReference) this).receiver).forInitialFetch(pickupMaterialError);
    }
}
