package com.disney.wdpro.ma.orion.ui.review.flex.booking;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionFlexReviewBookingViewModel$createOfferForSelectedGuests$2$screenState$4 extends FunctionReferenceImpl implements Function0<Unit> {
    OrionFlexReviewBookingViewModel$createOfferForSelectedGuests$2$screenState$4(Object obj) {
        super(0, obj, OrionFlexReviewBookingViewModel.class, "onSeeImportantDetailsClicked", "onSeeImportantDetailsClicked()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m816invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m816invoke() {
        ((OrionFlexReviewBookingViewModel) ((CallableReference) this).receiver).onSeeImportantDetailsClicked();
    }
}
