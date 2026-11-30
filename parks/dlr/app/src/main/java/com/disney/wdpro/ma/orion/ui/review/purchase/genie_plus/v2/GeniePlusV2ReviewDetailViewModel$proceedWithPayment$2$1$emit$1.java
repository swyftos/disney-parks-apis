package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2;

import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentOneClickEligibility;
import com.disney.wdpro.opp.dine.common.DinePlanGuestStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailViewModel$proceedWithPayment$2$1", f = "GeniePlusV2ReviewDetailViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 3, 4, DinePlanGuestStatus.MULTIPLE_RESERVATIONS}, l = {769, 770, 782, 784, 788, 799}, m = "emit", n = {"eligibility", "orderDetails", "reviewPassThroughData", "productDetails", "$i$a$-let-GeniePlusV2ReviewDetailViewModel$proceedWithPayment$2$1$1", "eligibility", "orderDetails", "reviewPassThroughData", "productDetails", "$i$a$-let-GeniePlusV2ReviewDetailViewModel$proceedWithPayment$2$1$1", "eligibility", "eligibility", "eligibility", "eligibility"}, s = {"L$0", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$0", "L$0", "L$0"}, v = 1)
final class GeniePlusV2ReviewDetailViewModel$proceedWithPayment$2$1$emit$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GeniePlusV2ReviewDetailViewModel.C01772.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    GeniePlusV2ReviewDetailViewModel$proceedWithPayment$2$1$emit$1(GeniePlusV2ReviewDetailViewModel.C01772.AnonymousClass1<? super T> anonymousClass1, Continuation<? super GeniePlusV2ReviewDetailViewModel$proceedWithPayment$2$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((OrionPaymentOneClickEligibility) null, (Continuation<? super Unit>) this);
    }
}
