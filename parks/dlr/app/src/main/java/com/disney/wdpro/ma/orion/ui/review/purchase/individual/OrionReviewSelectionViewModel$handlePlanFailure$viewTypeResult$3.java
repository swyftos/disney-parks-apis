package com.disney.wdpro.ma.orion.ui.review.purchase.individual;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionReviewSelectionViewModel$handlePlanFailure$viewTypeResult$3 extends FunctionReferenceImpl implements Function0<Unit> {
    OrionReviewSelectionViewModel$handlePlanFailure$viewTypeResult$3(Object obj) {
        super(0, obj, OrionReviewSelectionViewModel.class, "retryPlansCall", "retryPlansCall()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m886invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m886invoke() {
        ((OrionReviewSelectionViewModel) ((CallableReference) this).receiver).retryPlansCall();
    }
}
