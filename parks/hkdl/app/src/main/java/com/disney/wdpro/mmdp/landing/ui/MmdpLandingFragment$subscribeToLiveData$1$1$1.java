package com.disney.wdpro.mmdp.landing.ui;

import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ud.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class MmdpLandingFragment$subscribeToLiveData$1$1$1 extends FunctionReferenceImpl implements Function1<Result<? extends j>, Unit> {
    MmdpLandingFragment$subscribeToLiveData$1$1$1(Object obj) {
        super(1, obj, MmdpLandingFragment.class, "onCompositionResult", "onCompositionResult(Lcom/disney/wdpro/ma/support/core/result/Result;)V", 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
        invoke((Result<? extends j>) obj);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void invoke(Result<? extends j> result) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(result, "p0");
        ((MmdpLandingFragment) ((CallableReference) this).receiver).onCompositionResult(result);
    }
}
