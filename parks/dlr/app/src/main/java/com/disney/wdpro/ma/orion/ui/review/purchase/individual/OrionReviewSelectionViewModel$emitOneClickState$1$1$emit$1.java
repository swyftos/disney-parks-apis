package com.disney.wdpro.ma.orion.ui.review.purchase.individual;

import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentOneClickEligibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionViewModel$emitOneClickState$1$1", f = "OrionReviewSelectionViewModel.kt", i = {0, 1}, l = {730, 746}, m = "emit", n = {"eligibility", "eligibility"}, s = {"L$0", "L$0"}, v = 1)
final class OrionReviewSelectionViewModel$emitOneClickState$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OrionReviewSelectionViewModel.C01841.C00081<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    OrionReviewSelectionViewModel$emitOneClickState$1$1$emit$1(OrionReviewSelectionViewModel.C01841.C00081<? super T> c00081, Continuation<? super OrionReviewSelectionViewModel$emitOneClickState$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = c00081;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((OrionPaymentOneClickEligibility) null, (Continuation<? super Unit>) this);
    }
}
