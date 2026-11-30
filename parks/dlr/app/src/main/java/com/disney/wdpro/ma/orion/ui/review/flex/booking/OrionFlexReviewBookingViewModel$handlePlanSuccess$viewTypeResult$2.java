package com.disney.wdpro.ma.orion.ui.review.flex.booking;

import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionExpandedPlansListView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionFlexReviewBookingViewModel$handlePlanSuccess$viewTypeResult$2 extends FunctionReferenceImpl implements Function0<MAReviewSelectionExpandedPlansListView.ContainerState> {
    OrionFlexReviewBookingViewModel$handlePlanSuccess$viewTypeResult$2(Object obj) {
        super(0, obj, OrionFlexReviewBookingViewModel.class, "getPlanContainerState", "getPlanContainerState()Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", 0);
    }

    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final MAReviewSelectionExpandedPlansListView.ContainerState m823invoke() {
        return ((OrionFlexReviewBookingViewModel) ((CallableReference) this).receiver).getPlanContainerState();
    }
}
