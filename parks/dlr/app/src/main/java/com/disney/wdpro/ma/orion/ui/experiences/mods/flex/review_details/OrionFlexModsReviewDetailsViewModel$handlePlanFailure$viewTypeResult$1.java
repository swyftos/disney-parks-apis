package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionFlexModsReviewDetailsViewModel$handlePlanFailure$viewTypeResult$1 extends FunctionReferenceImpl implements Function0<Unit> {
    OrionFlexModsReviewDetailsViewModel$handlePlanFailure$viewTypeResult$1(Object obj) {
        super(0, obj, OrionFlexModsReviewDetailsViewModel.class, "onContainerStateChange", "onContainerStateChange()V", 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ Object invoke() throws NoWhenBranchMatchedException {
        m366invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m366invoke() throws NoWhenBranchMatchedException {
        ((OrionFlexModsReviewDetailsViewModel) ((CallableReference) this).receiver).onContainerStateChange();
    }
}
