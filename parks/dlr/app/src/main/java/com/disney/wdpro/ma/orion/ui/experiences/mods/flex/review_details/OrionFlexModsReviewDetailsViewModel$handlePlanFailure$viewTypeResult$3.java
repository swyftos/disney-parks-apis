package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionFlexModsReviewDetailsViewModel$handlePlanFailure$viewTypeResult$3 extends FunctionReferenceImpl implements Function0<Unit> {
    OrionFlexModsReviewDetailsViewModel$handlePlanFailure$viewTypeResult$3(Object obj) {
        super(0, obj, OrionFlexModsReviewDetailsViewModel.class, "retryPlansCall", "retryPlansCall()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m368invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m368invoke() {
        ((OrionFlexModsReviewDetailsViewModel) ((CallableReference) this).receiver).retryPlansCall();
    }
}
