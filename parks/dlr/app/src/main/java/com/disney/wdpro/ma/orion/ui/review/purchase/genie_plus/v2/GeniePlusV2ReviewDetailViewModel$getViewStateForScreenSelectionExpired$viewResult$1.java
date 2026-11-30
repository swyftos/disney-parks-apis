package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2;

import com.disney.wdpro.ma.orion.compose.ui.review.detail.MAReviewDetailCTAAction;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class GeniePlusV2ReviewDetailViewModel$getViewStateForScreenSelectionExpired$viewResult$1 extends FunctionReferenceImpl implements Function1<MAReviewDetailCTAAction, Unit> {
    GeniePlusV2ReviewDetailViewModel$getViewStateForScreenSelectionExpired$viewResult$1(Object obj) {
        super(1, obj, GeniePlusV2ReviewDetailViewModel.class, "handleCtaAction", "handleCtaAction(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAAction;)V", 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
        invoke((MAReviewDetailCTAAction) obj);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void invoke(MAReviewDetailCTAAction mAReviewDetailCTAAction) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(mAReviewDetailCTAAction, "p0");
        ((GeniePlusV2ReviewDetailViewModel) ((CallableReference) this).receiver).handleCtaAction(mAReviewDetailCTAAction);
    }
}
