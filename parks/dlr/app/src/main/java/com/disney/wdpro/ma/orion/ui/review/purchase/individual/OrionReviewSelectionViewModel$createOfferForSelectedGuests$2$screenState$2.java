package com.disney.wdpro.ma.orion.ui.review.purchase.individual;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionReviewSelectionViewModel$createOfferForSelectedGuests$2$screenState$2 extends FunctionReferenceImpl implements Function0<Unit> {
    OrionReviewSelectionViewModel$createOfferForSelectedGuests$2$screenState$2(Object obj) {
        super(0, obj, OrionReviewSelectionViewModel.class, "onContainerStateChange", "onContainerStateChange()V", 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ Object invoke() throws NoWhenBranchMatchedException {
        m880invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m880invoke() throws NoWhenBranchMatchedException {
        ((OrionReviewSelectionViewModel) ((CallableReference) this).receiver).onContainerStateChange();
    }
}
