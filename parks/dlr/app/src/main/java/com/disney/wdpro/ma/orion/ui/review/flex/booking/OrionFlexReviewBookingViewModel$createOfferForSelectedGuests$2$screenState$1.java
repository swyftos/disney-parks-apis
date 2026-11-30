package com.disney.wdpro.ma.orion.ui.review.flex.booking;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionFlexReviewBookingViewModel$createOfferForSelectedGuests$2$screenState$1 extends FunctionReferenceImpl implements Function0<Unit> {
    OrionFlexReviewBookingViewModel$createOfferForSelectedGuests$2$screenState$1(Object obj) {
        super(0, obj, OrionFlexReviewBookingViewModel.class, "onChangePartyCtaClicked", "onChangePartyCtaClicked()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m813invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m813invoke() {
        ((OrionFlexReviewBookingViewModel) ((CallableReference) this).receiver).onChangePartyCtaClicked();
    }
}
