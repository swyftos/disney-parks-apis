package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details;

import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionExpandedPlansListView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionFlexModsReviewDetailsViewModel$handlePlanSuccess$viewTypeResult$2 extends FunctionReferenceImpl implements Function0<MAReviewSelectionExpandedPlansListView.ContainerState> {
    OrionFlexModsReviewDetailsViewModel$handlePlanSuccess$viewTypeResult$2(Object obj) {
        super(0, obj, OrionFlexModsReviewDetailsViewModel.class, "getPlanContainerState", "getPlanContainerState()Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$ContainerState;", 0);
    }

    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final MAReviewSelectionExpandedPlansListView.ContainerState m370invoke() {
        return ((OrionFlexModsReviewDetailsViewModel) ((CallableReference) this).receiver).getPlanContainerState();
    }
}
