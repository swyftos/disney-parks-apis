package com.disney.wdpro.ma.orion.ui.review.purchase.individual;

import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionExpandedPlansListView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionReviewSelectionViewModel$createOfferForSelectedGuests$2$screenState$1 extends FunctionReferenceImpl implements Function0<MAReviewSelectionExpandedPlansListView.ContainerState> {
    OrionReviewSelectionViewModel$createOfferForSelectedGuests$2$screenState$1(Object obj) {
        super(0, obj, OrionReviewSelectionViewModel.class, "getPlanContainerState", "getPlanContainerState()Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", 0);
    }

    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final MAReviewSelectionExpandedPlansListView.ContainerState m879invoke() {
        return ((OrionReviewSelectionViewModel) ((CallableReference) this).receiver).getPlanContainerState();
    }
}
