package com.disney.wdpro.ma.orion.ui.review.purchase.individual;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionReviewSelectionViewModel$createOfferForSelectedGuests$2$screenState$3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    OrionReviewSelectionViewModel$createOfferForSelectedGuests$2$screenState$3(Object obj) {
        super(1, obj, OrionReviewSelectionViewModel.class, "onPartyContainerChange", "onPartyContainerChange(Z)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        ((OrionReviewSelectionViewModel) ((CallableReference) this).receiver).onPartyContainerChange(z);
    }
}
